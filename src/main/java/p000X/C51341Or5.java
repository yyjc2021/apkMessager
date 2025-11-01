package p000X;

import android.hardware.camera2.CameraExtensionSession;
import java.util.concurrent.Executor;

/* renamed from: X.Or5, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51341Or5 extends CameraExtensionSession.StateCallback {
    public C54484R7r A00;
    public final /* synthetic */ R8P A01;
    public final /* synthetic */ Executor A02;

    public C51341Or5(R8P r8p, Executor executor) {
        this.A01 = r8p;
        this.A02 = executor;
    }

    @Override // android.hardware.camera2.CameraExtensionSession.StateCallback
    public void onClosed(CameraExtensionSession cameraExtensionSession) {
        R8P r8p = this.A01;
        Executor executor = this.A02;
        C54484R7r c54484R7r = this.A00;
        if (c54484R7r == null || c54484R7r.A00 != cameraExtensionSession) {
            c54484R7r = new C54484R7r(cameraExtensionSession, executor);
            this.A00 = c54484R7r;
        }
        if (r8p.A03 == 2) {
            r8p.A03 = 0;
            r8p.A05 = AnonymousClass001.A0K();
            r8p.A04 = c54484R7r;
            r8p.A01.A01();
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.StateCallback
    public void onConfigureFailed(CameraExtensionSession cameraExtensionSession) {
        R8P r8p = this.A01;
        Executor executor = this.A02;
        C54484R7r c54484R7r = this.A00;
        if (c54484R7r == null || c54484R7r.A00 != cameraExtensionSession) {
            this.A00 = new C54484R7r(cameraExtensionSession, executor);
        }
        if (r8p.A03 == 1) {
            r8p.A03 = 0;
            r8p.A05 = false;
            r8p.A01.A01();
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.StateCallback
    public void onConfigured(CameraExtensionSession cameraExtensionSession) {
        R8P r8p = this.A01;
        Executor executor = this.A02;
        C54484R7r c54484R7r = this.A00;
        if (c54484R7r == null || c54484R7r.A00 != cameraExtensionSession) {
            c54484R7r = new C54484R7r(cameraExtensionSession, executor);
            this.A00 = c54484R7r;
        }
        if (r8p.A03 == 1) {
            r8p.A03 = 0;
            r8p.A05 = true;
            r8p.A04 = c54484R7r;
            r8p.A01.A01();
        }
    }
}
