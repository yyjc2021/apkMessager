package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCR implements DialogInterface.OnClickListener {
    public static final DCR A00 = new DCR();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
