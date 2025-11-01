package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DC9 implements DialogInterface.OnClickListener {
    public static final DC9 A00 = new DC9();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
