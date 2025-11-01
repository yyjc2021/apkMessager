package p000X;

import android.content.DialogInterface;

/* renamed from: X.DCh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC27893DCh implements DialogInterface.OnClickListener {
    public static final DialogInterfaceOnClickListenerC27893DCh A00 = new DialogInterfaceOnClickListenerC27893DCh();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (dialogInterface == null) {
            throw AnonymousClass001.A0O();
        }
        dialogInterface.dismiss();
    }
}
