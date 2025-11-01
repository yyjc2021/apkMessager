package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCP implements DialogInterface.OnClickListener {
    public static final DCP A00 = new DCP();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
