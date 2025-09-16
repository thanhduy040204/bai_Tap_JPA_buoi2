package comcybersoft.demojpa10.repository;

import comcybersoft.demojpa10.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    // Tìm order theo khoảng ngày
    List<Order> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    // Tìm top 5 order có totalAmount lớn nhất
    List<Order> findTop5ByOrderByTotalAmountDesc();


    @Query("SELECT o FROM Order o ORDER BY o.totalAmount DESC LIMIT 5")
    List<Order> findTop5Orders();
}
