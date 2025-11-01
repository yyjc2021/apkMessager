package p000X;

import android.content.DialogInterface;

/* renamed from: X.Jvd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnShowListenerC42110Jvd implements DialogInterface.OnShowListener {
    public final /* synthetic */ C42553KBz A00;

    public DialogInterfaceOnShowListenerC42110Jvd(C42553KBz c42553KBz) {
        this.A00 = c42553KBz;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        InterfaceC44574Kyu interfaceC44574Kyu = this.A00.A06;
        if (interfaceC44574Kyu != null) {
            interfaceC44574Kyu.CUH();
        }
    }
}
