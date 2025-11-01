package p000X;

import com.facebook.smartcapture.view.IdCaptureActivity;

/* loaded from: classes10.dex */
public final class RNS implements Runnable {
    public static final String __redex_internal_original_name = "IdCaptureActivity$onCreditCardResultAvailable$1";
    public final /* synthetic */ IdCaptureActivity A00;

    public RNS(IdCaptureActivity idCaptureActivity) {
        this.A00 = idCaptureActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IdCaptureActivity idCaptureActivity = this.A00;
        idCaptureActivity.finish();
        idCaptureActivity.A2f().logFlowEnd();
    }
}
