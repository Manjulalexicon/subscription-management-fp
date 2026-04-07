package com.manjula.subscription.service;

import com.manjula.subscription.functional.SubscriberAction;
import com.manjula.subscription.functional.SubscriberFilter;
import com.manjula.subscription.model.Subscriber;

import java.util.List;
import java.util.stream.Collectors;

public class SubscriberProcessor {

    public List<Subscriber> findSubscribers(List<Subscriber> subscribers,
                                            SubscriberFilter filter) {

        return subscribers.stream()
                .filter(filter::matches)
                .collect(Collectors.toList());
    }

    public List<Subscriber> applyToMatching(List<Subscriber> subscribers,
                                            SubscriberFilter filter,
                                            SubscriberAction action) {

        List<Subscriber> result = subscribers.stream()
                .filter(filter::matches)
                .collect(Collectors.toList());

        result.forEach(action::run);
        return result;
    }
}