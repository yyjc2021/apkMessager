package p000X;

import java.util.Collections;
import java.util.Comparator;

/* renamed from: X.19g, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C19g implements Comparator {
    public static C19g A00;
    public static Comparator A01;

    static {
        C19g c19g = new C19g();
        A00 = c19g;
        A01 = Collections.reverseOrder(c19g);
    }

    public static int A00(C1AQ c1aq, C1AQ c1aq2) {
        int iOrdinal = c1aq2.Ciw().ordinal() - c1aq.Ciw().ordinal();
        if (iOrdinal != 0) {
            return iOrdinal;
        }
        long jCve = c1aq.Cve() - c1aq2.Cve();
        if (jCve != 0) {
            return jCve < 0 ? -1 : 1;
        }
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return A00((C1AQ) obj, (C1AQ) obj2);
    }
}
