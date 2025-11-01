package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DDA implements DialogInterface.OnClickListener {
    public static final DDA A00 = new DDA();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
