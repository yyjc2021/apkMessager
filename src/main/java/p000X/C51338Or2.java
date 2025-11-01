package p000X;

import android.hardware.camera2.CameraCaptureSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Or2 */
/* loaded from: classes10.dex */
public final class C51338Or2 extends CameraCaptureSession.StateCallback {
    public C54483R7q A00;
    public final /* synthetic */ R8P A01;

    public C51338Or2(R8P r8p) {
        this.A01 = r8p;
    }

    private C54483R7q A00(CameraCaptureSession cameraCaptureSession) {
        C54483R7q c54483R7q = this.A00;
        if (c54483R7q != null && c54483R7q.A00 == cameraCaptureSession) {
            return c54483R7q;
        }
        C54483R7q c54483R7q2 = new C54483R7q();
        c54483R7q2.A00 = cameraCaptureSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c54483R7q2;
        return c54483R7q2;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onActive(CameraCaptureSession cameraCaptureSession) {
        super.onActive(cameraCaptureSession);
        R8P r8p = this.A01;
        A00(cameraCaptureSession);
        C53390QFb c53390QFb = r8p.A00;
        if (c53390QFb != null) {
            c53390QFb.A00.A0K.A00(new P3R(1), "camera_session_active", new RYD(c53390QFb, 19));
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession cameraCaptureSession) {
        super.onClosed(cameraCaptureSession);
        R8P r8p = this.A01;
        C54483R7q c54483R7qA00 = A00(cameraCaptureSession);
        if (r8p.A03 == 2) {
            r8p.A03 = 0;
            r8p.A05 = AnonymousClass001.A0K();
            r8p.A04 = c54483R7qA00;
            r8p.A01.A01();
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        R8P r8p = this.A01;
        A00(cameraCaptureSession);
        if (r8p.A03 == 1) {
            r8p.A03 = 0;
            r8p.A05 = false;
            r8p.A01.A01();
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(CameraCaptureSession cameraCaptureSession) {
        R8P r8p = this.A01;
        C54483R7q c54483R7qA00 = A00(cameraCaptureSession);
        if (r8p.A03 == 1) {
            r8p.A03 = 0;
            r8p.A05 = true;
            r8p.A04 = c54483R7qA00;
            r8p.A01.A01();
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onReady(CameraCaptureSession cameraCaptureSession) {
        super.onReady(cameraCaptureSession);
        R8P r8p = this.A01;
        C54483R7q c54483R7qA00 = A00(cameraCaptureSession);
        if (r8p.A03 == 3) {
            r8p.A03 = 0;
            r8p.A05 = AnonymousClass001.A0K();
            r8p.A04 = c54483R7qA00;
            r8p.A01.A01();
        }
    }
}
