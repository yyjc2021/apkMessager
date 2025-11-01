package p000X;

import android.os.Handler;
import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import redex.C$StoreFenceHelper;

/* renamed from: X.6g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139566g6 implements InterfaceC56114RwE {
    public static final C116045d2 A0A = new C116045d2(new InbandTelemetryBweEstimate(new InbandTelemetryBweEstimate.Builder()));
    public static final PdY A0B = PdY.A02;
    public double A00;
    public int A01;
    public int A02;
    public InterfaceC56114RwE A03;
    public QIS A04;
    public QIS A05;
    public C51729OzW A06;
    public AbrContextAwareConfiguration A07;
    public InterfaceC165427nw A08;
    public String A09;

    private final C116345dW A00(QIS qis) {
        PdY pdY = A0B;
        C24750yX.A0G(pdY, 0);
        C7Pk c7Pk = (C7Pk) qis.A01.get(pdY);
        if (c7Pk == null) {
            return null;
        }
        long j = c7Pk.A00;
        long j2 = qis.A00;
        if (j2 < 0 || j < System.currentTimeMillis() + j2) {
            return c7Pk.A01;
        }
        return null;
    }

    @Override // p000X.C5Jz
    public void addEventListener(Handler handler, InterfaceC161807hi interfaceC161807hi) {
        throw new C160187f4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC56114RwE
    public synchronized int getAvailableSamples() {
        int iContainsKey;
        QIS qis = this.A04;
        if (qis != null) {
            PdY pdY = A0B;
            synchronized (qis) {
                try {
                    C24750yX.A0G(pdY, 0);
                    iContainsKey = qis.A01.containsKey(pdY);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            qis = this.A05;
            PdY pdY2 = A0B;
            synchronized (qis) {
                try {
                    C24750yX.A0G(pdY2, 0);
                    iContainsKey = qis.A01.containsKey(pdY2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return iContainsKey;
    }

    @Override // p000X.InterfaceC56114RwE
    public InterfaceC164157lg getBandwidthEstimate() {
        InterfaceC164157lg interfaceC164157lg;
        QIS qis;
        C116345dW c116345dWA00 = A00(this.A05);
        if (c116345dWA00 == null && ((qis = this.A04) == null || (c116345dWA00 = A00(qis)) == null)) {
            InterfaceC164157lg bandwidthEstimate = this.A03.getBandwidthEstimate();
            C24750yX.A0K(bandwidthEstimate, "null cannot be cast to non-null type com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate");
            interfaceC164157lg = (VideoBandwidthEstimate) bandwidthEstimate;
        } else {
            long j = c116345dWA00.A07;
            long j2 = c116345dWA00.A09;
            long j3 = c116345dWA00.A08;
            int i = this.A02;
            int i2 = this.A01;
            double d = this.A00;
            C158587cC c158587cC = new C158587cC();
            c158587cC.A03 = j;
            c158587cC.A05 = j2;
            c158587cC.A04 = j3;
            c158587cC.A02 = i;
            c158587cC.A01 = i2;
            c158587cC.A00 = d;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC164157lg = c158587cC;
        }
        return interfaceC164157lg;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004f A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0005, B:6:0x0007, B:11:0x001a, B:26:0x003d, B:28:0x0043, B:30:0x0049, B:33:0x004f, B:38:0x0059, B:17:0x0021, B:18:0x0025, B:23:0x0038), top: B:44:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.C5Jz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized long getBitrateEstimate() {
        QIS qis;
        C116345dW c116345dW;
        long bitrateEstimate;
        QIS qis2 = this.A04;
        if (qis2 != null) {
            PdY pdY = A0B;
            synchronized (qis2) {
                try {
                    C24750yX.A0G(pdY, 0);
                    C7Pk c7Pk = (C7Pk) qis2.A01.get(pdY);
                    c116345dW = c7Pk != null ? c7Pk.A01 : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (c116345dW == null) {
                qis = this.A05;
                PdY pdY2 = A0B;
                synchronized (qis) {
                    try {
                        C24750yX.A0G(pdY2, 0);
                        C7Pk c7Pk2 = (C7Pk) qis.A01.get(pdY2);
                        c116345dW = c7Pk2 != null ? c7Pk2.A01 : null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } else {
            qis = this.A05;
            PdY pdY22 = A0B;
            synchronized (qis) {
            }
        }
        if (c116345dW != null) {
            bitrateEstimate = c116345dW.A09;
            if (bitrateEstimate <= 0) {
                bitrateEstimate = c116345dW.A07;
                if (bitrateEstimate <= 0) {
                    bitrateEstimate = c116345dW.A08;
                }
            }
            if (bitrateEstimate == 0) {
                bitrateEstimate = this.A03.getBitrateEstimate();
            }
        }
        return bitrateEstimate;
    }

    @Override // p000X.InterfaceC56114RwE
    public /* bridge */ /* synthetic */ InterfaceC164157lg getInbandBandwidthEstimate(String str, String str2) {
        C24750yX.A0G(str2, 1);
        InterfaceC165427nw interfaceC165427nw = this.A08;
        return interfaceC165427nw == null ? A0A : new C116045d2(interfaceC165427nw.Asl(str, str2));
    }

    @Override // p000X.C5Jz
    public /* bridge */ /* synthetic */ InterfaceC55897Rrz getTransferListener() {
        return this.A06;
    }

    @Override // p000X.C5Jz
    public void removeEventListener(InterfaceC161807hi interfaceC161807hi) {
        throw new C160187f4();
    }
}
