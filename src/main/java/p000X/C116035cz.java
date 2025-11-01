package p000X;

import android.os.Handler;
import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* renamed from: X.5cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116035cz implements InterfaceC56114RwE {
    public static final C116045d2 A06 = new C116045d2(new InbandTelemetryBweEstimate(new InbandTelemetryBweEstimate.Builder()));
    public int A00;
    public InterfaceC161807hi A01;
    public C116055d3 A02;
    public final C115075bE A03;
    public final AbrContextAwareConfiguration A04;
    public final InterfaceC165427nw A05;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.5d3] */
    public C116035cz(InterfaceC165427nw interfaceC165427nw, AbrContextAwareConfiguration abrContextAwareConfiguration) {
        C24750yX.A0G(abrContextAwareConfiguration, 2);
        final InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
        C24750yX.A0D(interfaceC111315Jt);
        final boolean z = abrContextAwareConfiguration.abrSetting.shouldCountFirstChunkOnly;
        this.A02 = new AbstractC50922Oh4(interfaceC111315Jt, this, z) { // from class: X.5d3
            /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x007c A[PHI: r1 r8
              0x007c: PHI (r1v3 boolean) = (r1v1 boolean), (r1v11 boolean) binds: [B:21:0x0040, B:44:0x007a] A[DONT_GENERATE, DONT_INLINE]
              0x007c: PHI (r8v1 int) = (r8v0 int), (r8v3 int) binds: [B:21:0x0040, B:44:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // p000X.AbstractC50922Oh4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void A01(C116345dW c116345dW) {
                int i;
                boolean z2;
                boolean z3 = c116345dW.A0D;
                if (z3) {
                    C115315be c115315be = this.A04.abrSetting;
                    if (!c115315be.enableBwOnlyEstimationForLongPoll && !c115315be.removeCDNResponseTimeForLongPoll) {
                        return;
                    }
                }
                boolean z4 = !z3;
                C116035cz c116035cz = this;
                AbrContextAwareConfiguration abrContextAwareConfiguration2 = c116035cz.A04;
                C115315be c115315be2 = abrContextAwareConfiguration2.abrSetting;
                if (c115315be2.maxNumberSmallBwSamplesIgnored > 0) {
                    synchronized (c116035cz) {
                        i = c116345dW.A02;
                        C115315be c115315be3 = abrContextAwareConfiguration2.abrSetting;
                        if (i < c115315be3.initSegmentBandwidthExclusionLimitBytes) {
                            int i2 = c116035cz.A00;
                            int i3 = c115315be3.maxNumberSmallBwSamplesIgnored;
                            if (i2 < i3) {
                                i2++;
                                c116035cz.A00 = i2;
                            }
                            z2 = i2 >= i3;
                        } else if (c116035cz.A00 > 0) {
                            c116035cz.A00 = 0;
                        }
                    }
                    if (!z2) {
                        if (!abrContextAwareConfiguration2.abrSetting.enableTtfbOnlyEstimation) {
                            z4 = false;
                        }
                    }
                } else {
                    i = c116345dW.A02;
                    int i4 = c115315be2.initSegmentBandwidthExclusionLimitBytes;
                    z2 = false;
                    if (i >= i4) {
                        z2 = true;
                    }
                }
                if (abrContextAwareConfiguration2.abrSetting.removeCDNResponseTimeForLongPoll) {
                    long j = c116345dW.A04;
                    if (j > 0) {
                        int i5 = c116345dW.A00;
                        if (j < i5) {
                            c116345dW.A00 = i5 - ((int) j);
                            z4 = true;
                        } else if (z4 || z2) {
                        }
                        c116035cz.A03.A03(abrContextAwareConfiguration2, c116345dW, z4, z2);
                    }
                }
                InterfaceC161807hi interfaceC161807hi = c116035cz.A01;
                if (interfaceC161807hi != null) {
                    int i6 = c116345dW.A01;
                    long j2 = i;
                    synchronized (c116035cz.A03) {
                    }
                    interfaceC161807hi.Br3(j2, i6);
                }
            }
        };
        this.A03 = C115075bE.A04.A00();
        this.A05 = interfaceC165427nw;
        this.A04 = abrContextAwareConfiguration;
    }

    public final synchronized long A00() {
        long j;
        C115075bE c115075bE = this.A03;
        synchronized (c115075bE) {
            j = c115075bE.A03;
        }
        return j;
    }

    public final synchronized long A01() {
        long j;
        C115075bE c115075bE = this.A03;
        synchronized (c115075bE) {
            j = c115075bE.A04;
        }
        return j;
    }

    @Override // p000X.InterfaceC56114RwE
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public C116045d2 getInbandBandwidthEstimate(String str, String str2) {
        C24750yX.A0G(str2, 1);
        InterfaceC165427nw interfaceC165427nw = this.A05;
        return interfaceC165427nw == null ? A06 : new C116045d2(interfaceC165427nw.Asl(str, str2));
    }

    @Override // p000X.InterfaceC56114RwE
    /* renamed from: A03, reason: merged with bridge method [inline-methods] */
    public VideoBandwidthEstimate getBandwidthEstimate() {
        VideoBandwidthEstimate bandwidthEstimate;
        C115075bE c115075bE = this.A03;
        AbrContextAwareConfiguration abrContextAwareConfiguration = this.A04;
        synchronized (c115075bE) {
            bandwidthEstimate = c115075bE.A07.getBandwidthEstimate(abrContextAwareConfiguration);
            if (bandwidthEstimate == null) {
                bandwidthEstimate = new VideoBandwidthEstimate();
            }
        }
        if (!bandwidthEstimate.isValid()) {
            bandwidthEstimate = new VideoBandwidthEstimate();
        }
        bandwidthEstimate.bandwidthMeter = this;
        return bandwidthEstimate;
    }

    @Override // p000X.C5Jz
    public void addEventListener(Handler handler, InterfaceC161807hi interfaceC161807hi) {
    }

    @Override // p000X.InterfaceC56114RwE
    public int getAvailableSamples() {
        int i;
        C115075bE c115075bE = this.A03;
        synchronized (c115075bE) {
            i = ((C7A0) c115075bE).A00;
        }
        return i;
    }

    @Override // p000X.C5Jz
    public long getBitrateEstimate() {
        return this.A03.A01();
    }

    @Override // p000X.C5Jz
    public /* bridge */ /* synthetic */ InterfaceC55897Rrz getTransferListener() {
        return this.A02;
    }

    @Override // p000X.C5Jz
    public void removeEventListener(InterfaceC161807hi interfaceC161807hi) {
    }
}
