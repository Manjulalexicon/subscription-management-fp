package com.manjula.subscription.app;

import com.manjula.subscription.dao.SubscriberDAO;
import com.manjula.subscription.model.Plan;
import com.manjula.subscription.model.Subscriber;
import com.manjula.subscription.service.SubscriberProcessor;
import com.manjula.subscription.service.SubscriberRules;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        SubscriberDAO dao = new SubscriberDAO();
        SubscriberProcessor processor = new SubscriberProcessor();

        seedData(dao);

        List<Subscriber> all = dao.findAll();

        var active = SubscriberRules.ACTIVE;
        var expiring = SubscriberRules.EXPIRING;
        var paying = SubscriberRules.PAYING;

        System.out.println("\n=== Active Subscribers ===");
        processor.findSubscribers(all, active)
                .forEach(System.out::println);

        System.out.println("\n=== Expiring Subscriptions ===");
        processor.findSubscribers(all, expiring)
                .forEach(System.out::println);

        System.out.println("\n=== Active + Expiring ===");
        processor.findSubscribers(all, active.and(expiring))
                .forEach(System.out::println);

        System.out.println("\n=== Extend Paying + Active + Expiring ===");
        processor.applyToMatching(
                all,
                active.and(expiring).and(paying),
                SubscriberRules.EXTEND_3_MONTHS
        ).forEach(System.out::println);

        System.out.println("\n=== Deactivate Expired FREE Users ===");
        processor.applyToMatching(
                all,
                SubscriberRules.byPlan(Plan.FREE)
                        .and(s -> s.getMonthsRemaining() == 0),
                SubscriberRules.DEACTIVATE
        ).forEach(System.out::println);

        System.out.println("\n=== BASIC Plan Subscribers ===");
        processor.findSubscribers(all,
                        SubscriberRules.byPlan(Plan.BASIC))
                .forEach(System.out::println);
    }

    private static void seedData(SubscriberDAO dao) {
        dao.save(new Subscriber(1, "a@mail.com", Plan.FREE, true, 0));
        dao.save(new Subscriber(2, "b@mail.com", Plan.BASIC, true, 1));
        dao.save(new Subscriber(3, "c@mail.com", Plan.PRO, true, 5));
        dao.save(new Subscriber(4, "d@mail.com", Plan.FREE, false, 0));
        dao.save(new Subscriber(5, "e@mail.com", Plan.BASIC, true, 0));
    }
}