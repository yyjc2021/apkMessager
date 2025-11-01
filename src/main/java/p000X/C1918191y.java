package p000X;

import android.util.LongSparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.91y */
/* loaded from: classes5.dex */
public final class C1918191y {
    public final C273418w A01 = AbstractC165607oQ.A0L();
    public final LongSparseArray A00 = new LongSparseArray();

    @NeverInline
    public C1918191y() {
    }

    public static final void A00(C1918191y c1918191y, int i, int i2, long j) {
        C273418w c273418w = c1918191y.A01;
        C273418w.A0C(c273418w).markerStart(i, i2);
        C273418w.A0C(c273418w).markerAnnotate(i, i2, "effect_id", Long.toString(j));
    }

    public static final void A01(C1918191y c1918191y, long j, short s) {
        Number number = (Number) c1918191y.A00.get(j);
        if (number != null) {
            int iIntValue = number.intValue();
            C273418w c273418w = c1918191y.A01;
            C273418w.A0C(c273418w).markerEnd(51970054, iIntValue, s);
            C273418w.A0C(c273418w).markerEnd(51970055, iIntValue, s);
        }
    }

    public void A02(FbUserSession fbUserSession, long j, boolean z) {
        Number number;
        C24750yX.A0G(fbUserSession, 0);
        if (AbstractC165637oT.A1a(fbUserSession) || (number = (Number) this.A00.get(j)) == null) {
            return;
        }
        C273418w.A0C(this.A01).markerEnd(z ? 51970050 : 51970052, number.intValue(), (short) 2);
    }

    public void A03(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (AbstractC165637oT.A1a(fbUserSession)) {
            return;
        }
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A01);
        if (z) {
            quickPerformanceLoggerA0C.markerEnd(51970049, (short) 2);
        } else {
            quickPerformanceLoggerA0C.markerStart(51970051);
        }
    }
}
