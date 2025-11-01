package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bkg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24741Bkg extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public CJ5 A02;
    public MigColorScheme A03;
    public C0BU A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA05 = AbstractC165617oR.A05();
        Integer num = C0RG.A07;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA05);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA052 = C18O.A05(enumC45451zD);
        Integer num2 = C0RG.A06;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22361AkM.A0P(AbstractC165637oT.A0P(AbstractC22362AkN.A0M(C61682qx.A00(c29xA00, num2, zA1b ? 1 : 0, jA052), 56.0d, zA1b ? 1 : 0), C0RG.A00, zA1b ? 1 : 0), C22540AnK.A01(this, 11)), C0RG.A0Y, C22540AnK.A01(this, 12));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        c2ggA05.A2S(AbstractC165617oR.A0D(this.A01).A05(EnumC34131dQ.A5w, EnumC45771zl.SIZE_36));
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 3.0d, zA1b ? 1 : 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C23951BSo c23951BSo = (C23951BSo) this.A04.A01;
        String str = c23951BSo.A01;
        MigColorScheme migColorScheme = this.A03;
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0C;
        C29X c29xA0c = AbstractC22362AkN.A0c(null, enumC45451zD, num2, zA1b ? 1 : 0);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0c, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String str2 = c23951BSo.A02;
        AbstractC165627oS.A1I(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0J(AbstractC22362AkN.A0c(null, enumC45451zD, num2, zA1b ? 1 : 0), 2.0d, zA1b ? 1 : 0), null, enumC49722Gy, C29V.A0B, null, C29T.A04, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, c2h4A0V2, c2h4A0V, c29xA0O);
        if (this.A02 == CJ5.A02) {
            C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V3.A00(new C25096BqP(null, C22540AnK.A00(this, 13), null, EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V3, 2132030407), AbstractC480029j.A09(c2h4A0V3, str, 2132030406), true));
            c2h4A0V.A00(C2H5.A0e(c41681s62, c2h4A0V3, c29xA002));
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA0Y);
    }
}
