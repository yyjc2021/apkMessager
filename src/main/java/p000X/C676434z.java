package p000X;

import android.os.SystemClock;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.34z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C676434z extends AbstractC882549g {
    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        boolean z;
        Class[] clsArr = null;
        long jUptimeMillis = 0;
        long[] jArr = null;
        try {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            Class[] clsArrA01 = C5FU.A04.A01();
            long[] jArrA00 = AbstractC95704dx.A00(clsArrA01);
            jUptimeMillis = SystemClock.uptimeMillis() - jUptimeMillis2;
            clsArr = clsArrA01;
            jArr = jArrA00;
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        if (z) {
            C0EF c0efB04 = quickEventImpl.B04();
            c0efB04.A03("_overhead", jUptimeMillis);
            for (int i = 0; i < clsArr.length; i++) {
                Class cls = clsArr[i];
                if (cls != null) {
                    c0efB04.A03(cls.getName(), jArr[i]);
                }
            }
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "memory_stats_object_count";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 56;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return String.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return c31081Rc.A02;
    }
}
