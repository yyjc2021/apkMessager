package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;

/* loaded from: classes10.dex */
public final class RD8 implements RtcCameraViewCoordinator {
    public FbUserSession A00;
    public QRk A01;
    public C52834PuD A02;
    public QKn A03;
    public QPU A04;
    public InterfaceC22260Aig A05;

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void CwQ(AudioGraphClientProvider audioGraphClientProvider) {
        this.A05.CwQ(audioGraphClientProvider);
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestTargetFps(FbUserSession fbUserSession, int i) {
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36313587711942055L)) {
            this.A01.A03("suggestTargetFps");
            if (i >= 1) {
                C177158Rg c177158Rg = (C177158Rg) C273418w.A0D(this.A03.A08);
                Integer numA03 = c177158Rg.A03();
                if (numA03 == null || numA03.intValue() != i) {
                    Integer numValueOf = Integer.valueOf(i);
                    c177158Rg.A06(numValueOf);
                    C52834PuD c52834PuD = this.A02;
                    QKn qKn = c52834PuD.A04;
                    Integer num = qKn.A06;
                    if (num == C0RG.A01) {
                        c52834PuD.A00().A09(i);
                    } else if (num == C0RG.A00) {
                        qKn.A05 = numValueOf;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0075  */
    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int suggestVideoCaptureSettings(int i, int i2, int i3) {
        C53992Qki c53992QkiA0a;
        boolean z;
        C177158Rg c177158Rg;
        Integer numA03;
        if (C18N.A1X(C1CO.A08(), 36313587711942055L)) {
            this.A01.A03("suggestVideoCaptureSettings");
            QKn qKn = this.A03;
            C177158Rg c177158Rg2 = (C177158Rg) C273418w.A0D(qKn.A08);
            if (c177158Rg2.A02() != i || c177158Rg2.A01() != i2) {
                c177158Rg2.A05(i);
                c177158Rg2.A04(i2);
                int iMax = Math.max(i, i2);
                this.A04.A01(iMax);
                QHC qhc = qKn.A07;
                qhc.A00 = iMax;
                qhc.A01 = Math.min(i, i2);
            }
            R7L r7lA00 = this.A02.A00();
            P3F p3f = L6K.A00;
            InterfaceC56033Ruf interfaceC56033Ruf = ((C51678OxX) ((L6K) R7L.A02(r7lA00, p3f))).A0i;
            C24750yX.A0C(interfaceC56033Ruf);
            if (interfaceC56033Ruf.isConnected()) {
                try {
                    c53992QkiA0a = AbstractC50864Ofz.A0a(interfaceC56033Ruf.BDS());
                } catch (C55179Rbs unused) {
                }
                boolean z2 = c53992QkiA0a != null && (c53992QkiA0a.A02 < i || c53992QkiA0a.A01 < i2);
                if (i3 < 1 || ((numA03 = (c177158Rg = (C177158Rg) C273418w.A0D(this.A03.A08)).A03()) != null && numA03.intValue() == i3)) {
                    z = false;
                } else {
                    c177158Rg.A06(Integer.valueOf(i3));
                    z = true;
                }
                if (z2) {
                    C51678OxX c51678OxX = (C51678OxX) ((L6K) R7L.A02(this.A02.A00(), p3f));
                    if (c51678OxX.A0S) {
                        C51678OxX.A04(c51678OxX);
                        C51678OxX.A03(c51678OxX);
                        return 1;
                    }
                } else if (z) {
                    C52834PuD c52834PuD = this.A02;
                    QKn qKn2 = c52834PuD.A04;
                    Integer num = qKn2.A06;
                    if (num == C0RG.A01) {
                        c52834PuD.A00().A09(i3);
                        return 1;
                    }
                    if (num == C0RG.A00) {
                        qKn2.A05 = Integer.valueOf(i3);
                    }
                }
            }
        }
        return 1;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestVideoResolution(int i, int i2) {
        this.A01.A03("suggestVideoResolution");
        int iMax = Math.max(i, i2);
        this.A04.A01(iMax);
        QHC qhc = this.A03.A07;
        qhc.A00 = iMax;
        qhc.A01 = Math.min(i, i2);
    }
}
