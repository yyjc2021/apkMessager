package p000X;

import android.os.SystemClock;
import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.http.historical.NetworkInfoMap;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.5bE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115075bE extends C7A0 {
    public static C115075bE A03;
    public static final C115095bG A04 = new C115095bG();
    public C115825ca A00;
    public String A01;
    public final InterfaceC111315Jt A02;

    public C115075bE(InterfaceC111315Jt interfaceC111315Jt) {
        this.A02 = interfaceC111315Jt;
    }

    public static final synchronized C115075bE A00() {
        return A04.A00();
    }

    @Override // p000X.C7A0
    public synchronized void A03(AbrContextAwareConfiguration abrContextAwareConfiguration, C116345dW c116345dW, boolean z, boolean z2) {
        boolean z3;
        C115825ca c115825ca;
        try {
            AbstractC115865ce.A01("onTransferFinished");
            super.A03(abrContextAwareConfiguration, c116345dW, z, z2);
            NetworkInfoMap networkInfoMap = NetworkInfoMap.A08;
            C24750yX.A0C(networkInfoMap);
            synchronized (networkInfoMap) {
                z3 = networkInfoMap.A01 != null;
            }
            if (z3 && (c115825ca = this.A00) != null) {
                c115825ca.A01();
            }
            VideoBandwidthEstimate videoBandwidthEstimateA04 = A04(abrContextAwareConfiguration);
            long estimatedRequestTTFBMs = videoBandwidthEstimateA04.ttfbMs;
            if (estimatedRequestTTFBMs >= 0) {
                long estimatedThroughput = videoBandwidthEstimateA04.bandwidthBps;
                if (estimatedThroughput > 0) {
                    if (abrContextAwareConfiguration.abrSetting.enableConfRiskBwCache) {
                        EnumC115515by enumC115515by = EnumC115515by.A06;
                        estimatedThroughput = videoBandwidthEstimateA04.getEstimatedThroughput(abrContextAwareConfiguration.getHighBwRiskConfPct(enumC115515by), null);
                        estimatedRequestTTFBMs = videoBandwidthEstimateA04.getEstimatedRequestTTFBMs(abrContextAwareConfiguration.getHighBwRiskConfPct(enumC115515by), null);
                    }
                    if (estimatedRequestTTFBMs >= 0 && estimatedThroughput > 0) {
                        networkInfoMap.A02(-1L, estimatedRequestTTFBMs, estimatedThroughput);
                    }
                }
            }
        } finally {
            AbstractC115865ce.A00();
        }
    }

    public final synchronized VideoBandwidthEstimate A04(AbrContextAwareConfiguration abrContextAwareConfiguration) {
        VideoBandwidthEstimate bandwidthEstimate;
        bandwidthEstimate = this.A07.getBandwidthEstimate(abrContextAwareConfiguration);
        if (bandwidthEstimate == null) {
            bandwidthEstimate = new VideoBandwidthEstimate();
        }
        return bandwidthEstimate;
    }

    public synchronized void A05(C115315be c115315be) {
        boolean z;
        C116195dH c116195dH;
        int i;
        C115825ca c115825ca;
        C24750yX.A0G(c115315be, 0);
        int i2 = (int) c115315be.initialCachedBwSizeBytes;
        boolean z2 = c115315be.enableInitialBWStdDevFix;
        try {
            AbstractC115865ce.A01("resetTransferAccumulator");
            try {
                this.A06 = new C111295Jr();
                super.A02 = -1L;
                this.A07.reset(c115315be);
                this.A05 = 0L;
                super.A01 = 0;
                super.A00 = 0;
                NetworkInfoMap networkInfoMap = NetworkInfoMap.A08;
                C24750yX.A0C(networkInfoMap);
                synchronized (networkInfoMap) {
                    try {
                        z = networkInfoMap.A01 != null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z && (c115825ca = this.A00) != null) {
                    String strA01 = c115825ca.A01();
                    this.A01 = strA01;
                    networkInfoMap.A03(strA01);
                }
                synchronized (networkInfoMap) {
                    try {
                        c116195dH = networkInfoMap.A02;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                AbstractC103564sq.A02("SharedTransferAccumulator", "Resetting Shared Accumulator. currentConnection: %s record: %s", this.A01, c116195dH);
                if (c116195dH != null) {
                    SystemClock.elapsedRealtime();
                    long j = c116195dH.A01;
                    if (j > 0) {
                        int i3 = (int) c116195dH.A03;
                        if (i2 <= 0) {
                            i2 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                        }
                        int i4 = (int) ((i2 * 8000) / j);
                        if (i4 == 0) {
                            i4 = 1;
                        }
                        AbstractC103564sq.A02("SharedTransferAccumulator", "Initializing with ttfb: %d transfer duration: %d", Integer.valueOf(i3), Integer.valueOf(i4));
                        if (z2) {
                            i = i3;
                        } else {
                            j = -1;
                            i = -1;
                        }
                        super.A03(null, new C116345dW(0, i3, i4, i2, 1L, j, i, -1L, -1L, -1L, -1L, false, false, false), true, true);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } finally {
            AbstractC115865ce.A00();
        }
    }
}
