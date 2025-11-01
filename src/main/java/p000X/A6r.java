package p000X;

import android.content.DialogInterface;

/* loaded from: classes5.dex */
public final class A6r implements DialogInterface.OnClickListener {
    public static final A6r A00 = new A6r();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
    }
}
