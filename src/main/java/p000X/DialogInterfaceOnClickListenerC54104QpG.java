package p000X;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.facebook.smartcapture.logging.CancelReason;
import com.facebook.smartcapture.view.IdCaptureBaseActivity;

/* renamed from: X.QpG */
/* loaded from: classes10.dex */
public final class DialogInterfaceOnClickListenerC54104QpG implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f3130$t;
    public final Object A00;

    public DialogInterfaceOnClickListenerC54104QpG(Object obj, int i) {
        this.f3130$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f3130$t) {
            case 0:
                ((C51409Osh) this.A00).A07.A01("android.permission.CAMERA");
                break;
            case 1:
                Intent intent = new Intent(AbstractC44809L6o.A00(4));
                C51409Osh c51409Osh = (C51409Osh) this.A00;
                intent.setData(Uri.fromParts("package", c51409Osh.requireContext().getPackageName(), null));
                c51409Osh.startActivity(intent);
                c51409Osh.A04 = false;
                break;
            default:
                IdCaptureBaseActivity idCaptureBaseActivity = (IdCaptureBaseActivity) this.A00;
                idCaptureBaseActivity.setResult(0);
                idCaptureBaseActivity.finish();
                idCaptureBaseActivity.A2f().logFlowCancel(CancelReason.PHOTO_SAVE_FAILURE);
                break;
        }
    }
}
