package ra.edu.session14_ex05.repository;

import lombok.RequiredArgsConstructor;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import ra.edu.session14_ex05.model.entity.OrderDetail;

@Repository
@RequiredArgsConstructor
public class OrderDetailRepository {
    private final SessionFactory sessionFactory;
    
    public void save(OrderDetail detail) {
        sessionFactory.getCurrentSession().persist(detail);
    }
}