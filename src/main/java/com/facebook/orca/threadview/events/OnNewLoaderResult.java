package com.facebook.orca.threadview.events;

import com.facebook.xapp.messaging.events.common.data.OnDataChanged;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C60U;

/* loaded from: classes5.dex */
public final class OnNewLoaderResult extends OnDataChanged {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.events.common.data.OnDataChanged");
    public final C60U A00;

    public OnNewLoaderResult(C60U c60u) {
        super(c60u);
        this.A00 = c60u;
    }

    @Override // com.facebook.xapp.messaging.events.common.data.OnDataChanged
    public /* bridge */ /* synthetic */ Object A00() {
        return this.A00;
    }

    @Override // com.facebook.xapp.messaging.events.common.data.OnDataChanged, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.orca.threadview.events.OnNewLoaderResult";
    }

    @Override // com.facebook.xapp.messaging.events.common.data.OnDataChanged, p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
