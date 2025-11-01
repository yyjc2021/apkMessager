package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bh2 */
/* loaded from: classes6.dex */
public final class C24515Bh2 extends C1H4 {
    public C273418w A00;
    public C26173CVz A01;
    public MigColorScheme A02;
    public ImmutableList A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jA04 = AbstractC165617oR.A04();
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61692qy.A01(c29xA0d, num, AbstractC165607oQ.A0f(iBHB), 2), num, C22597AoG.A00(this, 20));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C26173CVz c26173CVz = this.A01;
        ImmutableList immutableList = this.A03;
        boolean z = this.A04;
        C24750yX.A0G(c26173CVz, 1);
        C24750yX.A0G(immutableList, 2);
        C24516Bh3 c24516Bh3 = new C24516Bh3();
        c24516Bh3.A01 = c26173CVz;
        c24516Bh3.A03 = immutableList;
        c24516Bh3.A04 = z;
        c24516Bh3.A02 = migColorScheme;
        c24516Bh3.A00 = C273518x.A00(82999);
        return new C22828AsM(AbstractC22358AkJ.A0S(c24516Bh3, c41681s6, c2h4A0V, c29xA0Y), null, null, null, null, null, jA04, jA04, false, false, false, false, true, true);
    }
}
