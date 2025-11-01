package p000X;

import android.content.DialogInterface;

/* renamed from: X.A6y, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class DialogInterfaceOnDismissListenerC21090A6y implements DialogInterface.OnDismissListener {
    public final /* synthetic */ C8BT A00;
    public final /* synthetic */ boolean A01;

    public DialogInterfaceOnDismissListenerC21090A6y(C8BT c8bt, boolean z) {
        this.A00 = c8bt;
        this.A01 = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) AbstractC29061Hl.A06(this.A00.A00, 65971);
        boolean z = this.A01;
        C8p4.A00(((C191188zH) interfaceC22288Aj8).A01, null, AbstractC165637oT.A0n(), z ? "soft_caller_friction_ignored_e2ee" : "soft_caller_friction_ignored", null, false);
    }
}
