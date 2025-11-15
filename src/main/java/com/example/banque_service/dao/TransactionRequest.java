package com.example.banque_service.dao;

import com.example.banque_service.entities.TypeTransaction;
import lombok.Data;


import java.util.Date;

@Data
public class TransactionRequest {
    private Long compteId;
    private Double montant;
    private Date date;
    private TypeTransaction type;

    public Long getCompteId() {
        return compteId;
    }

    public void setCompteId(Long compteId) {
        this.compteId = compteId;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public TypeTransaction getType() {
        return type;
    }

    public void setType(TypeTransaction type) {
        this.type = type;
    }
}