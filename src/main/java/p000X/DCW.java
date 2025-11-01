package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCW implements DialogInterface.OnClickListener {
    public static final DCW A00 = new DCW();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
