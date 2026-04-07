package com.manjula.subscription.functional;

import com.manjula.subscription.model.Subscriber;

@FunctionalInterface
public interface SubscriberFilter {
    boolean matches(Subscriber subscriber);

    default SubscriberFilter and(SubscriberFilter other) {
        return s -> this.matches(s) && other.matches(s);
    }
}