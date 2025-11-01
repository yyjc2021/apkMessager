package p000X;

import android.util.SparseArray;

/* renamed from: X.4Jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC90364Jq {
    public C1KU A00;
    public final SparseArray A01 = new SparseArray();
    public final C1KQ A02 = C1KQ.A01;
    public final C1KS A03 = C1KS.A00();
    public final C1KR A04;

    public AbstractC90364Jq(C1KR c1kr) {
        C1KU c1ku = C1KU.A04;
        if (c1ku == null) {
            c1ku = new C1KU(null);
            C1KU.A04 = c1ku;
        }
        this.A00 = c1ku;
        this.A04 = c1kr;
    }

    public static C1KW A01(AbstractC90364Jq abstractC90364Jq, int i) {
        SparseArray sparseArray = abstractC90364Jq.A01;
        C1KW c1kw = (C1KW) sparseArray.get(i);
        if (c1kw != null) {
            return c1kw;
        }
        C1KR c1kr = abstractC90364Jq.A04;
        C1ME c1me = (C1ME) c1kr.A02.get();
        C1KU c1ku = abstractC90364Jq.A00;
        C1KS c1ks = abstractC90364Jq.A03;
        C1L2 c1l2 = C1L2.A01;
        if (c1l2 == null) {
            c1l2 = new C1L2(c1ks);
            C1L2.A01 = c1l2;
        }
        C1KW c1kw2 = new C1KW(c1kr, c1me != null ? c1me.A00 : null, c1l2, c1ku, i);
        sparseArray.put(i, c1kw2);
        return c1kw2;
    }

    public static void A02(AbstractC90364Jq abstractC90364Jq, int i, int i2, int i3) {
        C1KW c1kwA01 = A01(abstractC90364Jq, i2);
        C1MI c1mi = new C1MI();
        c1mi.A02 = i3;
        c1kwA01.A03(new C1M8(c1mi, i, i2));
    }

    public void A03(int i) {
        C1KW c1kwA01 = A01(this, i);
        C1M8 c1m8 = (C1M8) c1kwA01.A02.get(5);
        if (c1m8 == null) {
            C1MI c1mi = new C1MI();
            c1mi.A02 = 2;
            c1kwA01.A03(new C1M8(c1mi, 5, c1kwA01.A01));
        } else {
            C1MI c1mi2 = c1m8.A05;
            if (c1mi2 != null) {
                c1mi2.A02 |= 2;
            }
        }
    }

    public void A04(int i, int i2) {
        A01(this, i2).A03(new C1M8(null, i, i2));
    }
}
