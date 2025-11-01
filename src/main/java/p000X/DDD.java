package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DDD implements DialogInterface.OnClickListener {
    public static final DDD A00 = new DDD();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
