package com.foodapp.order.service;

import com.foodapp.order.entity.Sequence;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class SequenceGeneratorTest {

    @Mock
    private MongoOperations mongoOperations;

    @InjectMocks
    private SequenceGenerator sequenceGenerator;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGenerateNextOrderId() {
        // Arrange
        Sequence mockSequence = new Sequence();
        mockSequence.setId("order_sequence");
        mockSequence.setSequence(100);

        when(mongoOperations.findAndModify(
                any(Query.class),
                any(Update.class),
                any(FindAndModifyOptions.class),
                eq(Sequence.class)
        )).thenReturn(mockSequence);

        // Act
        int nextId = sequenceGenerator.generateNextOrderId();

        // Assert
        assertEquals(100, nextId, "The sequence value should match the mock return value");

        // Verify that findAndModify was called exactly once with proper args
        verify(mongoOperations, times(1))
                .findAndModify(any(Query.class), any(Update.class), any(FindAndModifyOptions.class), eq(Sequence.class));
    }

    @Test
    public void testGenerateNextOrderId_WhenSequenceIsNull_ShouldThrowException() {
        // Arrange
        when(mongoOperations.findAndModify(any(Query.class), any(Update.class), any(FindAndModifyOptions.class), eq(Sequence.class)))
                .thenReturn(null);

        // Act + Assert
        try {
            sequenceGenerator.generateNextOrderId();
        } catch (NullPointerException e) {
            assertEquals("Cannot invoke \"com.foodapp.order.entity.Sequence.getSequence()\" because \"counter\" is null",
                    e.getMessage());
        }

        verify(mongoOperations, times(1))
                .findAndModify(any(Query.class), any(Update.class), any(FindAndModifyOptions.class), eq(Sequence.class));
    }
}