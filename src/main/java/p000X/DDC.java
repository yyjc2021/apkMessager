package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DDC implements DialogInterface.OnClickListener {
    public static final DDC A00 = new DDC();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
