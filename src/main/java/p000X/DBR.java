package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DBR implements DialogInterface.OnCancelListener {
    public static final DBR A00 = new DBR();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }
}
