package p000X;

import android.content.Context;

/* renamed from: X.6od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC144326od {
    public static final C41681s6 A00(Context context) {
        C24750yX.A0G(context, 0);
        C41681s6 c41681s6 = new C41681s6(context);
        C45111yW c45111yW = c41681s6.A07;
        if (c45111yW == null) {
            c45111yW = new C45111yW();
            c41681s6.A07 = c45111yW;
        }
        Context context2 = c41681s6.A0C;
        C24750yX.A0C(context2);
        C03R[] c03rArrA01 = A01(context2);
        int i = 0;
        do {
            C03R c03r = c03rArrA01[i];
            c45111yW.A03((Class) c03r.first, c03r.second);
            i++;
        } while (i < 2);
        return c41681s6;
    }

    public static final C03R[] A01(Context context) throws Throwable {
        AbstractC272018e.A05(68748);
        C33331bj c33331bj = C5NW.A01;
        return new C03R[]{new C03R(InterfaceC22548AnS.class, C5NX.A00(context)), new C03R(InterfaceC44222Kt4.class, new C144336oe(JGK.A00(context), ((C41061qq) C272118f.A01(66031)).A00()))};
    }
}
