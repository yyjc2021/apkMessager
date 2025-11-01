package p000X;

import com.facebook.smartcapture.capture.SelfieEvidence;
import com.facebook.smartcapture.view.SelfieCaptureActivity;

/* loaded from: classes10.dex */
public final class RRK implements Runnable {
    public static final String __redex_internal_original_name = "SelfieCaptureActivity$onCaptureFinished$1";
    public final /* synthetic */ SelfieEvidence A00;
    public final /* synthetic */ SelfieCaptureActivity A01;

    public RRK(SelfieEvidence selfieEvidence, SelfieCaptureActivity selfieCaptureActivity) {
        this.A01 = selfieCaptureActivity;
        this.A00 = selfieEvidence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SelfieCaptureActivity selfieCaptureActivity = this.A01;
        if (selfieCaptureActivity.isFinishing() || selfieCaptureActivity.isDestroyed()) {
            return;
        }
        SelfieCaptureActivity.A0A(this.A00, selfieCaptureActivity);
    }
}
