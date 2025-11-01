package p000X;

import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;
import com.google.common.base.Preconditions;

/* loaded from: classes5.dex */
public final class A9K implements InterfaceC22295AjI {
    public final /* synthetic */ C8FQ A00;
    public final /* synthetic */ InterfaceC22295AjI A01;
    public final /* synthetic */ Camera1Device A02;

    public A9K(C8FQ c8fq, InterfaceC22295AjI interfaceC22295AjI, Camera1Device camera1Device) {
        this.A02 = camera1Device;
        this.A01 = interfaceC22295AjI;
        this.A00 = c8fq;
    }

    @Override // p000X.InterfaceC22157Agl
    public void BtW(AbstractC52316PkX abstractC52316PkX) {
        Camera1Device camera1Device = this.A02;
        C8FQ c8fq = this.A00;
        C8FP c8fp = c8fq.A01;
        Preconditions.checkNotNull(c8fp);
        if (c8fp.A02) {
            c8fp.A02();
        }
        if (camera1Device.A0C.A02(c8fq, camera1Device.A01)) {
            camera1Device.A07 = false;
        }
        this.A01.BtW(abstractC52316PkX);
    }

    @Override // p000X.InterfaceC22157Agl
    public void Bta() {
        Camera1Device camera1Device = this.A02;
        C8FQ c8fq = this.A00;
        C8FP c8fp = c8fq.A01;
        Preconditions.checkNotNull(c8fp);
        if (c8fp.A02) {
            c8fp.A02();
        }
        if (camera1Device.A0C.A02(c8fq, camera1Device.A01)) {
            camera1Device.A07 = false;
        }
        this.A01.Bta();
    }

    @Override // p000X.InterfaceC22295AjI
    public void Bte(byte[] bArr) {
        if (C53841Qh7.A00()) {
            this.A01.Bte(C53841Qh7.A01());
        } else {
            this.A01.Bte(bArr);
        }
    }

    @Override // p000X.InterfaceC22157Agl
    public void Btj() {
        this.A01.Btj();
    }
}
