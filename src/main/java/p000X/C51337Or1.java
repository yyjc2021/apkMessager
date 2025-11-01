package p000X;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* renamed from: X.Or1 */
/* loaded from: classes10.dex */
public final class C51337Or1 extends CameraCaptureSession.CaptureCallback {
    public final InterfaceC55912RsE A00;
    public final /* synthetic */ C54483R7q A03;
    public final QMb A02 = new QMb();
    public final C53391QFc A01 = new C53391QFc();

    public C51337Or1(InterfaceC55912RsE interfaceC55912RsE, C54483R7q c54483R7q) {
        this.A03 = c54483R7q;
        this.A00 = interfaceC55912RsE;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        QMb qMb = this.A02;
        qMb.A00 = totalCaptureResult;
        if (captureRequest.getTag() instanceof long[]) {
            long[] jArr = (long[]) captureRequest.getTag();
            if (jArr.length > 0) {
                jArr[0] = jArr[0] + 1;
            }
        }
        this.A00.BtT(this.A03, qMb);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        C53391QFc c53391QFc = this.A01;
        c53391QFc.A00 = captureFailure.getReason();
        this.A00.BtZ(c53391QFc);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j, j2);
        this.A00.Btk(this.A03);
    }
}
