package p000X;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class GUL implements DialogInterface.OnClickListener {
    public static final GUL A00 = new GUL();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
