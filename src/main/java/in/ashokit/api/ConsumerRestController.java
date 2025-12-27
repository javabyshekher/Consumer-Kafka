package in.ashokit.api;

import in.ashokit.service.CustomerConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ConsumerRestController {
    @Autowired
    CustomerConsumerService ccs;

    @GetMapping(value = "/api/subscribe")
    public ResponseEntity<List<String>> subscribe() {
        return ResponseEntity.ok(ccs.getLstMessages());
    }
}
