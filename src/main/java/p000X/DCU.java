package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCU implements DialogInterface.OnClickListener {
    public static final DCU A00 = new DCU();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
