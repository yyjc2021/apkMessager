package p000X;

import android.content.DialogInterface;

/* renamed from: X.Jv6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnCancelListenerC42077Jv6 implements DialogInterface.OnCancelListener {
    public static final DialogInterfaceOnCancelListenerC42077Jv6 A00 = new DialogInterfaceOnCancelListenerC42077Jv6();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }
}
