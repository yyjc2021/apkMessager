package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BgM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24473BgM extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29673DwS.A00(this, 3));
        C273418w c273418wA02 = AbstractC29061Hl.A02(this.A00, 82536);
        DBB dbbA00 = c27464CvYA0T.A00(c479229a.A06, this.A01);
        String strA08 = AbstractC480029j.A08(c479229a, 2132019035);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        String str = this.A03;
        if (str == null) {
            str = "The page";
        }
        DBB.A06(dbbA00, new DRI(2, c2jgA00, c479229a, this, c273418wA02), AbstractC480029j.A09(c479229a, str, 2132019034), strA08, zA1Y);
        return dbbA00.A0A();
    }
}
