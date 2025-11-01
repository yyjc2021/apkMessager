package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCS implements DialogInterface.OnClickListener {
    public static final DCS A00 = new DCS();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
