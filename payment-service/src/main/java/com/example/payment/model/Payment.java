package com.example.payment.model;
import jakarta.persistence.*;

@Entity
@Table(name = "payments")
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String orderInfo;
    private String status;
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getOrderInfo(){return orderInfo;}
    public void setOrderInfo(String o){this.orderInfo=o;}
    public String getStatus(){return status;}
    public void setStatus(String s){this.status=s;}
}
