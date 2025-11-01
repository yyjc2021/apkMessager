package p000X;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class GUK implements DialogInterface.OnClickListener {
    public static final GUK A00 = new GUK();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
