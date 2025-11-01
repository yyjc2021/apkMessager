package p000X;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class GUO implements DialogInterface.OnClickListener {
    public static final GUO A00 = new GUO();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
