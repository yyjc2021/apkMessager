package p000X;

import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;

/* loaded from: classes5.dex */
public final class A9J implements InterfaceC22085AfS {
    public final /* synthetic */ C8FQ A00;
    public final /* synthetic */ C53568QOk A01;
    public final /* synthetic */ InterfaceC22295AjI A02;
    public final /* synthetic */ Camera1Device A03;

    public A9J(C8FQ c8fq, C53568QOk c53568QOk, InterfaceC22295AjI interfaceC22295AjI, Camera1Device camera1Device) {
        this.A03 = camera1Device;
        this.A02 = interfaceC22295AjI;
        this.A01 = c53568QOk;
        this.A00 = c8fq;
    }

    @Override // p000X.InterfaceC22085AfS
    public void C6H() {
        Camera1Device camera1Device = this.A03;
        InterfaceC22295AjI interfaceC22295AjI = this.A02;
        Camera1Device.A00(this.A00, this.A01, interfaceC22295AjI, camera1Device);
    }

    @Override // p000X.InterfaceC22085AfS
    public /* synthetic */ void CV5(Exception exc) {
    }
}
