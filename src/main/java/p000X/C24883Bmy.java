package p000X;

/* renamed from: X.Bmy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24883Bmy extends C1H4 {
    public final C1GB A00;
    public final C29X A01;

    public C24883Bmy(C1GB c1gb, C29X c29x) {
        C18P.A1I(c29x, c1gb);
        this.A01 = c29x;
        this.A00 = c1gb;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29x = this.A01;
        C1GB c1gb = this.A00;
        C39014Iem c39014Iem = new C39014Iem();
        c39014Iem.A04(1500L);
        c39014Iem.A00.A03 = 0.0f;
        c39014Iem.A01(1.0f);
        c39014Iem.A02(0.5f);
        C40832JUj c40832JUjA00 = c39014Iem.A00();
        C24750yX.A0C(c40832JUjA00);
        return new C25271BtR(c1gb, c29x, c40832JUjA00, C29990E4f.A00);
    }
}
