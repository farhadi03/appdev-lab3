package ie.spring.labs.service;

import ie.spring.labs.repository.entities.Wedding;
import ie.spring.labs.repository.WeddingRepository;
import ie.spring.labs.service.dto.WeddingCostBreakdown;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
public class WeddingCostServiceImplementation implements WeddingCostService {

    private final WeddingRepository weddingRepository;

    @Value("${tax_rate}")
    double taxRate;

    @Autowired
    public WeddingCostServiceImplementation(WeddingRepository weddingRepository) {
        this.weddingRepository = weddingRepository;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    @PostConstruct
    public void init() {
        log.info("WeddingCostServiceImplementation bean has been created and initialized");
    }

    @PreDestroy
    public void cleanup() {
        log.info("WeddingCostServiceImplementation bean is being destroyed");
    }

    @Override
    public WeddingCostBreakdown calculateWeddingCost(String weddingId) throws WeddingNotFoundException {
        Optional<Wedding> optionalWedding = weddingRepository.findById(weddingId);
        if (optionalWedding.isPresent()) {
            Wedding wedding = optionalWedding.get();
            double baseCost = weddingRepository.getNumberOfGuests(weddingId) * wedding.getCostPerGuest();
            double vatCost = baseCost * taxRate;
            double totalCost = baseCost + vatCost;
            return new WeddingCostBreakdown(baseCost,vatCost,totalCost);
        }
        // Here I have decided to handle this with an exception. It could just as easily
        // return null or Optional<WeddingCostBreakdown> or 0 to flag that the wedding does
        // not exist in the database.
        // Remember: a missing wedding is not a design error — it just means the ID was invalid or not present in the data store.
        throw new WeddingNotFoundException(weddingId);
    }


}
