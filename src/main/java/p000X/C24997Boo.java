package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Boo */
/* loaded from: classes6.dex */
public final class C24997Boo extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public E82 A02;
    public MigColorScheme A03;
    public boolean A04;

    public C24997Boo(FbUserSession fbUserSession, C29X c29x, E82 e82, MigColorScheme migColorScheme, boolean z) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A00 = fbUserSession;
        this.A03 = migColorScheme;
        this.A04 = z;
        this.A01 = c29x;
        this.A02 = e82;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A04;
        String strA08 = AbstractC480029j.A08(c479229a, z ? 2132031356 : 2132031357);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61682qx.A00(AbstractC93754aD.A0S(num, 1.0f, 1), C0RG.A0C, 0, AbstractC26653ChN.A00);
        float fA00 = C0CS.A00(AbstractC480329m.A00(c479229a), 10.0f);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA002 = AbstractC22360AkL.A0W(C61692qy.A01(AbstractC165637oT.A0U(C61692qy.A01(c29xA00, C0RG.A00, new C64X(fA00, z ? migColorScheme.BCL() : migColorScheme.BCJ()), 2), strA08, 0), num, "android.widget.Button", 0), new C22819AsD(this, 8), 2).A00(this.A01);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        c2heA0p.A2b();
        c2heA0p.A2U();
        c2heA0p.A2q(strA08);
        c2heA0p.A2p(this.A03);
        c2heA0p.A2g(1);
        c2heA0p.A0w(6.0f);
        c2heA0p.A1o(c28u);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA002);
    }
}
