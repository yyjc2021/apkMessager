package p000X;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import android.view.Surface;

/* renamed from: X.R7d, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54470R7d implements InterfaceC55953Rt9 {
    @Override // p000X.InterfaceC55953Rt9
    public Surface B5b() {
        return null;
    }

    @Override // p000X.InterfaceC55953Rt9
    public boolean Bbk() {
        return false;
    }

    @Override // p000X.InterfaceC55953Rt9
    public void Cia(CameraDevice cameraDevice, C52888PvA c52888PvA, C54055QnF c54055QnF, QRJ qrj, C54040Qmo c54040Qmo, C51801P3g c51801P3g, InterfaceC56101Rvr interfaceC56101Rvr, QYE qye, InterfaceC56020RuQ interfaceC56020RuQ) {
    }

    @Override // p000X.InterfaceC55953Rt9
    public void D5B() {
    }

    @Override // p000X.InterfaceC55953Rt9
    public void DEg(CameraManager cameraManager, CaptureRequest.Builder builder, C54482R7p c54482R7p, InterfaceC56056Rv4 interfaceC56056Rv4, InterfaceC55914RsG interfaceC55914RsG, C53719QZa c53719QZa, Integer num, int i, int i2, int i3, boolean z) {
        Log.e("DisabledPhotoCaptureController", "Photo capture not enabled");
        interfaceC55914RsG.C3K(new C55208RcW("Photo capture not enabled"));
    }

    @Override // p000X.InterfaceC55953Rt9
    public void release() {
    }
}
