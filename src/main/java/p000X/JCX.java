package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JCX {
    public static final C40122J1l A00(EnumC84963xC enumC84963xC, Integer num) {
        C24750yX.A0G(num, 2);
        EnumC84963xC enumC84963xCA00 = JCV.A00(enumC84963xC != null ? new IFY(enumC84963xC) : null);
        C40122J1l c40122J1l = new C40122J1l();
        c40122J1l.A00 = JCV.A00(enumC84963xCA00 != null ? new IFY(enumC84963xCA00) : null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40122J1l;
    }
}
