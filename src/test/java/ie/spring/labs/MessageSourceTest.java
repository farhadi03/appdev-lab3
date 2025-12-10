package ie.spring.labs;

import ie.spring.labs.config.SpringConfig;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MessageSourceTest {

    @Test
    public void testMessageSourceBeanExists() {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        MessageSource messageSource = context.getBean(MessageSource.class);
        assertNotNull(messageSource, "MessageSource bean should be created");
    }

    @Test
    public void testEnglishMessages() {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        MessageSource messageSource = context.getBean(MessageSource.class);
        
        String greeting = messageSource.getMessage("greeting", new Object[]{"Test"}, Locale.getDefault());
        assertNotNull(greeting);
        assertTrue(greeting.contains("Hello"));
        
        String farewell = messageSource.getMessage("farewell", null, Locale.getDefault());
        assertNotNull(farewell);
        assertTrue(farewell.contains("Goodbye"));
    }

    @Test
    public void testFrenchMessages() {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        MessageSource messageSource = context.getBean(MessageSource.class);
        
        String greeting = messageSource.getMessage("greeting", new Object[]{"Test"}, Locale.FRENCH);
        assertNotNull(greeting);
        assertTrue(greeting.contains("Bonjour"));
        
        String farewell = messageSource.getMessage("farewell", null, Locale.FRENCH);
        assertNotNull(farewell);
        assertTrue(farewell.contains("Au revoir"));
    }

    @Test
    public void testIrishMessages() {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        MessageSource messageSource = context.getBean(MessageSource.class);
        
        Locale irish = new Locale("ga", "IRELAND");
        String greeting = messageSource.getMessage("greeting", new Object[]{"Test"}, irish);
        assertNotNull(greeting);
        assertTrue(greeting.contains("Dia dhuit"));
        
        String farewell = messageSource.getMessage("farewell", null, irish);
        assertNotNull(farewell);
        assertTrue(farewell.contains("Slán"));
    }
}

