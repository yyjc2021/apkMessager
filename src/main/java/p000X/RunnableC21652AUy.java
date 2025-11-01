package p000X;

import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;

/* renamed from: X.AUy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21652AUy implements Runnable {
    public static final String __redex_internal_original_name = "Camera1Device$3";
    public final /* synthetic */ C8FQ A00;
    public final /* synthetic */ InterfaceC22158Agm A01;
    public final /* synthetic */ Camera1Device A02;
    public final /* synthetic */ Throwable A03;
    public final /* synthetic */ boolean A04;

    public RunnableC21652AUy(C8FQ c8fq, InterfaceC22158Agm interfaceC22158Agm, Camera1Device camera1Device, Throwable th, boolean z) {
        this.A02 = camera1Device;
        this.A01 = interfaceC22158Agm;
        this.A03 = th;
        this.A00 = c8fq;
        this.A04 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Camera1Device camera1Device = this.A02;
        Camera1Device.A02(this.A00, this.A01, camera1Device, this.A03, this.A04);
    }
}
