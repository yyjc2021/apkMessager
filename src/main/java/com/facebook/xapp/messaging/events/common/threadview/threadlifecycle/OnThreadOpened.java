package com.facebook.xapp.messaging.events.common.threadview.threadlifecycle;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import p000X.AbstractC90674Kz;
import p000X.C24750yX;
import p000X.C33901cz;
import p000X.InterfaceC872644c;

/* loaded from: classes4.dex */
public final class OnThreadOpened implements InterfaceC872644c {
    public final AbstractC90674Kz A00;
    public final ThreadKey A01;
    public final C33901cz A02;

    public OnThreadOpened(AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C33901cz c33901cz) {
        C24750yX.A0G(abstractC90674Kz, 2);
        this.A01 = threadKey;
        this.A00 = abstractC90674Kz;
        this.A02 = c33901cz;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
