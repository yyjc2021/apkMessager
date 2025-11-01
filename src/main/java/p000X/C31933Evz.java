package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Evz */
/* loaded from: classes7.dex */
public final class C31933Evz extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public G6C A02;
    public C35465Gsm A03;
    public InterfaceC36383HQi A04;
    public MigColorScheme A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Function1 c22538AnI;
        C24750yX.A0G(c479229a, 0);
        C271918d c271918dA00 = C271918d.A00(147996);
        C271818c c271818cA00 = C271818c.A00(83276);
        G6C g6c = this.A02;
        if (!AbstractC33379FoY.A00(g6c)) {
            FbUserSession fbUserSession = this.A01;
            Cn6 cn6 = (Cn6) c271818cA00.get();
            C24750yX.A0G(fbUserSession, 0);
            C28061Ce c28061CeA06 = AbstractC33637Fsw.A03;
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
            if (!fbUserSessionImpl.A04) {
                c28061CeA06 = c28061CeA06.A06(fbUserSessionImpl.A00);
            }
            if (C273418w.A0B(cn6.A00).Atr(c28061CeA06, 0) <= 3 && g6c.A0G.A0G) {
                MigColorScheme migColorScheme = this.A05;
                Object obj = c271818cA00.get();
                c271918dA00.get();
                C29Y c29y = C29X.A02;
                int iBHB = migColorScheme.BHB();
                Integer num = C0RG.A00;
                C29X c29xA00 = C61672qw.A00(C61672qw.A00(AbstractC165637oT.A0V(num, new C480229l(iBHB), 2), num, 100.0f, 0), C0RG.A01, 0.0f, 1);
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A00 = C1GB.A00(c41681s6);
                C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A00, 0);
                Context contextA00 = AbstractC480329m.A00(c2h4A00);
                String strA0k = C18O.A0k(C1CO.A08(), 1189796822509879817L);
                if (strA0k.length() == 0) {
                    strA0k = contextA00.getString(2132033321);
                }
                c2heA0p.A2q(strA0k);
                c2heA0p.A2o(C29T.A0A);
                c2heA0p.A2V();
                c2heA0p.A2Q();
                AbstractC165617oR.A1H(c2heA0p, EnumC45451zD.A03);
                AbstractC93744aC.A1E(c2heA0p, EnumC45451zD.A04);
                AbstractC22355AkG.A1H(c2heA0p, new C22428AlS(1, fbUserSession, obj, c2h4A00, this));
                AbstractC22358AkJ.A1H(c2h4A00, migColorScheme, c2heA0p);
                return C2H5.A0E(c41681s6, c2h4A00, c29xA00);
            }
        }
        FbUserSession fbUserSession2 = this.A01;
        MigColorScheme migColorScheme2 = this.A05;
        int i = this.A00;
        C29Y c29y2 = C29X.A02;
        Integer num2 = C0RG.A00;
        C29X c29xA0W = AbstractC22362AkN.A0W(C61672qw.A00(C61682qx.A00(AbstractC165637oT.A0V(num2, new C480229l(i), 2), C0RG.A0C, 0, Double.doubleToRawLongBits(70.0d)), num2, 100.0f, 0), AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC22359AkK.A07()), 0, Double.doubleToRawLongBits(10.0d));
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C34416GQh c34416GQh = g6c.A0G;
        boolean z = c34416GQh.A0E;
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A002.A00);
        c22824AsIA05.A2L("");
        c22824AsIA05.A0q(100.0f);
        c22824AsIA05.A0a(50.0f);
        if (z) {
            boolean z2 = c34416GQh.A0G;
            c22824AsIA05.A2Q(z2 ? 2132033324 : 2132023198);
            c22824AsIA05.A2M(AbstractC33379FoY.A00(g6c));
            c22824AsIA05.A2R(migColorScheme2);
            c22538AnI = z2 ? new C22538AnI(47, c2h4A002, this) : new C22667ApT(27, c2h4A002, this, fbUserSession2);
        } else {
            c22824AsIA05.A2Q(2132026008);
            c22824AsIA05.A2R(migColorScheme2);
            c22538AnI = new C22538AnI(46, c2h4A002, this);
        }
        AbstractC165617oR.A1L(c22824AsIA05, c22538AnI);
        return AbstractC165607oQ.A0Z(c22824AsIA05.A2N(), c41681s62, c2h4A002, c29xA0W);
    }
}
