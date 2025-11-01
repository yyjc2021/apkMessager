package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bgl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24498Bgl extends C1H4 {
    public C26869Ckt A00;
    public MigColorScheme A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A01)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        AbstractC22362AkN.A1T(this.A01, c93934aXA0h, zA1b);
        C28261DSh.A01(c2h4A0V, c93934aXA0h, this, 132);
        MigColorScheme migColorScheme = this.A01;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023099);
        String str = this.A02;
        if (str == null) {
            str = "";
        }
        String strA09 = AbstractC480029j.A09(c2h4A0V, str, 2132023098);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(BT7.A00(this.A04 ? DFG.A00(this, 157) : DFG.A00(this, 158), AbstractC480029j.A08(c2h4A0V, this.A04 ? 2132023100 : 2132023068), AbstractC480029j.A08(c2h4A0V, this.A03 ? 2132023069 : 2132022297), this, 156), CAZ.A00(COA.A0t, null), strA09, null, strA08, null, zA1b, true), null, migColorScheme, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
