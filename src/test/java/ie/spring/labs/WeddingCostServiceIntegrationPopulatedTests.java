package ie.spring.labs;

import ie.spring.labs.config.SpringConfig;
import ie.spring.labs.repository.InMemoryWeddingRepoImpl;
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
@ActiveProfiles(profiles = {"guests"})
// Ask Spring to wire in this value to the taxRate field.
@TestPropertySource(properties = {"tax_rate=0.10"})
class WeddingCostServiceIntegrationPopulatedTests {
    // Inject the required Spring Beans here
    @Autowired
    private WeddingRepository weddingRepository;

    @Autowired
    private WeddingCostService weddingCostService;

    @Test
    void beansShouldBeWiredCorrectly() {
        assertNotNull(weddingRepository, "WeddingRepository bean should be injected by Spring");
        assertNotNull(weddingCostService, "WeddingCostService bean should be injected by Spring");
        assertInstanceOf(InMemoryWeddingRepoImpl.class, weddingRepository);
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
    void calculateWeddingCost_shouldReturnCorrectCostBreakdown() throws WeddingNotFoundException {
        // Use the existing wedding data
        // wedding1 has 2 guests (guest1 has no plus one, guest2 has plus one = 3 total)
        // costPerGuest = 90.00
        // baseCost = 3 * 90 = 270
        // vatCost = 270 * 0.10 = 27
        // totalCost = 270 + 27 = 297
        String weddingId = "wedding1";
        // Execute the service method
        WeddingCostBreakdown breakdown = weddingCostService.calculateWeddingCost(weddingId);
        // Assert the calculated cost breakdown
        assertEquals(270, breakdown.baseCost(), 0.001);
        assertEquals(27, breakdown.vatCost(), 0.001);
        assertEquals(297, breakdown.totalCost(), 0.001);
    }
}

