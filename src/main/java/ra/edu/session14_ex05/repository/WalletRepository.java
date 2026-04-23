package ra.edu.session14_ex05.repository;

import lombok.RequiredArgsConstructor;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import ra.edu.session14_ex05.model.entity.Wallet;

@Repository
@RequiredArgsConstructor
public class WalletRepository {
    private final SessionFactory sessionFactory;

    public Wallet findById(Long id) {
        return this.sessionFactory.getCurrentSession().find(Wallet.class, id);
    }

    public void save(Wallet wallet) {
        this.sessionFactory.getCurrentSession().merge(wallet);
    }
}