package p000X;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class GUF implements DialogInterface.OnClickListener {
    public static final GUF A00 = new GUF();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
