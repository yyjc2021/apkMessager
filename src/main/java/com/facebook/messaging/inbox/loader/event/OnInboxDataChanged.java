package com.facebook.messaging.inbox.loader.event;

import com.facebook.xapp.messaging.events.common.data.OnDataChanged;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C35581gE;

/* loaded from: classes2.dex */
public final class OnInboxDataChanged extends OnDataChanged {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.events.common.data.OnDataChanged");
    public final C35581gE A00;

    public OnInboxDataChanged(C35581gE c35581gE) {
        super(c35581gE);
        this.A00 = c35581gE;
    }

    @Override // com.facebook.xapp.messaging.events.common.data.OnDataChanged
    public /* bridge */ /* synthetic */ Object A00() {
        return this.A00;
    }

    @Override // com.facebook.xapp.messaging.events.common.data.OnDataChanged, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.inbox.loader.event.OnInboxDataChanged";
    }

    @Override // com.facebook.xapp.messaging.events.common.data.OnDataChanged, p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
