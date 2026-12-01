package vn.rikkei.cinemabox.customer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Page<Customer> findByMemberLevel(String memberLevel, Pageable pageable);

    boolean existsByEmail(String email);
}
