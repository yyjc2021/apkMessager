package p000X;

import android.net.TrafficStats;
import android.os.DeadObjectException;
import android.os.Process;

/* loaded from: classes11.dex */
public final class Tt9 implements Runnable {
    public static final String __redex_internal_original_name = "TransientArrowTigonLigerDataCollector$2";
    public final /* synthetic */ SAE A00;

    public Tt9(SAE sae) {
        this.A00 = sae;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        long totalRxBytes;
        long totalTxBytes;
        long uidRxBytes;
        C58574TVu c58574TVu;
        int iMyUid;
        SAE sae = this.A00;
        long jNow = sae.A04.now();
        long uidTxBytes = 0;
        try {
            totalRxBytes = TrafficStats.getTotalRxBytes();
        } catch (RuntimeException e) {
            e = e;
            totalRxBytes = 0;
        }
        try {
            totalTxBytes = TrafficStats.getTotalTxBytes();
            try {
                iMyUid = Process.myUid();
                uidRxBytes = TrafficStats.getUidRxBytes(iMyUid);
            } catch (RuntimeException e2) {
                e = e2;
                uidRxBytes = 0;
            }
            try {
                uidTxBytes = TrafficStats.getUidTxBytes(iMyUid);
            } catch (RuntimeException e3) {
                e = e3;
                if (e.getCause() instanceof DeadObjectException) {
                }
            }
        } catch (RuntimeException e4) {
            e = e4;
            totalTxBytes = 0;
            uidRxBytes = 0;
            if (e.getCause() instanceof DeadObjectException) {
                throw e;
            }
            C18960nH.A0R("TransientArrowTigonLigerDataCollector", e, AbstractC93724aA.A00(1414));
            if (sae.A0H.isEmpty()) {
                return;
            } else {
                return;
            }
        }
        if (sae.A0H.isEmpty() || (c58574TVu = sae.A02) == null) {
            return;
        }
        C57279SkD c57279SkD = c58574TVu.A09;
        Long lValueOf = Long.valueOf(jNow);
        Long lValueOf2 = Long.valueOf(totalRxBytes);
        Long lValueOf3 = Long.valueOf(totalTxBytes);
        Long lValueOf4 = Long.valueOf(uidRxBytes);
        Long lValueOf5 = Long.valueOf(uidTxBytes);
        C58442TFy c58442TFy = new C58442TFy();
        c58442TFy.A00 = lValueOf;
        c58442TFy.A01 = lValueOf2;
        c58442TFy.A02 = lValueOf3;
        c58442TFy.A03 = lValueOf4;
        c58442TFy.A04 = lValueOf5;
        c57279SkD.A08.A0E.post(new RunnableC59644Tua(c58442TFy, c57279SkD));
    }
}
