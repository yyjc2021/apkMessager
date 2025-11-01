package p000X;

import android.content.DialogInterface;
import com.facebook.smartcapture.logging.CancelReason;
import com.facebook.smartcapture.view.IdCaptureBaseActivity;

/* renamed from: X.QpH */
/* loaded from: classes10.dex */
public final class DialogInterfaceOnDismissListenerC54105QpH implements DialogInterface.OnDismissListener {

    /* renamed from: $t */
    public final int f3131$t;
    public final Object A00;

    public DialogInterfaceOnDismissListenerC54105QpH(Object obj, int i) {
        this.f3131$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.f3131$t;
        Object obj = this.A00;
        if (2 - i != 0) {
            ((C51409Osh) obj).A03 = false;
            return;
        }
        IdCaptureBaseActivity idCaptureBaseActivity = (IdCaptureBaseActivity) obj;
        idCaptureBaseActivity.setResult(0);
        idCaptureBaseActivity.finish();
        idCaptureBaseActivity.A2f().logFlowCancel(CancelReason.ENCRYPTION_FAILURE);
    }
}
