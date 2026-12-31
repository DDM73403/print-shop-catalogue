package pl.vistula.printhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.vistula.printhub.model.PrintOrder;

public interface PrintOrderRepository extends JpaRepository<PrintOrder, Long> {
}