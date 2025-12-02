package ir.maktabsharif.busticketreservation.service;

import ir.maktabsharif.busticketreservation.domain.company.Company;
import ir.maktabsharif.busticketreservation.repository.CompanyRepository;
import ir.maktabsharif.busticketreservation.service.base.BaseService;

public interface CompanyService extends BaseService<Company, Long, CompanyRepository> {
    boolean companyExists(String name);
}
