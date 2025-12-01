package ir.maktabsharif.busticketreservation.service;

import ir.maktabsharif.busticketreservation.domain.ticketing.Purchase;
import ir.maktabsharif.busticketreservation.repository.PurchaseRepository;
import ir.maktabsharif.busticketreservation.service.base.BaseService;

public interface PurchaseService extends BaseService<Purchase, Long, PurchaseRepository> {
}
