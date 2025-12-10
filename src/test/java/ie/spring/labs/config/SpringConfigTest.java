package ie.spring.labs.config;

import ie.spring.labs.repository.InMemoryWeddingRepoImpl;
import ie.spring.labs.repository.WeddingRepository;
import ie.spring.labs.service.WeddingCostService;
import ie.spring.labs.service.WeddingCostServiceImplementation;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@SpringJUnitConfig(classes = SpringConfig.class)
@ActiveProfiles("guests")
public class SpringConfigTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private SpringConfig springConfig;

    @Autowired
    private WeddingRepository weddingRepository;

    @Autowired
    private WeddingCostService weddingCostService;

    @Autowired
    private MessageSource messageSource;

    @Test
    public void testConfig() throws NoSuchFieldException, IllegalAccessException {
        assertNotNull(springConfig);
        assertNotNull(weddingRepository);
        // Which implementation is used?
        assertInstanceOf(InMemoryWeddingRepoImpl.class, weddingRepository);
        
        assertNotNull(weddingCostService);
        // Which implementation is used?
        assertInstanceOf(WeddingCostServiceImplementation.class, weddingCostService);
        
        assertNotNull(messageSource);
        
        // ADVANCED
        // Using reflection to check if the WeddingRepository is injected into WeddingCostService
        // Access the class' field and set it from private to public
        Field repositoryField = WeddingCostServiceImplementation.class.getDeclaredField("weddingRepository");
        repositoryField.setAccessible(true);
        // Now that the field has been changed to public, we can access it here.
        // This retrieves the actual value of weddingRepository in weddingCostService.
        WeddingRepository injectedRepository = (WeddingRepository) repositoryField.get(weddingCostService);
        // We can now check that it is not null and is the correct type
        assertNotNull(injectedRepository);
        assertInstanceOf(InMemoryWeddingRepoImpl.class, injectedRepository);
    }
}

