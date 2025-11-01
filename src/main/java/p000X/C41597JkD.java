package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JkD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41597JkD {
    public C42036JuI A00;
    public final C273418w A01 = C273518x.A00(115620);

    public static final C42036JuI A00(C41597JkD c41597JkD) {
        C42036JuI c42036JuI = c41597JkD.A00;
        if (c42036JuI != null) {
            return c42036JuI;
        }
        C41596JkC c41596JkC = (C41596JkC) C272118f.A01(115618);
        C3LP c3lp = new C3LP();
        N6U n6u = (N6U) C272118f.A01(115619);
        Integer num = C0RG.A0N;
        C43081up c43081upA01 = AbstractC43061un.A01(AbstractC43031uk.A02(num));
        C18O.A1N(n6u, 2, c41596JkC);
        C42036JuI c42036JuI2 = new C42036JuI();
        c42036JuI2.A01 = c3lp;
        c42036JuI2.A02 = n6u;
        c42036JuI2.A04 = c43081upA01;
        c42036JuI2.A00 = c41596JkC;
        c42036JuI2.A03 = AbstractC93744aC.A10();
        c42036JuI2.A05 = c41596JkC.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C36497HVq.A00(c41596JkC, c41597JkD, AbstractC43061un.A01(AbstractC43031uk.A02(num)), 10);
        c41597JkD.A00 = c42036JuI2;
        return c42036JuI2;
    }
}
