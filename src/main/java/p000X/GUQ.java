package p000X;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class GUQ implements DialogInterface.OnClickListener {
    public static final GUQ A00 = new GUQ();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
