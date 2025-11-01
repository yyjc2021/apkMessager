package com.facebook.messaging.groups.requests;

import p000X.C0M4;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C45U;
import p000X.InterfaceC76673fl;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class JoinRequestIntentHandler {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;

    public static final JoinRequestIntentHandler A00(C45U c45u) {
        JoinRequestIntentHandler joinRequestIntentHandler = new JoinRequestIntentHandler();
        joinRequestIntentHandler.A04 = C271818c.A00(16398);
        joinRequestIntentHandler.A01 = new C271918d((InterfaceC76673fl) null, 99524);
        joinRequestIntentHandler.A03 = C271818c.A00(16431);
        joinRequestIntentHandler.A00 = new C271918d((InterfaceC76673fl) null, 83078);
        joinRequestIntentHandler.A02 = C271818c.A00(83060);
        joinRequestIntentHandler.A05 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return joinRequestIntentHandler;
    }
}
