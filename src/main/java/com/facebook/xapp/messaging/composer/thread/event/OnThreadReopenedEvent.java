package com.facebook.xapp.messaging.composer.thread.event;

import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class OnThreadReopenedEvent extends OnThreadOpenedEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.thread.event.OnThreadOpenedEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    public final HeterogeneousMap A00;

    public OnThreadReopenedEvent(HeterogeneousMap heterogeneousMap) {
        super(heterogeneousMap);
        this.A00 = heterogeneousMap;
    }

    @Override // com.facebook.xapp.messaging.composer.thread.event.OnThreadOpenedEvent
    public HeterogeneousMap A00() {
        return this.A00;
    }

    @Override // com.facebook.xapp.messaging.composer.thread.event.OnThreadOpenedEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.thread.event.OnThreadReopenedEvent";
    }

    @Override // com.facebook.xapp.messaging.composer.thread.event.OnThreadOpenedEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }

    @Override // com.facebook.xapp.messaging.composer.thread.event.OnThreadOpenedEvent, com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "OnThreadReopenedEvent";
    }
}
