package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.BfU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24419BfU extends C1H4 {
    public UBW A00;
    public MigColorScheme A01;
    public String A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A01;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        String strA08 = AbstractC480029j.A08(c479229a, 2132025291);
        UBW ubw = this.A00;
        C24750yX.A0G(ubw, 0);
        DBB.A06(dbbA00, ubw, "", strA08, this.A03);
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        String str = this.A02;
        String strA0q = AbstractC22360AkL.A0q(c41681s6.A0C);
        C24750yX.A0C(strA0q);
        String strA09 = (str == null || str.length() == 0) ? AbstractC480029j.A09(c479229a, strA0q, 2132025293) : AbstractC22356AkH.A0t(c479229a, C18O.A0w(str, " ", 0).get(0), strA0q, 2132025292);
        int iA00 = EnumC45451zD.A07.A00();
        C24750yX.A0G(migColorScheme, 0);
        DBB.A08(dbbA00, D9Y.A01(migColorScheme, strA09, iA00, i, i2));
        return dbbA00.A0A();
    }
}
