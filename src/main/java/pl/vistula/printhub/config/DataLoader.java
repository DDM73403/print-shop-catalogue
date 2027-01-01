package pl.vistula.printhub.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pl.vistula.printhub.model.Customer;
import pl.vistula.printhub.model.Product;
import pl.vistula.printhub.repository.CustomerRepository;
import pl.vistula.printhub.repository.ProductRepository;

import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository customers;
    private final ProductRepository products;

    public DataLoader(CustomerRepository customers, ProductRepository products) {
        this.customers = customers;
        this.products = products;
    }

    @Override
    public void run(String... args) {
        if (customers.count() == 0) {
            customers.save(new Customer("Daisy", "Moyo", "daisy.moyo@example.com", "+48 500 000 001", "Moyo Bakery"));
            customers.save(new Customer("Kunashe", "Chirwa", "kunashe.chirwa@example.com", "+48 500 000 002", null));
            customers.save(new Customer("Stacy", "Ncube", "stacy.ncube@example.com", null, "Ncube Events"));
            customers.save(new Customer("Andrew", "Sibanda", "andrew.sibanda@example.com", "+48 500 000 004", null));
            customers.save(new Customer("Tatenda", "Marufu", "tatenda.marufu@example.com", "+48 500 000 005", "Marufu Farm Supplies"));
            customers.save(new Customer("Rudo", "Chikwanha", "rudo.chikwanha@example.com", null, "Rudo Weddings"));
        }

        if (products.count() == 0) {
            products.save(new Product("Business cards (100)", "Cards", new BigDecimal("80.00"), "Matte paper, 85x55 mm"));
            products.save(new Product("Wedding invitation", "Cards", new BigDecimal("6.50"), "Gold print, A6"));
            products.save(new Product("Photo mug", "Mugs", new BigDecimal("35.00"), "White, 300 ml"));
            products.save(new Product("Printed T-shirt", "Clothes", new BigDecimal("59.99"), "Black cotton, size M"));
            products.save(new Product("Event banner", "Banners", new BigDecimal("120.00"), "200x100 cm, outdoor"));
        }
    }
}