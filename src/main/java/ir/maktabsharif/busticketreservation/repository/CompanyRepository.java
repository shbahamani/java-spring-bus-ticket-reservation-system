package ir.maktabsharif.busticketreservation.repository;

import ir.maktabsharif.busticketreservation.domain.company.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company,Long> {
    boolean existsByCompanyName(String companyName);
}
