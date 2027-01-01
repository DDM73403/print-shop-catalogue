package pl.vistula.printhub.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.vistula.printhub.exception.OrderNotFoundException;
import pl.vistula.printhub.model.*;
import pl.vistula.printhub.repository.PrintOrderRepository;

import java.util.List;

@Service
public class OrderService {

    private final PrintOrderRepository repository;
    private final CustomerService customerService;
    private final ProductService productService;

    public OrderService(PrintOrderRepository repository,
                        CustomerService customerService,
                        ProductService productService) {
        this.repository = repository;
        this.customerService = customerService;
        this.productService = productService;
    }

    public List<PrintOrder> findAll() {
        return repository.findAll();
    }

    public PrintOrder findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    // Saves the whole order, or nothing if something goes wrong
    @Transactional
    public PrintOrder create(OrderRequest request) {
        Customer customer = customerService.findById(request.customerId());
        PrintOrder order = new PrintOrder(customer);

        for (OrderRequest.Item item : request.items()) {
            Product product = productService.findById(item.productId());
            order.addItem(new OrderItem(product, item.quantity()));
        }
        return repository.save(order);
    }

    @Transactional
    public PrintOrder changeStatus(Long id, OrderStatus status) {
        PrintOrder order = findById(id);
        order.setStatus(status);
        return repository.save(order);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}