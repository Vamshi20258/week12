package com.example.payment.config;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.*;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;

import java.util.*;

@Configuration
public class KafkaConsumerConfig {
 @Bean
 public ConsumerFactory<String,String> consumerFactory(){
  Map<String,Object> c=new HashMap<>();
  c.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,"localhost:9092");
  c.put(ConsumerConfig.GROUP_ID_CONFIG,"payment-group");
  c.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,StringDeserializer.class);
  c.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,StringDeserializer.class);
  return new DefaultKafkaConsumerFactory<>(c);
 }
 @Bean
 public ConcurrentKafkaListenerContainerFactory<String,String> kafkaListenerContainerFactory(){
  var f=new ConcurrentKafkaListenerContainerFactory<String,String>();
  f.setConsumerFactory(consumerFactory());
  return f;
 }
}
