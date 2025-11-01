package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9NL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NL extends C1H4 {
    public static final long A05 = AbstractC165627oS.A0D();
    public static final long A06 = AbstractC165617oR.A05();
    public FbUserSession A00;
    public EnumC34131dQ A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, zA1b ? 1 : 0));
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA00 = C61682qx.A00(c29xA0d, C0RG.A06, zA1b ? 1 : 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(C61672qw.A00(null, num, 0.0f, 1), C0RG.A0C, 0.0f, 1);
        long j = A06;
        Integer num2 = C0RG.A07;
        C29X c29xA003 = C61682qx.A00(c29xA002, num2, zA1b ? 1 : 0, j);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2GG c2ggA05 = C2GF.A05(c2h4A0V2.A00);
        AbstractC165617oR.A16(c2ggA05, this.A01, c45761zkA0O);
        c2ggA05.A2P(this.A02.BCP());
        long j2 = A05;
        c2ggA05.A1J(AbstractC165617oR.A02(c2h4A0V2, j2));
        c2ggA05.A19(AbstractC165617oR.A02(c2h4A0V2, j2));
        c2ggA05.A0D();
        AbstractC165627oS.A1I(c2ggA05.A00, c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        C29X c29xA004 = C61672qw.A00(null, num, 1.0f, 1);
        C29X c29xA005 = C61682qx.A00(C61682qx.A00(c29xA004, num2, zA1b ? 1 : 0, j), C0RG.A1G, zA1b ? 1 : 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A04;
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        C29X c29xA006 = C61682qx.A00(null, C0RG.A1O, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A07));
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        String str2 = this.A03;
        AbstractC165627oS.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s63, c2h4A0V4, c2h4A0V3, c29xA006);
        return AbstractC165607oQ.A0c(C2H5.A0F(c41681s62, c2h4A0V3, c29xA005), c41681s6, c2h4A0V, c29xA00);
    }
}
