package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bgv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24508Bgv extends C1H4 {
    public FbUserSession A00;
    public MemoryViewModel A01;
    public D9D A02;
    public MigColorScheme A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0g;
        C1GB c1gbA0P;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C36341hb c36341hbA0g = AbstractC22358AkJ.A0g();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        long jA06 = AbstractC22356AkH.A06();
        Integer num2 = C0RG.A0C;
        C29X c29xA0K = AbstractC22362AkN.A0K(C61682qx.A00(c29xA0d, num2, 0, jA06), 24.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num3 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num3, 100.0f, 0);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num4 = C0RG.A0Y;
        C29X c29xA003 = C61672qw.A00(C61692qy.A01(c29xA002, num4, c2gd, 1), num3, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A0q(100.0f);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V2, 2132025550);
        c2heA05.A2g(1);
        c2heA05.A2Y();
        c2heA05.A2U();
        c2heA05.A2Q();
        AbstractC22358AkJ.A1H(c2h4A0V2, this.A03, c2heA05);
        String str = this.A04;
        if (str == null) {
            c1gbA0g = AbstractC22352AkD.A0P();
        } else {
            C2HE c2heA052 = C2H9.A05(c41681s63, 0);
            c2heA052.A0q(100.0f);
            c2heA052.A2q(str);
            c2heA052.A2g(1);
            AbstractC22352AkD.A1O(c2heA052);
            c2heA052.A2U();
            c2heA052.A2Q();
            c1gbA0g = AbstractC22353AkE.A0g(this.A03, c2heA052);
        }
        AbstractC22358AkJ.A1C(c1gbA0g, c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        String strA0C = AbstractC480329m.A01(c2h4A0V).A0C(EnumC34121dP.A03.contentDescriptionResId);
        MigColorScheme migColorScheme = this.A03;
        C9YR c9yr = C9YR.A04;
        C9NO c9no = new C9NO(AbstractC165607oQ.A0b(C29965E3g.A00(this, 15)), C61672qw.A00(C61682qx.A00(C61672qw.A00(C61692qy.A01(C61692qy.A01(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num, null, 2), num4, c2gd, 1), num3, "android.widget.Button", 0), C0RG.A0D, "close-button", 2), num4, 1.5f, 2), C0RG.A09, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190079)), num2, 0.0f, 1), c9yr, migColorScheme, strA0C, true);
        FbUserSession fbUserSession = this.A00;
        C29X c29xA0Q = AbstractC165647oU.A0Q(AbstractC165647oU.A0Q(null, num3, num, 100.0f, 0), num3, num2, 0.0f, 1);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        if (AbstractC26443Cda.A00(fbUserSession, c36341hbA0g, this.A01)) {
            String strA0C2 = AbstractC480329m.A01(c2h4A0V3).A0C(EnumC34121dP.A05.contentDescriptionResId);
            C94034ah c94034ahA05 = C94024ag.A05(c2h4A0V3.A00);
            MigColorScheme migColorScheme2 = this.A03;
            c94034ahA05.A2T(migColorScheme2);
            c94034ahA05.A25(C2GD.RELATIVE);
            c94034ahA05.A28("android.widget.Button");
            AbstractC22359AkK.A1P(migColorScheme2, c94034ahA05, 48.0f);
            AbstractC22353AkE.A1F(EnumC34131dQ.A2o, c45761zkA0K, c94034ahA05);
            c94034ahA05.A2L(strA0C2);
            c94034ahA05.A01.A09 = true;
            c94034ahA05.A27("options-button");
            c94034ahA05.A0Z(0.0f);
            c94034ahA05.A1s(AnonymousClass277.RIGHT, 8.0f);
            c94034ahA05.A2S(new DS7(11, c2h4A0V3, fbUserSession, this));
            c1gbA0P = c94034ahA05.A2N();
        } else {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        c2h4A0V3.A00(c1gbA0P);
        AnonymousClass271 anonymousClass271A0n = C2H5.A0n(c41681s62, c2h4A0V3, c29xA0Q, enumC49622Gn);
        C29X c29xA0M = AbstractC22361AkM.A0M(AbstractC165647oU.A0Q(null, num2, num4, 100.0f, 0), AbstractC165607oQ.A0q(num3, 1.0f, 1), num2, 0.0f, 1);
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c9no, c41681s62);
        c2h4A0O.A00(anonymousClass271A0n);
        return AbstractC22354AkF.A0b(C2H5.A0X(c41681s62, c2h4A0O, c29xA0M), c41681s6, c2h4A0V, c29xA0K);
    }
}
