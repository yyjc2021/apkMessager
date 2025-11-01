package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCZ implements DialogInterface.OnClickListener {
    public static final DCZ A00 = new DCZ();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
