package p000X;

import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;

/* loaded from: classes5.dex */
public final class A9H implements InterfaceC22084AfR {

    /* renamed from: $t */
    public final int f747$t;
    public final Object A00;
    public final Object A01;

    public A9H(InterfaceC22084AfR interfaceC22084AfR, Camera1Device camera1Device, int i) {
        this.f747$t = i;
        this.A00 = camera1Device;
        this.A01 = interfaceC22084AfR;
    }

    @Override // p000X.InterfaceC22084AfR
    public /* bridge */ /* synthetic */ void CYM() {
        ((InterfaceC22084AfR) this.A01).CYM();
    }

    @Override // p000X.InterfaceC22084AfR
    public void onFailure(Throwable th) {
        ((InterfaceC22084AfR) this.A01).onFailure(th);
    }
}
