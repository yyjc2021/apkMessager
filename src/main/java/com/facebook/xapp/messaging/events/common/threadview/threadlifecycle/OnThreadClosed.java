package com.facebook.xapp.messaging.events.common.threadview.threadlifecycle;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import p000X.AbstractC90674Kz;
import p000X.C24750yX;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnThreadClosed implements InterfaceC872644c {
    public final AbstractC90674Kz A00;
    public final ThreadKey A01;

    public OnThreadClosed(AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey) {
        C24750yX.A0G(abstractC90674Kz, 2);
        this.A01 = threadKey;
        this.A00 = abstractC90674Kz;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
