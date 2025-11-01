package p000X;

import android.content.DialogInterface;

/* renamed from: X.Jv3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnCancelListenerC42075Jv3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ C42553KBz A00;

    public DialogInterfaceOnCancelListenerC42075Jv3(C42553KBz c42553KBz) {
        this.A00 = c42553KBz;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        InterfaceC44574Kyu interfaceC44574Kyu = this.A00.A06;
        if (interfaceC44574Kyu != null) {
            interfaceC44574Kyu.onCancel();
        }
    }
}
