package p000X;

import android.os.Handler;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BpX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25042BpX extends C1H4 {
    public Handler A00;
    public FbUserSession A01;
    public C82503sC A02;
    public MigColorScheme A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;

    public static final String A05(C25042BpX c25042BpX) {
        C82503sC c82503sC = c25042BpX.A02;
        C54003QlR c54003QlRA01 = c82503sC.A01();
        int iA03 = c54003QlRA01 != null ? c54003QlRA01.A03() : 1;
        int iRound = Math.round((iA03 - (c82503sC.A01() != null ? r0.A04() : 0)) / 1000.0f);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d:%02d", Integer.valueOf(iRound / 60), Integer.valueOf(iRound % 60));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C6BT c6bt;
        C5W0 c5w0;
        C24750yX.A0G(c479229a, 0);
        C54003QlR c54003QlRA01 = this.A02.A01();
        if (c54003QlRA01 == null || (c6bt = c54003QlRA01.A04) == null || (c5w0 = c6bt.A05) == null || (str = c5w0.A07) == null) {
            str = "";
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22396Akw(this, 5));
        Boolean bool = (Boolean) c2jgA00.A00();
        EnumC34141dR enumC34141dR = (EnumC34141dR) C2J4.A00(c479229a, new C22430AlU(10, this, bool.booleanValue()), new Object[]{bool});
        C2JG c2jgA002 = C2JB.A00(c479229a, new C22396Akw(this, 7));
        C2JG c2jgA003 = C2JB.A00(c479229a, new C22396Akw(this, 6));
        C2JI.A00(c479229a, C22408Al8.A08(new RunnableC28846Dhj(c2jgA00, c2jgA002, c2jgA003, this), this, 11), new Object[]{this.A00});
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, AbstractC165607oQ.A0f(iBHB), 2);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA01, num2, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, num2, 1.0f, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0K(AbstractC22363AkO.A0J(c29xA002, EnumC45451zD.A03, 0), AbstractC22353AkE.A0l(0, C18O.A05(enumC45451zD)), 0, C18O.A05(EnumC45451zD.A04)), C29960E3b.A00(this, 38), 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2JK c2jk = C2JK.SIZE_32;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29960E3b.A00(this, 39));
        EnumC79033lr enumC79033lr = EnumC79033lr.A02;
        EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C79043ls(enumC34141dR, c2jk, c49332FjA0b, null, null, null, null, enumC45781zm, enumC79033lr, null, migColorScheme, "", true), c2h4A0V2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6A0M);
        C41681s6 c41681s6A0M2 = AbstractC22352AkD.A0M(new C4A4(ImageView.ScaleType.CENTER_INSIDE, EnumC34131dQ.A55, EnumC45771zl.SIZE_32, AbstractC165647oU.A0P(C61682qx.A00(null, C0RG.A0B, 0, C18O.A05(enumC45451zD)), num, 0, AbstractC22358AkJ.A08()), C39L.A08, migColorScheme, num2), c2h4A0V3);
        C2HE c2heA05 = C2H9.A05(c41681s6A0M2, 0);
        AbstractC22364AkP.A17(this.A03, c2heA05, str);
        AbstractC93744aC.A1H(c2h4A0V3, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6A0M2, 0);
        AbstractC22364AkP.A17(this.A03, c2heA052, " \u2e31 ");
        AbstractC93744aC.A1H(c2h4A0V3, c2heA052);
        String str2 = (String) c2jgA002.A00();
        C2HE c2heA053 = C2H9.A05(c41681s6A0M2, 0);
        AbstractC22364AkP.A17(this.A03, c2heA053, str2);
        AbstractC93744aC.A1H(c2h4A0V3, c2heA053);
        c2h4A0V2.A00(C2H5.A0V(c41681s6A0M, c2h4A0V3));
        c2h4A0V2.A00(new C79043ls(EnumC34141dR.A16, c2jk, AbstractC165607oQ.A0b(C29960E3b.A00(this, 40)), null, null, null, null, enumC45781zm, enumC79033lr, null, migColorScheme, "", true));
        c2h4A0V.A00(C2H5.A0b(c41681s62, c2h4A0V2, c29xA0W));
        float fA02 = AbstractC22358AkJ.A02(c2jgA003);
        BZ8 bz8A05 = C25471Bx9.A05(c41681s62);
        MigColorScheme migColorScheme2 = this.A03;
        bz8A05.A00.A06 = new int[]{migColorScheme2.AWr()};
        bz8A05.A00.A02 = migColorScheme2.Aw9();
        bz8A05.A2P(1.0f);
        bz8A05.A2Q(fA02);
        bz8A05.A0T();
        C25471Bx9 c25471Bx9 = bz8A05.A00;
        c25471Bx9.A05 = true;
        c25471Bx9.A04 = "";
        C25471Bx9 c25471Bx9A2N = bz8A05.A2N();
        C24750yX.A0C(c25471Bx9A2N);
        return AbstractC165607oQ.A0Y(c25471Bx9A2N, c41681s6, c2h4A0V, c29xA00);
    }
}
