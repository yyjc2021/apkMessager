package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.cameracore.camerasdk.common.CameraStateException;
import com.facebook.smartcapture.logging.SmartCaptureQpl;

/* renamed from: X.R1v, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54348R1v implements InterfaceC21927Acl {
    public final Handler A00;
    public final InterfaceC21927Acl A01;
    public final R7O A02;
    public final /* synthetic */ C54349R1w A03;

    public C54348R1v(Handler handler, InterfaceC21927Acl interfaceC21927Acl, R7O r7o, C54349R1w c54349R1w) {
        this.A03 = c54349R1w;
        this.A01 = interfaceC21927Acl;
        this.A00 = handler;
        this.A02 = r7o;
    }

    public static void A00(CameraStateException cameraStateException, C54348R1v c54348R1v) {
        if (c54348R1v.A02.A0C.A00.A06) {
            C54349R1w c54349R1w = c54348R1v.A03;
            c54349R1w.A01.A01.BfI(C51784P2p.A02(cameraStateException), "camera_error", "FbCameraDeviceWrapper", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, "ErrorStateCallback.onError()", null, AbstractC165607oQ.A06(c54349R1w));
            c54348R1v.A01.Bsk(cameraStateException);
        }
    }

    @Override // p000X.InterfaceC21927Acl
    public void Bsk(CameraStateException cameraStateException) {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.A00;
        if (looperMyLooper == handler.getLooper()) {
            A00(cameraStateException, this);
        } else {
            handler.post(new RQ1(cameraStateException, this));
        }
    }
}
