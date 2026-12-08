
package com.example.kafka_consumer.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MensagemConsumer {

    @KafkaListener(
            topics = "topico-mensagens",
            groupId = "grupo-mensagens"
    )
    public void consumirMensagem(String mensagem) {

        System.out.println(
                "Mensagem recebida pelo Consumer: " + mensagem
        );
    }
}
