package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCH implements DialogInterface.OnClickListener {
    public static final DCH A00 = new DCH();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
