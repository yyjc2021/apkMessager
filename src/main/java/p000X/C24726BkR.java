package p000X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BkR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24726BkR extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public BTL A02;
    public MigColorScheme A03;
    public String A04;
    public Function0 A05;
    public Function1 A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:35:0x01a4  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Cs8 cs8;
        BRX brx;
        boolean z;
        Number number;
        Number number2;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29289DqE.A00);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, AbstractC22359AkK.A07());
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C57162hE c57162hE = (C57162hE) c2jgA0T.A00();
        C29X c29xA003 = C61672qw.A00(null, num, 1.0f, 1);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, AbstractC93754aD.A1Y(this.A01) ? 2132034074 : 2132034073);
        String str = AbstractC93754aD.A1Y(this.A01) ? "https://www.messenger.com/help/234686873022341" : "https://www.messenger.com/help/162586890471598";
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132034044);
        MigColorScheme migColorScheme = this.A03;
        SpannableString spannableStringA00 = D0I.A00(C18N.A0F(AbstractC480329m.A00(c2h4A0V2)), fbUserSession, migColorScheme, strA08, str, "[[Learn more]]", strA082);
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0B;
        C29W c29w = C29W.A05;
        C29X c29xA0g = AbstractC22362AkN.A0g(null, C0RG.A0u, true);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22363AkO.A0M(c29xA0g, enumC45451zD, 0), c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, spannableStringA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, true, true, false, false, false, true));
        EnumC25925CJx enumC25925CJx = EnumC25925CJx.A04;
        String str2 = this.A04;
        if (str2 == null || str2.length() == 0) {
            cs8 = null;
        } else {
            enumC25925CJx = EnumC25925CJx.A03;
            cs8 = new Cs8(EnumC34131dQ.A2K, EnumC45781zm.A0K, AbstractC480029j.A08(c2h4A0V2, 2132034068), true);
        }
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c2h4A0V2.A00);
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0I = enumC25925CJx;
        c25503Bxf.A0H = cs8;
        c24072BZtA05.A01.A06 = AbstractC165607oQ.A0b(new C29706Dwz(28, c57162hE, c2h4A0V2));
        c24072BZtA05.A2S(this.A03);
        AbstractC165617oR.A1C(c24072BZtA05, EnumC45451zD.A07);
        BTL btl = this.A02;
        c24072BZtA05.A01.A0L = (btl.A01 || ((number2 = (Number) btl.A02) != null && number2.intValue() == 4364005)) ? AbstractC480029j.A08(c2h4A0V2, 2132034076) : null;
        BTL btl2 = this.A02;
        if (btl2.A01 || ((number = (Number) btl2.A02) != null && number.intValue() == 4364005)) {
            brx = null;
        } else {
            String str3 = btl2.A00;
            brx = (str3 == null || str3.length() == 0) ? new BRX(AbstractC480029j.A08(c2h4A0V2, 2132034077), true) : new BRX(str3, true);
        }
        c24072BZtA05.A01.A0J = brx;
        c24072BZtA05.A2P(2132034069);
        C24072BZt.A08(c24072BZtA05, C29963E3e.A00(this, 31));
        c24072BZtA05.A1c(AbstractC165607oQ.A0b(new C22732Aqe(37, c2h4A0V2, this, c57162hE)));
        c24072BZtA05.A1m(c57162hE);
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(new C22828AsM(AbstractC165617oR.A0H(C24072BZt.A06(c24072BZtA05), c41681s62, c2h4A0V2), c29xA003, null, null, null, null, jA04, jA04, false, false, false, false, true, true), c41681s62, c2h4A0V);
        MigColorScheme migColorScheme2 = this.A03;
        String strA083 = AbstractC480029j.A08(c2h4A0P, 2132034034);
        if (this.A02.A01) {
            z = this.A07 ? false : true;
        }
        AbstractC165627oS.A1G(new C25080Bq9(AbstractC165607oQ.A0b(C29963E3e.A00(this, 30)), AbstractC22363AkO.A0I(null, enumC45451zD, 0), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme2, strA083, null, z), c41681s62, c2h4A0P, c2h4A0V);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA002);
    }
}
