package p000X;

import android.os.Looper;
import android.os.Process;

/* renamed from: X.6O6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6O6 extends Thread {
    public static final String __redex_internal_original_name = "VideoScrollAwareThread";
    public final int A00;

    public C6O6(Runnable runnable) {
        super(runnable);
        this.A00 = Integer.MIN_VALUE;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int iMyTid = Process.myTid();
        C6O9 c6o9 = C6O9.A03;
        Integer numValueOf = Integer.valueOf(iMyTid);
        synchronized (c6o9) {
            if (numValueOf != null) {
                c6o9.A01.add(numValueOf);
            }
        }
        int i = this.A00;
        if (i <= 19 && i >= -19 && !C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            AbstractC13400bm.A01(iMyTid, i, -1607027526);
        }
        super.run();
        synchronized (c6o9) {
            if (numValueOf != null) {
                c6o9.A01.remove(numValueOf);
                c6o9.A00.remove(numValueOf);
            }
        }
    }

    public C6O6(Runnable runnable, String str, int i) {
        super(runnable, str);
        this.A00 = i;
    }

    public C6O6() {
        this.A00 = Integer.MIN_VALUE;
    }
}
