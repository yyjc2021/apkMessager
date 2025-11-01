package p000X;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class GUJ implements DialogInterface.OnClickListener {
    public static final GUJ A00 = new GUJ();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
