package com.facebook.xapp.messaging.events.common.threadview.threadlifecycle;

import android.os.Bundle;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreate;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC90674Kz;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class OnThreadCreate extends OnCreate {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate");
    public final AbstractC90674Kz A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnThreadCreate(Bundle bundle, AbstractC90674Kz abstractC90674Kz) {
        super(bundle);
        C24750yX.A0G(abstractC90674Kz, 1);
        this.A00 = abstractC90674Kz;
    }

    @Override // com.facebook.xapp.messaging.events.common.lifecycle.OnCreate, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadCreate";
    }

    @Override // com.facebook.xapp.messaging.events.common.lifecycle.OnCreate, p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
