package p000X;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class DBc implements DialogInterface.OnClickListener {
    public final /* synthetic */ C2ON A00;
    public final /* synthetic */ C27862DAx A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public DBc(C2ON c2on, C27862DAx c27862DAx, String str, String str2, boolean z, boolean z2, boolean z3) {
        this.A01 = c27862DAx;
        this.A00 = c2on;
        this.A03 = str;
        this.A02 = str2;
        this.A06 = z;
        this.A05 = z2;
        this.A04 = z3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C27862DAx c27862DAx = this.A01;
        C27862DAx.A06(this.A00, c27862DAx, AbstractC18180ln.A0g(this.A02), "hide_ai_dialog_cancel_clicked", this.A03, C27862DAx.A04(this.A06, this.A05, this.A04), C05A.A0E());
    }
}
