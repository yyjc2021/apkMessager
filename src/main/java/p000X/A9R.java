package p000X;

import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;

/* loaded from: classes5.dex */
public final class A9R implements InterfaceC22158Agm {
    public final /* synthetic */ InterfaceC22158Agm A00;
    public final /* synthetic */ Camera1Device A01;
    public final /* synthetic */ InterfaceC56158Rwx A02;
    public final /* synthetic */ Throwable A03;
    public final /* synthetic */ boolean A04;

    public A9R(InterfaceC22158Agm interfaceC22158Agm, Camera1Device camera1Device, InterfaceC56158Rwx interfaceC56158Rwx, Throwable th, boolean z) {
        this.A01 = camera1Device;
        this.A04 = z;
        this.A02 = interfaceC56158Rwx;
        this.A00 = interfaceC22158Agm;
        this.A03 = th;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        if (!this.A04) {
            this.A02.BfJ("camera_disconnect_finished", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", null, AbstractC165607oQ.A06(this));
        }
        InterfaceC22158Agm interfaceC22158Agm = this.A00;
        if (interfaceC22158Agm != null) {
            interfaceC22158Agm.C9y();
        }
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        Throwable th2 = this.A03;
        String message = (th2 == null || th2.getMessage() == null) ? th.getMessage() != null ? th.getMessage() : "Error when disconnecting camera." : th2.getMessage();
        InterfaceC56158Rwx interfaceC56158Rwx = this.A02;
        interfaceC56158Rwx.BfI(new C51784P2p(message, th2), "camera_disconnect_failed", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", "high", "", null, AbstractC165607oQ.A06(this));
        if (!this.A04) {
            interfaceC56158Rwx.BfJ("camera_disconnect_finished", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", null, AbstractC165607oQ.A06(this));
        }
        InterfaceC22158Agm interfaceC22158Agm = this.A00;
        if (interfaceC22158Agm != null) {
            interfaceC22158Agm.onError(th);
        }
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        if (!this.A04) {
            this.A02.BfJ("camera_disconnect_finished", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", null, AbstractC165607oQ.A06(this));
        }
        InterfaceC22158Agm interfaceC22158Agm = this.A00;
        if (interfaceC22158Agm != null) {
            interfaceC22158Agm.onSuccess();
        }
    }
}
