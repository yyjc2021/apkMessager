package p000X;

import android.database.sqlite.SQLiteException;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.internal.gtm.zzcj;

/* loaded from: classes11.dex */
public final class TuB implements Runnable {
    public static final String __redex_internal_original_name = "zzbt";
    public final /* synthetic */ TME A00;

    public TuB(TME tme) {
        this.A00 = tme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper looperMyLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        TME tme = this.A00;
        if (looperMyLooper == mainLooper) {
            C58400TDc c58400TDc = tme.A00.A03;
            C1ZW.A02(c58400TDc);
            c58400TDc.A02.submit(this);
            return;
        }
        boolean zA1N = AnonymousClass001.A1N((tme.A02 > 0L ? 1 : (tme.A02 == 0L ? 0 : -1)));
        tme.A02 = 0L;
        if (zA1N) {
            if (tme instanceof C56690SRt) {
                C56685SRo c56685SRo = ((C56690SRt) tme).A00;
                try {
                    C56686SRp c56686SRp = c56685SRo.A02;
                    C58400TDc.A00();
                    c56686SRp.A0N();
                    C58422TEq c58422TEq = c56686SRp.A01;
                    if (c58422TEq.A00(86400000L)) {
                        c58422TEq.A00 = SystemClock.elapsedRealtime();
                        TVA.A0F(c56686SRp, "Deleting stale hits (if any)", 2);
                        c56686SRp.A0H("Deleted stale hits, count", Integer.valueOf(c56686SRp.A0O().delete("hits2", "hit_time < ?", new String[]{Long.toString(System.currentTimeMillis() - 2592000000L)})));
                    }
                    c56685SRo.A0P();
                } catch (SQLiteException e) {
                    c56685SRo.A0J("Failed to delete stale hits", e);
                }
                c56685SRo.A04.A01(86400000L);
                return;
            }
            if (!(tme instanceof C56689SRs)) {
                C56682SRl c56682SRl = ((C56688SRr) tme).A00;
                C58400TDc.A00();
                C58400TDc.A00();
                c56682SRl.A0N();
                if (c56682SRl.A02 != null) {
                    TVA.A0F(c56682SRl, "Inactivity, disconnecting from device AnalyticsService", 2);
                    c56682SRl.A0O();
                    return;
                }
                return;
            }
            C56685SRo c56685SRo2 = ((C56689SRs) tme).A00;
            long j = c56685SRo2.A00;
            C58400TDc.A00();
            c56685SRo2.A0N();
            C56678SRh c56678SRh = ((TVA) c56685SRo2).A00.A0D;
            TRs.A01(c56678SRh);
            long jA0P = c56678SRh.A0P();
            c56685SRo2.A0I("Dispatching local hits. Elapsed time since last dispatch (ms)", Long.valueOf(jA0P != 0 ? Math.abs(System.currentTimeMillis() - jA0P) : -1L));
            C56685SRo.A04(c56685SRo2);
            try {
                C56685SRo.A05(c56685SRo2);
                AbstractC56687SRq.A08(c56685SRo2);
                c56685SRo2.A0P();
                if (c56685SRo2.A00 != j) {
                    zzcj.A00(c56685SRo2);
                }
            } catch (Exception e2) {
                c56685SRo2.A0K("Local dispatch failed", e2);
                AbstractC56687SRq.A08(c56685SRo2);
                c56685SRo2.A0P();
            }
        }
    }
}
