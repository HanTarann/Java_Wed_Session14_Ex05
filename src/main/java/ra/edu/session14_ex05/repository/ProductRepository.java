package ra.edu.session14_ex05.repository;

import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import ra.edu.session14_ex05.model.entity.Product;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProductRepository {
    private final SessionFactory sessionFactory;

    public List<Product> findAll() {
        Session session = this.sessionFactory.getCurrentSession();
        return session.createQuery("from Product", Product.class).getResultList();
    }

    public Product findById(Long id) {
        return this.sessionFactory.getCurrentSession().find(Product.class, id);
    }
    
    public void save(Product product) {
        this.sessionFactory.getCurrentSession().merge(product);
    }
}