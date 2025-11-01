package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* renamed from: X.BcP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24228BcP extends C1H4 {
    public FbUserSession A00;
    public C26886ClA A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, zA1b ? 1 : 0, AbstractC22357AkI.A0A());
        C41681s6 c41681s6 = c479229a.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        FbUserSession fbUserSession = this.A00;
        CAZ cazA00 = CAZ.A00(COA.A05, null);
        C24069BZq c24069BZqA05 = C25448Bwm.A05(c41681s6);
        c24069BZqA05.A2O(fbUserSession);
        C24069BZq.A07(c24069BZqA05, cazA00, this.A02);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c24069BZqA05.A1z(anonymousClass277, zA1b ? 1 : 0);
        C25448Bwm c25448BwmA06 = C24069BZq.A06(c24069BZqA05);
        C24750yX.A0C(c25448BwmA06);
        arrayListA0t.add(c25448BwmA06);
        C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s6);
        c22790ArhA05.A0K();
        c22790ArhA05.A2P(EnumC45451zD.A04.sizeRes);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        c22790ArhA05.A21(anonymousClass2772, enumC45451zD.sizeRes);
        C2HE c2heA05 = C2H9.A05(c41681s6, zA1b ? 1 : 0);
        c2heA05.A2p(this.A02);
        c2heA05.A2h(2132022227);
        c2heA05.A2U();
        c2heA05.A2a();
        c2heA05.A2Q();
        C22790Arh.A07(c22790ArhA05, c2heA05, AnonymousClass277.TOP, zA1b ? 1 : 0);
        C2HE c2heA052 = C2H9.A05(c41681s6, zA1b ? 1 : 0);
        c2heA052.A2p(this.A02);
        c2heA052.A2h(2132022226);
        AbstractC22357AkI.A1N(c2heA052);
        C22790Arh.A07(c22790ArhA05, c2heA052, anonymousClass277, EnumC45451zD.A06.sizeRes);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A2R(this.A02);
        c22824AsIA05.A2Q(2132022225);
        AbstractC165617oR.A1L(c22824AsIA05, E3Y.A00(this, 49));
        AbstractC165617oR.A1J(c22824AsIA05, enumC45451zD, anonymousClass277);
        C22789Arg c22789ArgA06 = C22790Arh.A06(c22824AsIA05.A2N(), c22790ArhA05);
        if (c22789ArgA06 != null) {
            arrayListA0t.add(c22789ArgA06);
        }
        C26T c26t = new C26T(null, null, null, null, null, arrayListA0t, zA1b);
        c29xA00.A01(c26t.A0J(), c41681s6);
        return c26t;
    }
}
