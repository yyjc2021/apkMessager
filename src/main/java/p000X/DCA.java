package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DCA implements DialogInterface.OnClickListener {
    public static final DCA A00 = new DCA();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
