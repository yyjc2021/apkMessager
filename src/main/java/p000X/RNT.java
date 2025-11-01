package p000X;

import android.app.AlertDialog;
import android.view.ContextThemeWrapper;
import com.facebook.smartcapture.view.IdCaptureActivity;

/* loaded from: classes10.dex */
public final class RNT implements Runnable {
    public static final String __redex_internal_original_name = "IdCaptureActivity$showDialogForUnrecoverableErrorAndDismiss$1";
    public final /* synthetic */ IdCaptureActivity A00;

    public RNT(IdCaptureActivity idCaptureActivity) {
        this.A00 = idCaptureActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IdCaptureActivity idCaptureActivity = this.A00;
        if (idCaptureActivity.isFinishing()) {
            return;
        }
        new AlertDialog.Builder(new ContextThemeWrapper(idCaptureActivity, idCaptureActivity.A2e().A00)).setTitle(2132032631).setCancelable(false).setPositiveButton(2132032632, new DialogInterfaceOnClickListenerC54104QpG(idCaptureActivity, 2)).show();
    }
}
