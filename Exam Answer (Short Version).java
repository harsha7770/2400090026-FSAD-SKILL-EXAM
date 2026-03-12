

text
spring.datasource.url=jdbc:h2:mem:fsadexam
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true


java
@Entity
public class Delivery {
    @Id @Column(nullable=false)
    private Long deliveryId;
    private String name, status, address;
    private LocalDate date;
    // getters & setters
}

java
@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {}


java
@Service
public class DeliveryService {
    @Autowired DeliveryRepository repo;
    
    public Delivery addDelivery(Delivery d) { return repo.save(d); }
    public void deleteDelivery(Long id) { repo.deleteById(id); }
}


java
@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {
    @Autowired DeliveryService service;
    
    @PostMapping public Delivery add(@RequestBody Delivery d) {
        return service.addDelivery(d);
    }
    @DeleteMapping("/{id}") public String delete(@PathVariable Long id) {
        service.deleteDelivery(id); return "Deleted";
    }
}
 

