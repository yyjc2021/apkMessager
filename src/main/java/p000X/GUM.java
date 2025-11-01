package p000X;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class GUM implements DialogInterface.OnClickListener {
    public static final GUM A00 = new GUM();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
