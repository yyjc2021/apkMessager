package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.List;
import java.util.Set;

/* renamed from: X.Bg5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24456Bg5 extends C1H4 {
    public FbUserSession A00;
    public BTJ A01;
    public CWT A02;
    public MigColorScheme A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        C2HE c2heA05;
        Integer num;
        int i;
        C29T c29t;
        String strA0y;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A00, zA1b ? 1 : 0));
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num2 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(null, num2, c2gd, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        long jA052 = C18O.A05(enumC45451zD2);
        C29X c29xA00 = C61682qx.A00(c29xA01, C0RG.A0C, 1, jA05);
        Integer num3 = C0RG.A0N;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, 1, jA052);
        BTJ btj = this.A01;
        if (btj.A02) {
            boolean zIsEmpty = ((Set) btj.A01).isEmpty();
            boolean z = !zIsEmpty;
            c41681s6 = c2h4A0V.A00;
            c2heA05 = C2H9.A05(c41681s6, zA1b ? 1 : 0);
            AbstractC165607oQ.A1S(c2heA05, c2h4A0V, 2132018214);
            c29t = C29T.A03;
            c2heA05.A2b();
            c2heA05.A2n(!zIsEmpty ? C29V.A06 : C29V.A05);
            C29972E3n c29972E3n = new C29972E3n(36, c2h4A0V, fbUserSession, this);
            num = C0RG.A1G;
            i = 2;
            AbstractC22361AkM.A1D(c2heA05, c29xA002, num, c29972E3n, 2);
            c2heA05.A2p(this.A03);
            c2heA05.A2M(z);
            AbstractC22353AkE.A1H(c2heA05, c2h4A0V, 2132018214);
            c2heA05.A28("android.widget.Button");
        } else {
            c41681s6 = c2h4A0V.A00;
            c2heA05 = C2H9.A05(c41681s6, zA1b ? 1 : 0);
            C22399Akz c22399Akz = new C22399Akz(this, 49);
            num = C0RG.A1G;
            i = 2;
            AbstractC22361AkM.A1D(c2heA05, c29xA002, num, c22399Akz, 2);
            AbstractC165607oQ.A1S(c2heA05, c2h4A0V, 2132018215);
            c29t = C29T.A03;
            c2heA05.A2b();
            AbstractC22353AkE.A1H(c2heA05, c2h4A0V, 2132018215);
            c2heA05.A28("android.widget.Button");
            c2heA05.A2p(this.A03);
            AbstractC22352AkD.A1N(c2heA05);
        }
        C2H9 c2h9A2N = c2heA05.A2N();
        C24750yX.A0F(c2h9A2N);
        c2h4A0V.A00(c2h9A2N);
        Integer num4 = C0RG.A01;
        C29X c29xA003 = C61672qw.A00(null, num4, 1.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, C24750yX.areEqual(this.A04, num4.intValue() != 0 ? "GENAI_REMINDER" : "GENAI_SUBSCRIPTION") ? 2132018204 : 2132018220);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA052 = C2H9.A05(c41681s63, zA1b ? 1 : 0);
        AbstractC22358AkJ.A1T(c2heA052, strA08);
        c2heA052.A2Q();
        c2heA052.A0Y(1.0f);
        c2heA052.A2p(this.A03);
        c2heA052.A2D(true);
        c2heA052.A2L(strA08);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA052);
        BTJ btj2 = this.A01;
        if (btj2.A02) {
            strA0y = AbstractC22355AkG.A0t(c2h4A0V2, ((Set) btj2.A01).size(), 2132018221);
        } else {
            strA0y = AbstractC22362AkN.A0y(AbstractC165607oQ.A09(c41681s63), (List) btj2.A00, R.plurals._name_removed__res_0x7f12000d);
            C24750yX.A0F(strA0y);
        }
        C2HE c2heA053 = C2H9.A05(c41681s63, zA1b ? 1 : 0);
        AbstractC165627oS.A1O(c2heA053, strA0y);
        c2heA053.A2Q();
        c2heA053.A0Y(1.0f);
        c2heA053.A2p(this.A03);
        c2heA053.A2L(strA0y);
        AbstractC22358AkJ.A1C(c2heA053.A2N(), c41681s6, c2h4A0V2, c2h4A0V, c29xA003);
        String strA082 = AbstractC480029j.A08(c2h4A0V, this.A01.A02 ? 2132018212 : 2132018216);
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, strA082, zA1b ? 1 : 0);
        c2heA0f.A2o(c29t);
        AbstractC22352AkD.A1N(c2heA0f);
        AbstractC22361AkM.A1D(c2heA0f, C61682qx.A00(AbstractC22362AkN.A0c(C61692qy.A01(null, num2, c2gd, 1), enumC45451zD2, num3, 1), num2, 1, C18O.A05(enumC45451zD)), num, C29967E3i.A00(this, zA1b ? 1 : 0), i);
        c2heA0f.A2p(this.A03);
        c2heA0f.A2L(strA082);
        c2heA0f.A28("android.widget.Button");
        AbstractC93744aC.A1H(c2h4A0V, c2heA0f);
        return C2H5.A0Y(c41681s62, c2h4A0V, c29xA0d);
    }
}
