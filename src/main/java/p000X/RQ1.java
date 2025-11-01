package p000X;

import com.facebook.cameracore.camerasdk.common.CameraStateException;

/* loaded from: classes10.dex */
public final class RQ1 implements Runnable {
    public static final String __redex_internal_original_name = "ErrorStateCallbackWrapper$1";
    public final /* synthetic */ CameraStateException A00;
    public final /* synthetic */ C54348R1v A01;

    public RQ1(CameraStateException cameraStateException, C54348R1v c54348R1v) {
        this.A01 = c54348R1v;
        this.A00 = cameraStateException;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54348R1v.A00(this.A00, this.A01);
    }
}
