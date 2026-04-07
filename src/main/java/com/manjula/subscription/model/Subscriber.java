package com.manjula.subscription.model;

import java.util.Objects;

public class Subscriber {

    private final int id;
    private final String email;
    private Plan plan;
    private boolean active;
    private int monthsRemaining;

    public Subscriber(int id, String email, Plan plan, boolean active, int monthsRemaining) {
        this.id = id;
        this.email = email;
        this.plan = plan;
        this.active = active;
        this.monthsRemaining = monthsRemaining;
    }

    public int getId() { return id; }
    public String getEmail() { return email; }
    public Plan getPlan() { return plan; }
    public boolean isActive() { return active; }
    public int getMonthsRemaining() { return monthsRemaining; }

    public void extendMonths(int months) {
        if (months <= 0) return;
        this.monthsRemaining += months;
    }

    public void deactivate() {
        this.active = false;
    }

    public boolean isExpiring() {
        return monthsRemaining <= 1;
    }

    @Override
    public String toString() {
        return String.format(
                "Subscriber{id=%d, email='%s', plan=%s, active=%s, monthsRemaining=%d}",
                id, email, plan, active, monthsRemaining
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Subscriber that)) return false;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}