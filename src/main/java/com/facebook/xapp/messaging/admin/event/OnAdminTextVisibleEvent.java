package com.facebook.xapp.messaging.admin.event;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.C24750yX;
import p000X.EnumC130866Dq;
import p000X.InterfaceC1519178w;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnAdminTextVisibleEvent implements InterfaceC872644c {
    public final InterfaceC1519178w A00;
    public final EnumC130866Dq A01;

    @NeverInline
    public OnAdminTextVisibleEvent(InterfaceC1519178w interfaceC1519178w, EnumC130866Dq enumC130866Dq, String str) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(interfaceC1519178w, 2);
        C24750yX.A0G(enumC130866Dq, 3);
        this.A00 = interfaceC1519178w;
        this.A01 = enumC130866Dq;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.admin.event.OnAdminTextVisibleEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
