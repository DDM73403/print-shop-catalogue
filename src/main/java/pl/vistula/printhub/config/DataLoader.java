package pl.vistula.printhub.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pl.vistula.printhub.model.Customer;
import pl.vistula.printhub.repository.CustomerRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository repository;

    public DataLoader(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Customer("Daisy", "Moyo", "daisy.moyo@example.com", "+48 500 000 001", "Moyo Bakery"));
            repository.save(new Customer("Kunashe", "Chirwa", "kunashe.chirwa@example.com", "+48 500 000 002", null));
            repository.save(new Customer("Stacy", "Ncube", "stacy.ncube@example.com", null, "Ncube Events"));
            repository.save(new Customer("Andrew", "Sibanda", "andrew.sibanda@example.com", "+48 500 000 004", null));
            repository.save(new Customer("Tatenda", "Marufu", "tatenda.marufu@example.com", "+48 500 000 005", "Marufu Farm Supplies"));
            repository.save(new Customer("Rudo", "Chikwanha", "rudo.chikwanha@example.com", null, "Rudo Weddings"));
        }
    }
}