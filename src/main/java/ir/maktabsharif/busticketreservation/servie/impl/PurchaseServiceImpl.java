package ir.maktabsharif.busticketreservation.servie.impl;

import ir.maktabsharif.busticketreservation.domain.ticketing.Purchase;
import ir.maktabsharif.busticketreservation.repository.PurchaseRepository;
import ir.maktabsharif.busticketreservation.servie.PurchaseService;
import ir.maktabsharif.busticketreservation.servie.base.BaseServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PurchaseServiceImpl extends BaseServiceImpl<Purchase,Long, PurchaseRepository> implements PurchaseService {

    public PurchaseServiceImpl(PurchaseRepository repository) {
        super(repository);
    }

    @Override
    public Purchase update(Purchase purchase) {
        return null;
    }
}
