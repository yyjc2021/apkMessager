package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bp5 */
/* loaded from: classes6.dex */
public final class C25014Bp5 extends C1H4 {
    public final C29X A00;
    public final CJ9 A01;
    public final BW5 A02;
    public final BW6 A03;
    public final MigColorScheme A04;
    public final boolean A05;

    public C25014Bp5(C29X c29x, CJ9 cj9, BW5 bw5, BW6 bw6, MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0G(migColorScheme, 1);
        this.A04 = migColorScheme;
        this.A02 = bw5;
        this.A03 = bw6;
        this.A01 = cj9;
        this.A05 = z;
        this.A00 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        BZ5 bz5A05 = C25451Bwp.A05(AbstractC165617oR.A0I(c479229a));
        bz5A05.A2P(this.A04);
        BW5 bw5 = this.A02;
        C25451Bwp c25451Bwp = bz5A05.A01;
        c25451Bwp.A01 = bw5;
        c25451Bwp.A02 = this.A03;
        c25451Bwp.A00 = this.A01;
        c25451Bwp.A04 = this.A05;
        AbstractC49322Fi.A00(bz5A05, this.A00);
        C25451Bwp c25451BwpA2N = bz5A05.A2N();
        C24750yX.A0C(c25451BwpA2N);
        return c25451BwpA2N;
    }
}
