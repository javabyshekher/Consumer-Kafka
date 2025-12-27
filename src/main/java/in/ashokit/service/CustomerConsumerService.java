package in.ashokit.service;

import in.ashokit.model.Customer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerConsumerService {
    List<String> lstMessages = new ArrayList<>();

    @KafkaListener(topics="${topic.name}", groupId="grp-1")
    public void listenMessage(@Payload Customer customer) {
        lstMessages.add(customer.toString());
    }
    public List<String> getLstMessages() {
        return lstMessages;
    }
}
