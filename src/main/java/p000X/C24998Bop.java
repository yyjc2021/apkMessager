package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardUserInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bop, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24998Bop extends C1H4 {
    public FbUserSession A00;
    public CJ4 A01;
    public ProfileCardUserInfo A02;
    public MigColorScheme A03;
    public Function1 A04;

    private final C22766ArI A05(C479229a c479229a, CJX cjx) {
        C22765ArH c22765ArHA05 = C22766ArI.A05(c479229a.A06);
        c22765ArHA05.A0K();
        c22765ArHA05.A2L("");
        c22765ArHA05.A0u(4.0f);
        c22765ArHA05.A2P(cjx.ordinal() != 0 ? 2132032256 : 2132032257);
        c22765ArHA05.A2R(this.A03);
        return C22765ArH.A06(DFI.A01(cjx, this, 58), c22765ArHA05);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA0r;
        int i;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0u, 0, Double.doubleToRawLongBits(482.0d));
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A08, 0, jA06);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        FbUserSession fbUserSession = this.A00;
        User user = this.A02.A02;
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(C18N.A0a(user.A17));
        MigColorScheme migColorScheme = this.A03;
        C53292Zf c53292Zf = AbstractC53282Ze.A00;
        C24750yX.A0D(c53292Zf);
        long jA0B = AbstractC165627oS.A0B();
        Integer num = C0RG.A0A;
        C29X c29xA003 = C61682qx.A00(null, num, 0, jA06);
        Integer num2 = C0RG.A0D;
        C29X c29xA004 = C61682qx.A00(c29xA003, num2, 0, jA0B);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        c2h4A0V.A00(new C33Q(fbUserSession, null, c29xA004, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableListA0y, immutableListM410of, 0, false, false));
        String strA0y = AbstractC22358AkJ.A0y(user);
        C29T c29t = C29T.A06;
        C29V c29v = C29V.A09;
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6A0N, strA0y, 0);
        c2heA0f.A2o(c29t);
        c2heA0f.A2n(c29v);
        c2heA0f.A2Q();
        c2heA0f.A0s(4.0f);
        c2h4A0V.A00(AbstractC22353AkE.A0g(this.A03, c2heA0f));
        ProfileCardUserInfo profileCardUserInfo = this.A02;
        int i2 = profileCardUserInfo.A00;
        String strA0u = "";
        if (i2 != 0) {
            if (i2 != 1) {
                i = (i2 == 2 || i2 == 3) ? 2132032258 : 2132032259;
            }
            strA0u = AbstractC165617oR.A0u(c41681s6A0N, AbstractC22353AkE.A0z(profileCardUserInfo.A02), i);
        }
        C29T c29t2 = C29T.A02;
        C2HE c2heA0f2 = AbstractC22353AkE.A0f(c41681s6A0N, strA0u, 0);
        c2heA0f2.A2o(c29t2);
        c2heA0f2.A2n(c29v);
        c2heA0f2.A2Q();
        c2heA0f2.A0s(4.0f);
        c2h4A0V.A00(AbstractC22353AkE.A0g(this.A03, c2heA0f2));
        ProfileCardUserInfo profileCardUserInfo2 = this.A02;
        if (profileCardUserInfo2.A00 == 0) {
            strA0r = "";
        } else {
            strA0r = AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s6A0N), profileCardUserInfo2.A01, R.plurals._name_removed__res_0x7f1200fa);
            C24750yX.A0C(strA0r);
        }
        C29V c29v2 = C29V.A0B;
        C2HE c2heA0f3 = AbstractC22353AkE.A0f(c41681s6A0N, strA0r, 0);
        c2heA0f3.A2o(c29t2);
        c2heA0f3.A2n(c29v2);
        c2heA0f3.A2Q();
        c2heA0f3.A0s(4.0f);
        c2h4A0V.A00(AbstractC22353AkE.A0g(this.A03, c2heA0f3));
        CJX cjx = CJX.A04;
        C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6A0N);
        c114035WoA06.A2Q(this.A00);
        c114035WoA06.A2P(2132032260);
        c114035WoA06.A2L("");
        c114035WoA06.A2R(this.A03);
        c114035WoA06.A01.A01 = DFI.A01(cjx, this, 59);
        c114035WoA06.A0s(12.0f);
        c2h4A0V.A00(c114035WoA06.A2N());
        AbstractC22355AkG.A1K(c2h4A0V.A00, c2h4A0V, AbstractC22362AkN.A0F(null));
        if (this.A01 == CJ4.A03) {
            C29X c29xA005 = C61682qx.A00(C61682qx.A00(AbstractC22362AkN.A0Q(AbstractC165637oT.A0P(null, C0RG.A00, 0), 4.0d, 0), num, 0, AbstractC22358AkJ.A08()), num2, 0, jA0B);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0N);
            c2h4A0V2.A00(A05(c479229a, CJX.A03));
            AbstractC165627oS.A1H(A05(c479229a, CJX.A02), c41681s6A0N, c2h4A0V2, c2h4A0V, c29xA005);
        }
        return C2H5.A0E(c41681s6A0N, c2h4A0V, c29xA002);
    }
}
