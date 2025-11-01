package p000X;

import android.os.SystemClock;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.Txe */
/* loaded from: classes11.dex */
public final /* synthetic */ class CallableC59787Txe implements Callable {
    public /* synthetic */ MTD A00;
    public /* synthetic */ O66 A01;

    @Override // java.util.concurrent.Callable
    public final Object call() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        TsE tsE;
        C46773MPf c46773MPfDNW;
        O66 o66 = this.A01;
        MTD mtd = this.A00;
        TKB.A00();
        TKB.A00();
        if (Boolean.parseBoolean("")) {
            Map map = TsE.A06;
            if (map.get("detectorTaskWithResource#run") == null) {
                TsE tsE2 = new TsE();
                AbstractC56226RyZ.A1A(tsE2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put("detectorTaskWithResource#run", tsE2);
            }
            tsE = (TsE) map.get("detectorTaskWithResource#run");
        } else {
            tsE = C56694SRx.A00;
        }
        if (!(tsE instanceof C56694SRx)) {
            tsE.A02 = AbstractC93734aB.A07(SystemClock.elapsedRealtimeNanos());
        }
        try {
            SST sst = o66.A02;
            synchronized (sst) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    c46773MPfDNW = sst.A02.DNW(mtd);
                    SST.A00(SYV.A02, mtd, sst, jElapsedRealtime);
                    SST.A04 = false;
                } catch (MMJ e) {
                    SST.A00(e.zza == 14 ? SYV.A03 : SYV.A01, mtd, sst, jElapsedRealtime);
                    throw e;
                }
            }
            tsE.close();
            return c46773MPfDNW;
        } catch (Throwable th) {
            try {
                tsE.close();
                throw th;
            } finally {
            }
        }
    }
}
