package com.manjula.subscription.model;


public enum Plan {
    FREE,
    BASIC,
    PRO;

    public boolean isPaid() {
        return this == BASIC || this == PRO;
    }
}
