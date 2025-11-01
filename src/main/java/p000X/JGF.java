package p000X;

/* loaded from: classes8.dex */
public abstract class JGF {
    public static final boolean A00(C41973Jsq c41973Jsq, long[] jArr) {
        if (jArr == null) {
            return true;
        }
        C36538HXr c36538HXr = HYU.A01;
        Object objA01 = c36538HXr.A01();
        c36538HXr.A02(1);
        try {
            for (long j : jArr) {
                if (c41973Jsq.A06(j)) {
                    return false;
                }
            }
            return true;
        } finally {
            c36538HXr.A02(objA01);
        }
    }
}
