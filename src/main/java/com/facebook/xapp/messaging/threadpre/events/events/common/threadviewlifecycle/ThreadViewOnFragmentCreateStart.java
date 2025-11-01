package com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class ThreadViewOnFragmentCreateStart extends PRELoggingStartEvent {
    public static final List A02 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent", "com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public final ThreadKey A00;
    public final HeterogeneousMap A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadViewOnFragmentCreateStart(ThreadKey threadKey, HeterogeneousMap heterogeneousMap, int i) {
        super(i);
        C24750yX.A0G(heterogeneousMap, 3);
        this.A00 = threadKey;
        this.A01 = heterogeneousMap;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateStart";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
    }
}
