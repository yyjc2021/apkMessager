package p000X;

import java.util.Comparator;

/* renamed from: X.7en */
/* loaded from: classes4.dex */
public final class C160027en implements Comparator {
    public static final C160027en A00 = new C160027en();

    public static boolean A00(C7TB c7tb) {
        return (!C6PJ.A02(c7tb.A02) ? c7tb.A03.A01 : c7tb.A03.A00) <= 0.0d && Double.compare(c7tb.A04.A00, 1.0d) == 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        double d;
        C7T1 c7t1;
        C7TB c7tb = (C7TB) obj;
        C7TB c7tb2 = (C7TB) obj2;
        if (A00(c7tb) && A00(c7tb2)) {
            d = c7tb2.A04.A03.A03;
            c7t1 = c7tb.A04;
        } else {
            int iCompare = Double.compare(c7tb.A00, c7tb2.A00);
            if (iCompare != 0) {
                return iCompare;
            }
            d = c7tb.A04.A03.A03;
            c7t1 = c7tb2.A04;
        }
        return Double.compare(d, c7t1.A03.A03);
    }
}
