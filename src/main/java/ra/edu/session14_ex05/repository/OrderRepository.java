package ra.edu.session14_ex05.repository;

import lombok.RequiredArgsConstructor;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import ra.edu.session14_ex05.model.entity.Order;

@Repository
@RequiredArgsConstructor
public class OrderRepository {
    private final SessionFactory sessionFactory;

    public void save(Order order) {
        sessionFactory.getCurrentSession().persist(order);
    }
}