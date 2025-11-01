package p000X;

import android.app.AlertDialog;
import android.content.DialogInterface;

/* renamed from: X.JvO */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnClickListenerC42095JvO implements DialogInterface.OnClickListener {
    public static final DialogInterfaceOnClickListenerC42095JvO A00 = new DialogInterfaceOnClickListenerC42095JvO();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AlertDialog alertDialog = AbstractC40564JJf.A00;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AbstractC40564JJf.A00 = null;
    }
}
