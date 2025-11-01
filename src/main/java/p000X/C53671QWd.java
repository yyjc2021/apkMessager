package p000X;

import android.util.SparseArray;

/* renamed from: X.QWd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53671QWd {
    public C52771Pt7 A00;
    public C52771Pt7 A01;
    public final SparseArray A02 = AbstractC36435HSq.A0f();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.QWd) */
    public static synchronized void A00(C52771Pt7 c52771Pt7, C53671QWd c53671QWd) {
        synchronized (c53671QWd) {
            C52771Pt7 c52771Pt72 = c52771Pt7.A02;
            C52771Pt7 c52771Pt73 = c52771Pt7.A01;
            if (c52771Pt72 != null) {
                c52771Pt72.A01 = c52771Pt73;
            }
            if (c52771Pt73 != null) {
                c52771Pt73.A02 = c52771Pt72;
            }
            c52771Pt7.A02 = null;
            c52771Pt7.A01 = null;
            if (c52771Pt7 == c53671QWd.A00) {
                c53671QWd.A00 = c52771Pt73;
            }
            if (c52771Pt7 == c53671QWd.A01) {
                c53671QWd.A01 = c52771Pt72;
            }
        }
    }
}
