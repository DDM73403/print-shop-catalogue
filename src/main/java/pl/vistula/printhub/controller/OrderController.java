package pl.vistula.printhub.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.vistula.printhub.model.OrderRequest;
import pl.vistula.printhub.model.OrderStatus;
import pl.vistula.printhub.model.PrintOrder;
import pl.vistula.printhub.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {


    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<PrintOrder> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public PrintOrder getById(@PathVariable Long id) {
        return service.findById(id);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrintOrder create(@Valid @RequestBody OrderRequest request) {
        return service.create(request);
    }

    // PUT /api/orders/1/status?status=PRINTING
    @PutMapping("/{id}/status")
    public PrintOrder changeStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        return service.changeStatus(id, status);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);

    }
}