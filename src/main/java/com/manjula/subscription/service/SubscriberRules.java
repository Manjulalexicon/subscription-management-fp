package com.manjula.subscription.service;

import com.manjula.subscription.functional.SubscriberAction;
import com.manjula.subscription.functional.SubscriberFilter;
import com.manjula.subscription.model.Plan;

public class SubscriberRules {

    public static final SubscriberFilter ACTIVE =
            s -> s.isActive();

    public static final SubscriberFilter EXPIRING =
            s -> s.isExpiring();

    public static final SubscriberFilter PAYING =
            s -> s.getPlan().isPaid();

    public static SubscriberFilter byPlan(Plan plan) {
        return s -> s.getPlan() == plan;
    }

    public static final SubscriberAction EXTEND_3_MONTHS =
            s -> s.extendMonths(3);

    public static final SubscriberAction DEACTIVATE =
            s -> s.deactivate();
}