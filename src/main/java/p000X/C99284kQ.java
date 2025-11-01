package p000X;

import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.os.Process;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.device.resourcemonitor.DataUsageBytes;
import java.util.concurrent.Executor;

/* renamed from: X.4kQ */
/* loaded from: classes4.dex */
public final class C99284kQ {
    public static final C28051Cd A0E;
    public static final C28051Cd A0F;
    public static final C28051Cd A0G;
    public static final C28051Cd A0H;
    public static final C28051Cd A0I;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public final C0M4 A0B = new C271818c(65824);
    public final C0M4 A0A = new C271818c(32910);
    public final C0M4 A0D = new C271818c(49576);
    public final C0M4 A0C = new C271818c(65663);

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A05.A06("data_analytics");
        A0I = c28051Cd;
        A0F = (C28051Cd) c28051Cd.A06("total_bytes_received_foreground");
        A0E = (C28051Cd) c28051Cd.A06("total_bytes_received_background");
        A0H = (C28051Cd) c28051Cd.A06("total_bytes_sent_foreground");
        A0G = (C28051Cd) c28051Cd.A06("total_bytes_sent_background");
    }

    public C99284kQ() {
        ((Executor) C272118f.A01(16422)).execute(new Runnable() { // from class: X.4kR
            public static final String __redex_internal_original_name = "AnalyticsConnectionUtils$1";

            @Override // java.lang.Runnable
            public void run() {
                C02M.A05("AnalyticsConnectionUtils#readCurrentTrafficStats", 785690806);
                try {
                    C99284kQ.A00(this.A00);
                    C02M.A00(-1754187394);
                } catch (Throwable th) {
                    C02M.A00(685980304);
                    throw th;
                }
            }
        });
    }

    public static void A00(C99284kQ c99284kQ) throws Throwable {
        DataUsageBytes dataUsageBytesA00;
        DataUsageBytes dataUsageBytesA002;
        long totalRxBytes;
        long totalTxBytes;
        long mobileRxBytes;
        long mobileTxBytes;
        C96864gE c96864gE = (C96864gE) c99284kQ.A0D.get();
        if (c96864gE.A01) {
            int iMyUid = Process.myUid();
            DataUsageBytes dataUsageBytesA02 = c96864gE.A02(iMyUid);
            if (C96864gE.A01(c96864gE)) {
                try {
                    dataUsageBytesA00 = AbstractC155997Tl.A00(iMyUid, 1);
                } catch (C7Mm e) {
                    C18960nH.A0H("FbTrafficStats", "Unable to parse data usage from system file", e);
                }
            } else {
                dataUsageBytesA00 = DataUsageBytes.A02;
            }
            if (C96864gE.A01(c96864gE)) {
                try {
                    dataUsageBytesA002 = AbstractC155997Tl.A00(iMyUid, 0);
                } catch (C7Mm e2) {
                    C18960nH.A0H("FbTrafficStats", "Unable to parse data usage from system file", e2);
                }
            } else {
                dataUsageBytesA002 = DataUsageBytes.A02;
            }
            c99284kQ.A04 = dataUsageBytesA02.A00;
            c99284kQ.A05 = dataUsageBytesA02.A01;
            c99284kQ.A00 = dataUsageBytesA002.A00;
            c99284kQ.A01 = dataUsageBytesA00.A00;
            c99284kQ.A02 = dataUsageBytesA002.A01;
            c99284kQ.A03 = dataUsageBytesA00.A01;
            try {
                totalRxBytes = TrafficStats.getTotalRxBytes();
            } catch (RuntimeException e3) {
                C96864gE.A00(e3);
                totalRxBytes = 0;
            }
            c99284kQ.A06 = totalRxBytes;
            try {
                totalTxBytes = TrafficStats.getTotalTxBytes();
            } catch (RuntimeException e4) {
                C96864gE.A00(e4);
                totalTxBytes = 0;
            }
            c99284kQ.A07 = totalTxBytes;
            try {
                mobileRxBytes = TrafficStats.getMobileRxBytes();
            } catch (RuntimeException e5) {
                C96864gE.A00(e5);
                mobileRxBytes = 0;
            }
            c99284kQ.A08 = mobileRxBytes;
            try {
                mobileTxBytes = TrafficStats.getMobileTxBytes();
            } catch (RuntimeException e6) {
                C96864gE.A00(e6);
                mobileTxBytes = 0;
            }
            c99284kQ.A09 = mobileTxBytes;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r15v0 X.4kQ) */
    public static synchronized void A01(C99284kQ c99284kQ) {
        synchronized (c99284kQ) {
            long j = c99284kQ.A04;
            long j2 = c99284kQ.A05;
            long j3 = c99284kQ.A06;
            long j4 = c99284kQ.A07;
            long j5 = c99284kQ.A08;
            long j6 = c99284kQ.A09;
            A00(c99284kQ);
            A02(c99284kQ, "total_bytes_received", c99284kQ.A04, j);
            A02(c99284kQ, "total_bytes_sent", c99284kQ.A05, j2);
            A02(c99284kQ, "total_device_bytes_received", c99284kQ.A06, j3);
            A02(c99284kQ, "total_device_bytes_sent", c99284kQ.A07, j4);
            A02(c99284kQ, "total_mobile_bytes_received", c99284kQ.A08, j5);
            A02(c99284kQ, "total_mobile_bytes_sent", c99284kQ.A09, j6);
            C86173zn c86173zn = (C86173zn) c99284kQ.A0A.get();
            c86173zn.A07("device_bytes_received_since_boot", c99284kQ.A06);
            c86173zn.A07("device_bytes_sent_since_boot", c99284kQ.A07);
            c86173zn.A07("mobile_device_bytes_received_since_boot", c99284kQ.A08);
            c86173zn.A07("mobile_device_bytes_sent_since_boot", c99284kQ.A09);
            c86173zn.A07("app_bytes_received_since_boot", c99284kQ.A04);
            c86173zn.A07("app_bytes_sent_since_boot", c99284kQ.A05);
        }
    }

    public static void A02(C99284kQ c99284kQ, String str, long j, long j2) {
        long j3 = j - j2;
        if (j < 0 || j3 < 0 || j3 > 524288000) {
            j3 = -1;
        }
        ((AbstractC63452u2) c99284kQ.A0A.get()).A07(str, j3);
    }

    public void A03(C2R7 c2r7) {
        C0M4 c0m4 = this.A0B;
        NetworkInfo networkInfoA0A = ((FbNetworkManager) c0m4.get()).A0A();
        if (networkInfoA0A != null) {
            String typeName = networkInfoA0A.getTypeName();
            String strA0Z = AbstractC10760Rg.A0Z("", "connection");
            if (AbstractC29281Ij.A0A(typeName)) {
                typeName = "none";
            }
            c2r7.A0E(strA0Z, typeName);
            String subtypeName = networkInfoA0A.getSubtypeName();
            if (AbstractC29281Ij.A0A(subtypeName) && networkInfoA0A.getType() == 1 && ((FbNetworkManager) c0m4.get()).A0Q()) {
                subtypeName = "HOTSPOT";
            }
            if (AbstractC29281Ij.A0A(subtypeName)) {
                return;
            }
            c2r7.A0E(AbstractC10760Rg.A0Z("", "connection_subtype"), subtypeName);
        }
    }
}
