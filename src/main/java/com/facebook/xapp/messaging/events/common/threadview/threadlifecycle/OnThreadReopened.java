package com.facebook.xapp.messaging.events.common.threadview.threadlifecycle;

import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnThreadReopened implements InterfaceC872644c {
    public final HeterogeneousMap A00;

    public OnThreadReopened(HeterogeneousMap heterogeneousMap) {
        this.A00 = heterogeneousMap;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
