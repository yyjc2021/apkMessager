package p000X;

import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;

/* loaded from: classes5.dex */
public final class A9D implements InterfaceC22084AfR {
    public final /* synthetic */ C8FQ A00;
    public final /* synthetic */ Camera1Device A01;

    public A9D(C8FQ c8fq, Camera1Device camera1Device) {
        this.A01 = camera1Device;
        this.A00 = c8fq;
    }

    @Override // p000X.InterfaceC22084AfR
    public /* bridge */ /* synthetic */ void CYM() {
        C8FQ.A00(this.A00).BfJ("camera_connect_finished", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", null, AbstractC165607oQ.A06(this));
        Camera1Device camera1Device = this.A01;
        InterfaceC22158Agm interfaceC22158Agm = camera1Device.A02;
        if (interfaceC22158Agm != null) {
            interfaceC22158Agm.onSuccess();
            camera1Device.A02 = null;
        }
    }

    @Override // p000X.InterfaceC22084AfR
    public void onFailure(Throwable th) {
        C51784P2p c51784P2p = new C51784P2p("Failed to start preview", th);
        C8FQ.A00(this.A00).BfI(c51784P2p, "camera_connect_failed", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", "high", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", null, AbstractC165607oQ.A06(this));
        Camera1Device camera1Device = this.A01;
        InterfaceC22158Agm interfaceC22158Agm = camera1Device.A02;
        if (interfaceC22158Agm != null) {
            interfaceC22158Agm.onError(c51784P2p);
            camera1Device.A02 = null;
        }
    }
}
