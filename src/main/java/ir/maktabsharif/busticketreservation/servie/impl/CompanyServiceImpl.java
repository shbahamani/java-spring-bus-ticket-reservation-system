package ir.maktabsharif.busticketreservation.servie.impl;

import ir.maktabsharif.busticketreservation.domain.company.Company;
import ir.maktabsharif.busticketreservation.repository.CompanyRepository;
import ir.maktabsharif.busticketreservation.servie.CompanyService;
import ir.maktabsharif.busticketreservation.servie.base.BaseServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CompanyServiceImpl extends BaseServiceImpl<Company, Long, CompanyRepository> implements CompanyService {

    public CompanyServiceImpl(CompanyRepository repository) {
        super(repository);
    }

    @Override
    public Company update(Company company) {
        return null;
    }
}
