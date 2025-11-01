package p000X;

import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* renamed from: X.Or4 */
/* loaded from: classes10.dex */
public final class C51340Or4 extends CameraExtensionSession.ExtensionCaptureCallback {
    public InterfaceC55912RsE A00;
    public final /* synthetic */ C54484R7r A03;
    public final QMb A02 = new QMb();
    public final C53391QFc A01 = new C53391QFc();

    public C51340Or4(InterfaceC55912RsE interfaceC55912RsE, C54484R7r c54484R7r) {
        this.A03 = c54484R7r;
        this.A00 = interfaceC55912RsE;
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public void onCaptureFailed(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest) {
        InterfaceC55912RsE interfaceC55912RsE = this.A00;
        if (interfaceC55912RsE != null) {
            interfaceC55912RsE.BtZ(this.A01);
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public void onCaptureProcessProgressed(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, int i) {
        InterfaceC55912RsE interfaceC55912RsE = this.A00;
        if (interfaceC55912RsE != null) {
            interfaceC55912RsE.CDd(i);
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public void onCaptureResultAvailable(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        QMb qMb = this.A02;
        qMb.A00 = totalCaptureResult;
        InterfaceC55912RsE interfaceC55912RsE = this.A00;
        if (interfaceC55912RsE != null) {
            interfaceC55912RsE.BtT(this.A03, qMb);
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public void onCaptureSequenceCompleted(CameraExtensionSession cameraExtensionSession, int i) {
        InterfaceC55912RsE interfaceC55912RsE = this.A00;
        if (interfaceC55912RsE != null) {
            interfaceC55912RsE.BtT(this.A03, this.A02);
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public void onCaptureStarted(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, long j) {
        InterfaceC55912RsE interfaceC55912RsE = this.A00;
        if (interfaceC55912RsE != null) {
            interfaceC55912RsE.Btk(this.A03);
        }
    }
}
