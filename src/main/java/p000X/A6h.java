package p000X;

import android.content.DialogInterface;

/* loaded from: classes5.dex */
public final class A6h implements DialogInterface.OnClickListener {
    public final /* synthetic */ C0M4 A00;
    public final /* synthetic */ C8JM A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public A6h(C0M4 c0m4, C8JM c8jm, String str, String str2, boolean z) {
        this.A01 = c8jm;
        this.A02 = str;
        this.A00 = c0m4;
        this.A03 = str2;
        this.A04 = z;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C8JM c8jm = this.A01;
        String str = this.A02;
        C8JM.A09(c8jm, "meetup_creator_end_room_confirmation_chosen", str, null);
        AbstractC165627oS.A1P(C78343kV.A03, "meetup_creator_end_room_confirmation_chosen", str);
        C0M4 c0m4 = this.A00;
        ((C176318La) c0m4.get()).A04();
        ((C176318La) c0m4.get()).A05(this.A03, this.A04);
    }
}
