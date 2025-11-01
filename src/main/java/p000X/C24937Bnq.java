package p000X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bnq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24937Bnq extends C1H4 {
    public FbUserSession A00;
    public BSk A01;
    public AbstractC27651CzM A02;
    public MigColorScheme A03;

    private final AnonymousClass271 A05(C41681s6 c41681s6, InterfaceC881248q interfaceC881248q, String str, String str2, String str3, boolean z) {
        C29Y c29y = C29X.A02;
        long jA0F = AbstractC165627oS.A0F();
        Integer num = C0RG.A07;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA0F);
        C29T c29t = C29T.A08;
        MigColorScheme migColorScheme = this.A03;
        C29V c29v = C29V.A09;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        C2H1 c2h1 = new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        C2H1 c2h12 = new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num, 0, jA0F), null, enumC49722Gy, c29v, null, C29T.A02, migColorScheme, null, str3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        BZW bzwA05 = C25427BwR.A05(c41681s6);
        bzwA05.A2R(z);
        bzwA05.A2M(true);
        bzwA05.A01.A02 = str2;
        bzwA05.A02.set(2);
        bzwA05.A2L("");
        bzwA05.A1B(0);
        bzwA05.A2P(migColorScheme);
        C25427BwR c25427BwRA2N = bzwA05.A2N();
        C24750yX.A0C(c25427BwRA2N);
        long jA06 = AbstractC165617oR.A06();
        Integer num2 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0P(AbstractC22362AkN.A0U(null, AbstractC165607oQ.A0s(num2, 0, jA06), 0, jA06), C0RG.A00, 0), num2, new C29700Dwt(this, str, z), 2);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0P = AbstractC22363AkO.A0P(AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, jA0B), 0, jA0B), C0RG.A01, 1.0f);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        c2h4A0V2.A00(C2H5.A0T(c41681s63, AbstractC22360AkL.A0O(c2h1, c41681s63)));
        AbstractC165627oS.A1I(C2H5.A0T(c41681s63, AbstractC22360AkL.A0O(c2h12, c41681s63)), c41681s62, c2h4A0V2, c2h4A0V, c29xA0P);
        return AbstractC165607oQ.A0c(c25427BwRA2N, c41681s6AgU, c2h4A0V, c29xA01);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), num, 100.0f, zA1b ? 1 : 0);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, num, C29967E3i.A00(this, 13));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, zA1b);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V, 2132018252);
        c93934aXA0f.A2Z(zA1b);
        C28261DSh.A01(c2h4A0V, c93934aXA0f, this, 7);
        long jA0B = AbstractC165627oS.A0B();
        long jA06 = AbstractC165617oR.A06();
        Integer num2 = C0RG.A06;
        C29X c29xA00 = C61682qx.A00(null, num2, zA1b ? 1 : 0, jA06);
        Integer num3 = C0RG.A07;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, zA1b ? 1 : 0, jA0B);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132018245);
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA002, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num2, zA1b ? 1 : 0, jA06), num3, zA1b ? 1 : 0, jA0B);
        EFW efwA0p = AbstractC165627oS.A0p();
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132018251);
        AbstractC30254EFd abstractC30254EFdA01 = efwA0p.A01(AbstractC480329m.A00(c2h4A0V), DFJ.A01(AbstractC22354AkF.A0T(), c2h4A0V, this, 10), migColorScheme, num);
        C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c2h4A0V));
        c0dkA0H.A03(AbstractC480029j.A09(c2h4A0V, strA082, 2132018250));
        SpannableString spannableStringA09 = AbstractC22364AkP.A09(c0dkA0H, abstractC30254EFdA01, strA082);
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA003, null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, spannableStringA09, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132018244);
        String strA084 = AbstractC480029j.A08(c2h4A0V, 2132018243);
        BSk bSk = this.A01;
        c2h4A0V.A00(A05(c41681s62, c2h4A0V, "FIRST_COMMENTS_ON_SELF_OWNED_POSTS", strA083, strA084, bSk.A00));
        c2h4A0V.A00(A05(c41681s62, c2h4A0V, "REPLIED_COMMENTS_ON_SELF_OWNED_POSTS", AbstractC480029j.A08(c2h4A0V, 2132018249), AbstractC480029j.A08(c2h4A0V, 2132018248), bSk.A02));
        return new C22828AsM(AbstractC165607oQ.A0Y(A05(c41681s62, c2h4A0V, "REPLIED_COMMENTS_ON_OTHER_AI_POSTS", AbstractC480029j.A08(c2h4A0V, 2132018247), AbstractC480029j.A08(c2h4A0V, 2132018246), bSk.A01), c41681s6, c2h4A0V, c29xA0Y), c29xA0Q, null, null, null, null, jA04, jA04, zA1b, zA1b, zA1b, zA1b, true, true);
    }
}
