package p000X;

import android.content.DialogInterface;

/* renamed from: X.NQc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class DialogInterfaceOnClickListenerC48739NQc implements DialogInterface.OnClickListener {
    public final OWi A00;
    public final N2Z A01;
    public final InterfaceC50609ObP A02;
    public final /* synthetic */ NvZ A03;

    public DialogInterfaceOnClickListenerC48739NQc(OWi oWi, N2Z n2z, NvZ nvZ, InterfaceC50609ObP interfaceC50609ObP) {
        this.A03 = nvZ;
        this.A02 = interfaceC50609ObP;
        this.A01 = n2z;
        this.A00 = oWi;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        OWi oWi = this.A00;
        InterfaceC50609ObP interfaceC50609ObP = this.A02;
        oWi.BPp(this.A01, ML3.DIALOG_BUTTON, interfaceC50609ObP);
    }
}
