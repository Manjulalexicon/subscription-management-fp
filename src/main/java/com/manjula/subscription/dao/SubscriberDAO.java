package com.manjula.subscription.dao;

import com.manjula.subscription.model.Subscriber;

import java.util.*;

public class SubscriberDAO {

    private final Map<Integer, Subscriber> storage = new HashMap<>();

    public void save(Subscriber subscriber) {
        storage.put(subscriber.getId(), subscriber);
    }

    public List<Subscriber> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Subscriber> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }
}