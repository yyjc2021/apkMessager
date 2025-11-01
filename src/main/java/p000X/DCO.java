package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCO implements DialogInterface.OnClickListener {
    public static final DCO A00 = new DCO();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
