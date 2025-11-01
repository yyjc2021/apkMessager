package p000X;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class GUD implements DialogInterface.OnClickListener {
    public static final GUD A00 = new GUD();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
