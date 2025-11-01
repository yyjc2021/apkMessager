package p000X;

import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;

/* renamed from: X.AFf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21276AFf implements InterfaceC55692Rmt {
    public final /* synthetic */ Camera1Device A00;

    public C21276AFf(Camera1Device camera1Device) {
        this.A00 = camera1Device;
    }

    @Override // p000X.InterfaceC55692Rmt
    public void CMA(C53726QZp c53726QZp) {
        Camera1Device camera1Device = this.A00;
        if (camera1Device.A08) {
            camera1Device.A08 = false;
        }
        camera1Device.A09.CMA(c53726QZp);
    }
}
