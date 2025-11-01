package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GvY implements InterfaceC36350HPb {
    public final /* synthetic */ long A00;
    public final /* synthetic */ GTD A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public GvY(GTD gtd, String str, String str2, long j, boolean z) {
        this.A01 = gtd;
        this.A04 = z;
        this.A00 = j;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // p000X.InterfaceC36350HPb
    public void onFailure(Throwable th) {
        GTD gtd = this.A01;
        GTD.A0A(gtd, this.A03, this.A04);
        AbstractC93744aC.A0O(gtd.A0L).flowEndFail(this.A00, "BlockUserPresenter::getMessengerBlockCallback", th.getMessage());
        GTD.A09(gtd, C0RG.A0j);
    }

    @Override // p000X.InterfaceC36350HPb
    public void onSuccess() {
        GTD gtd = this.A01;
        boolean z = this.A04;
        GTD.A0B(gtd, z);
        AbstractC93744aC.A0O(gtd.A0L).flowEndSuccess(this.A00);
        C476427v c476427v = gtd.A05;
        String str = this.A02;
        C34815Gfp c34815Gfp = new C34815Gfp();
        c34815Gfp.A00 = str;
        c34815Gfp.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c476427v.A03(c34815Gfp);
        GTD.A09(gtd, C0RG.A0Y);
    }
}
