package p000X;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class GUI implements DialogInterface.OnClickListener {
    public static final GUI A00 = new GUI();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
