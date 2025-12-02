package ir.maktabsharif.busticketreservation.service;

import ir.maktabsharif.busticketreservation.domain.ticketing.Purchase;
import ir.maktabsharif.busticketreservation.dto.PurchaseDto;
import ir.maktabsharif.busticketreservation.repository.PurchaseRepository;
import ir.maktabsharif.busticketreservation.service.base.BaseService;
import org.springframework.security.core.Authentication;

public interface PurchaseService extends BaseService<Purchase, Long, PurchaseRepository> {
    String addPurchase(PurchaseDto purchaseDto, Authentication authentication);
}
