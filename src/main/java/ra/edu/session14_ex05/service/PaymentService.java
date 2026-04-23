package ra.edu.session14_ex05.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.session14_ex05.model.entity.Order;
import ra.edu.session14_ex05.model.entity.OrderDetail;
import ra.edu.session14_ex05.model.entity.Product;
import ra.edu.session14_ex05.model.entity.Wallet;
import ra.edu.session14_ex05.repository.OrderDetailRepository;
import ra.edu.session14_ex05.repository.OrderRepository;
import ra.edu.session14_ex05.repository.ProductRepository;
import ra.edu.session14_ex05.repository.WalletRepository;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final ProductRepository productRepo;
    private final WalletRepository walletRepo;
    private final OrderRepository orderRepo;
    private final OrderDetailRepository orderDetailRepo;

    // Transaction tổng
    @Transactional
    public String processOrder(Long walletId, Long productId, int quantity) {

        // 1. Lấy dữ liệu
        Product product = this.productRepo.findById(productId);
        if (product == null) {
            return "Không tìm thấy sản phẩm";
        }

        Wallet wallet = this.walletRepo.findById(walletId);
        if (wallet == null) {
            return "Không tìm thấy ví";
        }

        // 2. Check tồn kho
        if (product.getStock() < quantity) {
            throw new RuntimeException("Sản phẩm không đủ hàng");
        }

        // 3. Tính tiền
        double total = product.getPrice() * quantity;

        // 4. Check ví
        if (wallet.getBalance() < total) {
            return "Ví không đủ tiền";
        }

        // 5. Tạo Order
        Order order = Order.builder()
                .totalAmount(total)
                .status("PENDING")
                .build();

        this.orderRepo.save(order);

        // 6. Xử lý từng vendor (transaction riêng)
        this.processVendor(order, productId, quantity);

        // 7. Trừ tiền ví
        wallet.setBalance(wallet.getBalance() - total);
        this.walletRepo.save(wallet);

        // 8. Hoàn tất
        order.setStatus("SUCCESS");

        return "Thanh toán thành công";
    }

    // Transaction riêng cho vendor
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void processVendor(Order order, Long productId, int quantity) {

        Product product = this.productRepo.findById(productId);

        if (product == null) {
            throw new RuntimeException("Sản phẩm không tồn tại");
        }

        if (product.getStock() < quantity) {
            throw new RuntimeException("Vendor không đủ hàng");
        }

        // Trừ kho
        product.setStock(product.getStock() - quantity);
        this.productRepo.save(product);

        // Lưu chi tiết đơn
        OrderDetail detail = OrderDetail.builder()
                .order(order)
                .product(product)
                .quantity(quantity)
                .price(product.getPrice())
                .build();

        this.orderDetailRepo.save(detail);
    }
}