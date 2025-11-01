package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class IER extends AbstractC878046y {
    public static final J5C A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        J5C j5c = new J5C();
        j5c.A00 = c1AeA0D;
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        j5c.A02 = C273318u.A03(interfaceC76673fl, 101325);
        j5c.A03 = C273518x.A00(100655);
        j5c.A01 = AbstractC93734aB.A0d();
        C273318u.A03(interfaceC76673fl, 66203);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j5c;
    }
}
