package p000X;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: X.JvZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnDismissListenerC42106JvZ implements DialogInterface.OnDismissListener {
    public static final DialogInterfaceOnDismissListenerC42106JvZ A00 = new DialogInterfaceOnDismissListenerC42106JvZ();

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0K(dialogInterface, "null cannot be cast to non-null type android.app.Dialog");
        AbstractC41942Js9.A02((Dialog) dialogInterface);
    }
}
