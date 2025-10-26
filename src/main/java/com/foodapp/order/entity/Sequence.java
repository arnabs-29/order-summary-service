package com.foodapp.order.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "sequence")
public class Sequence {
    @Id
    private String id;
    private int sequence;

    public Sequence() {
    }

    public Sequence(String id, int sequence) {
        this.id = id;
        this.sequence = sequence;
    }

    public String getId() {
        return id;
    }

    public int getSequence() {
        return sequence;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }
}
