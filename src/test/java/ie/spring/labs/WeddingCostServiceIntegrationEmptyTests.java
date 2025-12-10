package ie.spring.labs;

import ie.spring.labs.config.SpringConfig;
import ie.spring.labs.repository.InMemoryWeddingRepoNoGuestsImpl;
import ie.spring.labs.repository.WeddingRepository;
import ie.spring.labs.service.WeddingCostService;
import ie.spring.labs.service.WeddingCostServiceImplementation;
import ie.spring.labs.service.WeddingNotFoundException;
import ie.spring.labs.service.dto.WeddingCostBreakdown;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import static org.junit.jupiter.api.Assertions.*;

// Load the application context defined in this class
@SpringJUnitConfig(classes = SpringConfig.class)
@ActiveProfiles(profiles = {"noguests"})
// Ask Spring to wire in this value to the taxRate field.
@TestPropertySource(properties = {"tax_rate=0.10"})
class WeddingCostServiceIntegrationEmptyTests {
    // Inject the required Spring Beans here
    @Autowired
    private WeddingRepository weddingRepository;

    @Autowired
    private WeddingCostService weddingCostService;

    @Test
    void beansShouldBeWiredCorrectly() {
        assertNotNull(weddingRepository, "WeddingRepository bean should be injected by Spring");
        assertNotNull(weddingCostService, "WeddingCostService bean should be injected by Spring");
        assertInstanceOf(InMemoryWeddingRepoNoGuestsImpl.class, weddingRepository);
        assertInstanceOf(WeddingCostServiceImplementation.class, weddingCostService);
    }

    @Test
    void calculateWeddingCost_shouldThrowWeddingNotFoundExceptionForInvalidWeddingId() {
        // A wedding that does not exist
        String invalidWeddingId = "nonexistentWedding";
        // Expect the service to throw an exception
        assertThrows(WeddingNotFoundException.class, () -> {
            weddingCostService.calculateWeddingCost(invalidWeddingId);
        });
    }

    @Test
    void calculateWeddingCost_shouldReturnCorrectCostBreakdownForEmptyGuests() throws WeddingNotFoundException {
        // Use the existing wedding data
        // wedding1 has 0 guests (empty list)
        // costPerGuest = 90.00
        // baseCost = 0 * 90 = 0
        // vatCost = 0 * 0.10 = 0
        // totalCost = 0 + 0 = 0
        String weddingId = "wedding1";
        // Execute the service method
        WeddingCostBreakdown breakdown = weddingCostService.calculateWeddingCost(weddingId);
        // Assert the calculated cost breakdown
        assertEquals(0, breakdown.baseCost(), 0.001);
        assertEquals(0, breakdown.vatCost(), 0.001);
        assertEquals(0, breakdown.totalCost(), 0.001);
    }
}

