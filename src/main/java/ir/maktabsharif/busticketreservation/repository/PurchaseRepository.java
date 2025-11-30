package ir.maktabsharif.busticketreservation.repository;

import ir.maktabsharif.busticketreservation.domain.ticketing.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseRepository extends JpaRepository<Purchase,Long> {
}
