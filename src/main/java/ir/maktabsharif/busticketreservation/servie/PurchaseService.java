package ir.maktabsharif.busticketreservation.servie;

import ir.maktabsharif.busticketreservation.domain.ticketing.Purchase;
import ir.maktabsharif.busticketreservation.repository.PurchaseRepository;
import ir.maktabsharif.busticketreservation.servie.base.BaseService;

public interface PurchaseService extends BaseService<Purchase, Long, PurchaseRepository> {
}
