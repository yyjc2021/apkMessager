package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCJ implements DialogInterface.OnClickListener {
    public static final DCJ A00 = new DCJ();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
