package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCL implements DialogInterface.OnClickListener {
    public static final DCL A00 = new DCL();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
