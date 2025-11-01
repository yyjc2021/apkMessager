package p000X;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class NQb implements DialogInterface.OnClickListener {
    public final /* synthetic */ DialogInterface.OnClickListener A00;
    public final /* synthetic */ MVO A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public NQb(DialogInterface.OnClickListener onClickListener, MVO mvo, String str, String str2) {
        this.A01 = mvo;
        this.A02 = str;
        this.A03 = str2;
        this.A00 = onClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        MVO mvo = this.A01;
        AbstractC22359AkK.A1Q(mvo.A04.edit(), C1DM.A4D);
        C136166Zx.A01(mvo.A03, "accept_participants_dialog", this.A02, this.A03);
        this.A00.onClick(dialogInterface, i);
    }
}
