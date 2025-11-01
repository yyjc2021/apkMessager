package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.32g */
/* loaded from: classes2.dex */
public abstract class AbstractC671432g extends AbstractC878046y {
    public static final C3BJ A00(C45U c45u) {
        C1Ae c1Ae = new C1Ae(c45u, new int[0]);
        C3BJ c3bj = new C3BJ();
        c3bj.A00 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        c3bj.A02 = C273318u.A03(interfaceC76673fl, 66203);
        c3bj.A01 = C273318u.A03(interfaceC76673fl, 98600);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3bj;
    }
}
