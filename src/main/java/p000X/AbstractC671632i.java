package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.32i */
/* loaded from: classes2.dex */
public abstract class AbstractC671632i extends AbstractC878046y {
    public static final C3OD A00(C45U c45u) {
        C1Ae c1Ae = new C1Ae(c45u, new int[0]);
        C3OD c3od = new C3OD();
        c3od.A00 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        c3od.A02 = C273318u.A03(interfaceC76673fl, 65552);
        c3od.A01 = C273318u.A03(interfaceC76673fl, 66264);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3od;
    }
}
