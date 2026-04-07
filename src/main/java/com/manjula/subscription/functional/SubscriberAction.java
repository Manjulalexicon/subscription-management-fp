package com.manjula.subscription.functional;

import com.manjula.subscription.model.Subscriber;

@FunctionalInterface
public interface SubscriberAction {
    void run(Subscriber subscriber);
}