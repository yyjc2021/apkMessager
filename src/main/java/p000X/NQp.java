package p000X;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class NQp implements DialogInterface.OnClickListener {
    public static final NQp A00 = new NQp();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
    }
}
