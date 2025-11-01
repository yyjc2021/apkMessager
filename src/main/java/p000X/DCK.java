package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCK implements DialogInterface.OnClickListener {
    public static final DCK A00 = new DCK();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
