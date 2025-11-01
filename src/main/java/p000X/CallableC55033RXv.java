package p000X;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.RXv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class CallableC55033RXv implements Callable {
    public final /* synthetic */ C54055QnF A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public CallableC55033RXv(C54055QnF c54055QnF, List list, boolean z, boolean z2, boolean z3) {
        this.A00 = c54055QnF;
        this.A03 = z;
        this.A02 = z2;
        this.A01 = list;
        this.A04 = z3;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws CameraAccessException {
        C54055QnF c54055QnF = this.A00;
        C06D.A03(c54055QnF.A01, "CameraDevice should not be null for createCaptureSession!");
        C06D.A03(c54055QnF.A0I, "mPreviewSetupDelegate should not be null for createCaptureSession!");
        Handler handler = c54055QnF.A0K.A02;
        ExecutorC11150Tc executorC11150Tc = new ExecutorC11150Tc();
        C06D.A02(handler);
        executorC11150Tc.A00 = handler;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z = this.A03;
        if (z || this.A02) {
            CameraDevice cameraDevice = c54055QnF.A01;
            List list = this.A01;
            R8P r8p = c54055QnF.A0A;
            C54484R7r.A01(cameraDevice, r8p, list, executorC11150Tc, z ? 4 : 2);
            return r8p;
        }
        CameraDevice cameraDevice2 = c54055QnF.A01;
        List list2 = this.A01;
        boolean z2 = this.A04;
        R8P r8p2 = c54055QnF.A0A;
        C54483R7q.A01(cameraDevice2, r8p2, list2, executorC11150Tc, z2);
        return r8p2;
    }
}
