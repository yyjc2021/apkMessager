package p000X;

import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.io.File;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class R8B implements InterfaceC55914RsG {
    public final /* synthetic */ InterfaceC55791Rph A00;
    public final /* synthetic */ InterfaceC55792Rpi A01;
    public final /* synthetic */ C51667OxK A02;
    public final /* synthetic */ C53992Qki A03;
    public final /* synthetic */ File A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public R8B(InterfaceC55791Rph interfaceC55791Rph, InterfaceC55792Rpi interfaceC55792Rpi, C51667OxK c51667OxK, C53992Qki c53992Qki, File file, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A02 = c51667OxK;
        this.A05 = z;
        this.A00 = interfaceC55791Rph;
        this.A01 = interfaceC55792Rpi;
        this.A04 = file;
        this.A03 = c53992Qki;
        this.A06 = z2;
        this.A07 = z3;
        this.A08 = z4;
    }

    @Override // p000X.InterfaceC55914RsG
    public void Btj() {
        InterfaceC56152Rwr interfaceC56152Rwr = this.A02.A03;
        if (interfaceC56152Rwr == null || !this.A05) {
            return;
        }
        interfaceC56152Rwr.D3P(false);
    }

    @Override // p000X.InterfaceC55914RsG
    public void C3K(Exception exc) {
        C24750yX.A0G(exc, 0);
        C51667OxK c51667OxK = this.A02;
        C51667OxK.A01(c51667OxK);
        C54138Qq1.A03(this.A00, exc);
        InterfaceC56152Rwr interfaceC56152Rwr = c51667OxK.A03;
        if (interfaceC56152Rwr != null && this.A05 && this.A07) {
            interfaceC56152Rwr.D3P(true);
        }
        InterfaceC56158Rwx interfaceC56158Rwx = c51667OxK.A04;
        if (interfaceC56158Rwx != null) {
            AbstractC21080A2f.A00(exc instanceof AbstractC52316PkX ? (AbstractC52316PkX) exc : C51784P2p.A02(exc), interfaceC56158Rwx, null, "PhotoCaptureControllerImpl", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, c51667OxK.hashCode());
        }
    }

    @Override // p000X.InterfaceC55914RsG
    public void CJu(C53732QZv c53732QZv) throws IOException {
        QHF qhf;
        C24750yX.A0G(c53732QZv, 0);
        InterfaceC55791Rph interfaceC55791Rph = this.A00;
        boolean zA1X = AbstractC50864Ofz.A1X(interfaceC55791Rph instanceof R2O ? 1 : 0);
        InterfaceC55792Rpi interfaceC55792Rpi = this.A01;
        boolean z = interfaceC55792Rpi instanceof C49178Nid;
        File file = this.A04;
        if (file != null) {
            C51667OxK c51667OxK = this.A02;
            byte[] bArr = (byte[]) c53732QZv.A01(C53732QZv.A0a);
            C53992Qki c53992Qki = this.A03;
            boolean z2 = this.A06;
            if (interfaceC55792Rpi == null) {
                throw AnonymousClass001.A0O();
            }
            qhf = new QHF(c51667OxK, new RVZ(interfaceC55792Rpi, c53992Qki, file, bArr, z, z2));
        } else {
            qhf = null;
        }
        if (!zA1X) {
            C51667OxK c51667OxK2 = this.A02;
            RW8 rw8 = new RW8(interfaceC55791Rph, qhf, c51667OxK2, this.A03, c53732QZv, this.A06, this.A08, this.A05, this.A07);
            InterfaceC56157Rww interfaceC56157Rww = c51667OxK2.A06;
            if (Thread.currentThread() == AbstractC36437HSs.A15()) {
                interfaceC56157Rww.Aqv("Lite-Controller-Thread").post(rw8);
                return;
            } else {
                rw8.run();
                return;
            }
        }
        C51667OxK c51667OxK3 = this.A02;
        C51667OxK.A01(c51667OxK3);
        Object objA01 = c53732QZv.A01(C53732QZv.A0a);
        C24750yX.A0F(objA01);
        C54138Qq1.A02(interfaceC55791Rph, AbstractC53609QSh.A00(c53732QZv), qhf, (byte[]) objA01);
        InterfaceC56152Rwr interfaceC56152Rwr = c51667OxK3.A03;
        if (interfaceC56152Rwr != null && this.A05 && this.A07) {
            interfaceC56152Rwr.D3P(true);
        }
    }

    @Override // p000X.InterfaceC55914RsG
    public void CaR(C53732QZv c53732QZv) {
        C24750yX.A0G(c53732QZv, 0);
        C51667OxK c51667OxK = this.A02;
        InterfaceC56158Rwx interfaceC56158Rwx = c51667OxK.A04;
        if (interfaceC56158Rwx != null) {
            AbstractC21080A2f.A01(interfaceC56158Rwx, null, "PhotoCaptureControllerImpl", c51667OxK.hashCode());
        }
    }
}
