package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BaJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24098BaJ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C273418w c273418wA00 = C273318u.A00(67730);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22450Alq(c273418wA00, 20));
        DBB dbbA00 = c27464CvYA0T.A00(c479229a.A06, this.A01);
        C27808D5i c27808D5i = new C27808D5i();
        c27808D5i.A01 = c2jgA00.A00();
        c27808D5i.A06(AbstractC480029j.A08(c479229a, 2132027036), EnumC144606p6.A04);
        c27808D5i.A06(AbstractC480029j.A08(c479229a, 2132027035), EnumC144606p6.A03);
        c27808D5i.A06(AbstractC480029j.A08(c479229a, 2132027038), EnumC144606p6.A05);
        c27808D5i.A03(new DQH(c273418wA00, c2jgA00, 0));
        DBB.A04(c27808D5i, dbbA00);
        dbbA00.A0C(2132027034);
        return dbbA00.A0A();
    }
}
