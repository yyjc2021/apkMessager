package p000X;

import android.os.Handler;

/* loaded from: classes11.dex */
public abstract class TME {
    public static volatile Handler A03;
    public final TRs A00;
    public final Runnable A01 = new TuB(this);
    public volatile long A02;

    public TME(TRs tRs) {
        this.A00 = tRs;
    }

    public static final Handler A00(TME tme) {
        Handler handler;
        if (A03 != null) {
            return A03;
        }
        synchronized (TME.class) {
            if (A03 == null) {
                A03 = new S2x(tme.A00.A00.getMainLooper());
            }
            handler = A03;
        }
        return handler;
    }

    public final void A01(long j) {
        this.A02 = 0L;
        Handler handlerA00 = A00(this);
        Runnable runnable = this.A01;
        handlerA00.removeCallbacks(runnable);
        if (j >= 0) {
            TRs tRs = this.A00;
            this.A02 = System.currentTimeMillis();
            if (A00(this).postDelayed(runnable, j)) {
                return;
            }
            C56681SRk c56681SRk = tRs.A0C;
            TRs.A01(c56681SRk);
            c56681SRk.A0K("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }
}
