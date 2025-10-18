package com.foodapp.order.service;

import com.foodapp.order.entity.Sequence;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class SequenceGenerator {

    @Autowired
    private MongoOperations operations;

    public int generateNextOrderId(){
        Query query = new Query(Criteria.where("_id").is("order_sequence"));
        Update update = new Update().inc("sequence", 1);
        FindAndModifyOptions options = FindAndModifyOptions.options().returnNew(true).upsert(true);

        Sequence counter= operations.findAndModify(query,update,options, Sequence.class);
        return counter.getSequence();
    }
}
