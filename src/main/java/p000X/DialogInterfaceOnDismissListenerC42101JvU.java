package p000X;

import android.content.DialogInterface;

/* renamed from: X.JvU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnDismissListenerC42101JvU implements DialogInterface.OnDismissListener {
    public final /* synthetic */ C42553KBz A00;

    public DialogInterfaceOnDismissListenerC42101JvU(C42553KBz c42553KBz) {
        this.A00 = c42553KBz;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        InterfaceC44574Kyu interfaceC44574Kyu = this.A00.A06;
        if (interfaceC44574Kyu != null) {
            interfaceC44574Kyu.onDismiss();
        }
    }
}
