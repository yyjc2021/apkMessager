package com.facebook.messaging.groups.plugins.core.messagelistitem.groupcreated;

import p000X.AED;
import p000X.C195449Jr;
import p000X.C24750yX;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22329Ajq;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class GroupCreatedMessageListItem {
    public static final C195449Jr A00(InterfaceC187048r6 interfaceC187048r6, InterfaceC22329Ajq interfaceC22329Ajq) {
        AED aed = (AED) interfaceC22329Ajq;
        C24750yX.A0G(aed, 1);
        C195449Jr c195449Jr = new C195449Jr();
        c195449Jr.A01 = aed;
        c195449Jr.A00 = interfaceC187048r6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195449Jr;
    }
}
