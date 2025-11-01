package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bdp */
/* loaded from: classes6.dex */
public final class C24316Bdp extends C1H4 {
    public FbUserSession A00;
    public C26744Cir A01;
    public MigColorScheme A02;
    public String A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A02;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        C27808D5i c27808D5i = new C27808D5i();
        C27808D5i.A00(c27808D5i, this, 0);
        String str = this.A03;
        c27808D5i.A01 = str;
        c27808D5i.A04(AbstractC480029j.A08(c479229a, 2132020195), AbstractC480029j.A08(c479229a, 2132020194), AbstractC33281bc.A00(C0RG.A0N));
        c27808D5i.A04(AbstractC480029j.A08(c479229a, 2132020187), AbstractC480029j.A08(c479229a, 2132020186), AbstractC33281bc.A00(C0RG.A00));
        String strA08 = AbstractC480029j.A08(c479229a, 2132020192);
        String strA082 = AbstractC480029j.A08(c479229a, 2132020191);
        Integer num = C0RG.A0C;
        c27808D5i.A04(strA08, strA082, AbstractC33281bc.A00(num));
        String strA083 = AbstractC480029j.A08(c479229a, 2132020190);
        String strA084 = AbstractC480029j.A08(c479229a, 2132020189);
        Integer num2 = C0RG.A01;
        c27808D5i.A04(strA083, strA084, AbstractC33281bc.A00(num2));
        DBB.A04(c27808D5i, dbbA00);
        dbbA00.A0C(2132020188);
        C29Y c29y = C29X.A02;
        C29X c29xA0U = AbstractC22360AkL.A0U(AbstractC93754aD.A0S(num2, 1.0f, 1), num, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        AbstractC93764aE.A0j(1, fbUserSession, str, migColorScheme);
        C196239Ms c196239Ms = new C196239Ms();
        c196239Ms.A00 = fbUserSession;
        c196239Ms.A02 = str;
        c196239Ms.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c196239Ms);
        return DBB.A00(c41681s6, c2h4A0V, c29xA0U, dbbA00);
    }
}
