package p000X;

/* renamed from: X.Hym, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37847Hym extends C4JS {
    public final /* synthetic */ K5N A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;

    public C37847Hym(K5N k5n, String str, boolean z) {
        this.A00 = k5n;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // p000X.C4JS
    public void A03(C4AG c4ag) {
        boolean zBXc = c4ag.BXc();
        float fB7m = c4ag.B7m();
        Object objBAr = c4ag.BAr();
        if (objBAr != null) {
            K5N.A07(c4ag, this.A00, objBAr, this.A01, fB7m, zBXc, this.A02, false);
        } else if (zBXc) {
            K5N.A08(c4ag, this.A00, this.A01, new NullPointerException(), true);
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        K5N.A08(c4ag, this.A00, this.A01, c4ag.Anr(), true);
    }

    @Override // p000X.C4JS, p000X.AnonymousClass495
    public void CN0(C4AG c4ag) {
        boolean zBXc = c4ag.BXc();
        float fB7m = c4ag.B7m();
        K5N k5n = this.A00;
        if (!K5N.A0C(c4ag, k5n, this.A01)) {
            c4ag.AGF();
            return;
        }
        if (zBXc) {
            return;
        }
        HWS hws = k5n.A04;
        HTj hTj = hws.A03;
        if (hTj.A02(3) != null) {
            hTj.A02++;
            HWS.A05(hws, fB7m);
            hTj.A04();
        }
    }
}
