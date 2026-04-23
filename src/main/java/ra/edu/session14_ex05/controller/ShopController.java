package ra.edu.session14_ex05.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ra.edu.session14_ex05.model.entity.Product;
import ra.edu.session14_ex05.repository.ProductRepository;
import ra.edu.session14_ex05.service.PaymentService;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/shop")
public class ShopController {

    private final ProductRepository productRepo;
    private final PaymentService paymentService;

    // Hiển thị danh sách sản phẩm
    @GetMapping
    @Transactional
    public String viewShop(Model model) {
        List<Product> products = this.productRepo.findAll();
        model.addAttribute("products", products);
        return "shop";
    }

    // Thanh toán
    @PostMapping("/buy")
    public String buy(
            @RequestParam Long productId,
            @RequestParam int quantity,
            Model model
    ) {
        try {
            String result = this.paymentService.processOrder(1L, productId, quantity);
            model.addAttribute("message", result);
        } catch (Exception e) {
            model.addAttribute("message", "Lỗi: " + e.getMessage());
        }

        return "result";
    }
}