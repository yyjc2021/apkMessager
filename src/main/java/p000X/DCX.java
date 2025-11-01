package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCX implements DialogInterface.OnClickListener {
    public static final DCX A00 = new DCX();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
