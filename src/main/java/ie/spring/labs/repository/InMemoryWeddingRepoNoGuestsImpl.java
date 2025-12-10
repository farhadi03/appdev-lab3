package ie.spring.labs.repository;

import ie.spring.labs.repository.entities.Person;
import ie.spring.labs.repository.entities.Wedding;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@Profile("noguests")
public class InMemoryWeddingRepoNoGuestsImpl implements WeddingRepository {
    private final Map<String, Wedding> weddings = new HashMap<>();

    public InMemoryWeddingRepoNoGuestsImpl() {
        // ===== Wedding 1 ====
        List<ie.spring.labs.repository.entities.Guest> guests1 = new ArrayList<>();
        Person gettingMarried1 = new Person(1, "Sinead", "OConnor");
        Person gettingMarried2 = new Person(2, "Padraig", "Murphy");
        Wedding wedding1 = new Wedding("wedding1", gettingMarried1, gettingMarried2, 90.00, guests1);
        weddings.put("wedding1", wedding1);

        // ===== Wedding 2 =====
        List<ie.spring.labs.repository.entities.Guest> guests2 = new ArrayList<>();
        Person gettingMarried3 = new Person(6, "Niamh", "Brennan");
        Person gettingMarried4 = new Person(7, "Eoin", "OBrien");
        Wedding wedding2 = new Wedding("wedding2", gettingMarried3, gettingMarried4, 110.00, guests2);
        weddings.put("wedding2", wedding2);
    }

    @Override
    public int getNumberOfGuests(String id) {
        Wedding wedding = weddings.get(id);
        if (wedding == null) return 0;

        return wedding.getGuests().stream()
                .mapToInt(g -> g.getPlusOne() != null ? 2 : 1)
                .sum();
    }

    @Override
    public Optional<Wedding> findById(String id) {
        return Optional.ofNullable(weddings.get(id));
    }

    public void addWedding(Wedding wedding) {
        weddings.put(wedding.getWeddingId(), wedding);
    }

    public void clear() {
        weddings.clear();
    }
}

