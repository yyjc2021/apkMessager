package p000X;

/* renamed from: X.2G0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2G0 {
    public final C49482Fz A00;
    public final C4H0 A01;
    public final Object A02;

    public C2G0(C49482Fz c49482Fz, C4H0 c4h0, Object obj) {
        this.A00 = c49482Fz;
        this.A01 = c4h0;
        this.A02 = obj;
    }

    public final Object A00(C42191tD c42191tD, Object obj, Object obj2) {
        C03G c03g = new C03G();
        C42101st c42101st = c42191tD.A03;
        C49482Fz c49482Fz = this.A00;
        if (c42101st != null) {
            C42101st.A00(c42101st, c49482Fz, new C61982rS(0, this, c42191tD, obj, obj2, c03g));
        } else {
            Object obj3 = this.A02;
            try {
                c42191tD.A00 = c49482Fz;
                c42191tD.A01 = obj3;
                c03g.element = this.A01.ABe(c42191tD, obj, obj3, obj2);
            } finally {
                c42191tD.A00 = null;
                c42191tD.A01 = null;
            }
        }
        return c03g.element;
    }

    public final void A01(C42191tD c42191tD, Object obj, Object obj2, Object obj3) {
        C42101st c42101st = c42191tD.A03;
        C49482Fz c49482Fz = this.A00;
        if (c42101st != null) {
            C42101st.A00(c42101st, c49482Fz, new C61982rS(1, this, c42191tD, obj, obj2, obj3));
            return;
        }
        Object obj4 = this.A02;
        try {
            c42191tD.A00 = c49482Fz;
            c42191tD.A01 = obj4;
            this.A01.DGK(c42191tD, obj, obj4, obj2, obj3);
        } finally {
            c42191tD.A00 = null;
            c42191tD.A01 = null;
        }
    }
}
