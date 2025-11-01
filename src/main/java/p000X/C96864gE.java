package p000X;

import android.net.TrafficStats;
import android.os.DeadObjectException;
import android.os.Process;
import android.os.StrictMode;
import com.facebook.common.util.TriState;
import com.facebook.device.resourcemonitor.DataUsageBytes;

/* renamed from: X.4gE */
/* loaded from: classes4.dex */
public final class C96864gE {
    public TriState A00;
    public final boolean A01;

    public C96864gE() {
        C272118f.A01(65727);
        boolean z = false;
        try {
            if (TrafficStats.getTotalRxBytes() != -1 && TrafficStats.getTotalTxBytes() != -1 && TrafficStats.getMobileRxBytes() != -1 && TrafficStats.getMobileTxBytes() != -1) {
                int iMyUid = Process.myUid();
                if (TrafficStats.getUidRxBytes(iMyUid) != -1) {
                    if (TrafficStats.getUidTxBytes(iMyUid) != -1) {
                        z = true;
                    }
                }
            }
        } catch (RuntimeException e) {
            A00(e);
        }
        this.A00 = TriState.UNSET;
        this.A01 = z;
    }

    public static void A00(RuntimeException runtimeException) {
        if (!(runtimeException.getCause() instanceof DeadObjectException)) {
            throw runtimeException;
        }
        C18960nH.A0R("FbTrafficStats", runtimeException, "netstats connection lost");
    }

    public static boolean A01(C96864gE c96864gE) {
        TriState triState = c96864gE.A00;
        if (triState == TriState.UNSET) {
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                triState = AnonymousClass001.A0G("/proc/net/xt_qtaguid/stats").canRead() ? TriState.YES : TriState.NO;
                c96864gE.A00 = triState;
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        }
        return triState == TriState.YES;
    }

    public DataUsageBytes A02(int i) throws Throwable {
        if (A01(this)) {
            try {
                DataUsageBytes dataUsageBytesA00 = AbstractC155997Tl.A00(i, 0);
                DataUsageBytes dataUsageBytesA002 = AbstractC155997Tl.A00(i, 1);
                return new DataUsageBytes(dataUsageBytesA00.A00 + dataUsageBytesA002.A00, dataUsageBytesA00.A01 + dataUsageBytesA002.A01);
            } catch (C7Mm unused) {
                return new DataUsageBytes(0L, 0L);
            }
        }
        try {
            return new DataUsageBytes(TrafficStats.getUidRxBytes(i), TrafficStats.getUidTxBytes(i));
        } catch (RuntimeException e) {
            A00(e);
            return new DataUsageBytes(0L, 0L);
        }
    }
}
