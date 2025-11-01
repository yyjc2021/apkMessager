package p000X;

import android.graphics.Typeface;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TypefaceSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.math.BigDecimal;

/* renamed from: X.BpT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25038BpT extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public C45761zk A02;
    public BOZ A03;
    public C194679Gh A04;
    public MigColorScheme A05;
    public static final long A09 = AbstractC22357AkI.A07();
    public static final Typeface A08 = AbstractC22364AkP.A06();
    public static final long A06 = AbstractC165627oS.A0H();
    public static final long A07 = AbstractC165627oS.A0D();

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53312Zh c53312Zh;
        String strA0l;
        HT4 ht4A0N;
        HT4 ht4A0N2;
        HT4 ht4;
        String strA0n;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, zA1b ? 1 : 0, AbstractC22359AkK.A07());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long j = A09;
        Integer num = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(null, num, zA1b ? 1 : 0, j);
        Integer num2 = C0RG.A0C;
        C29X c29xA0R = AbstractC165637oT.A0R(C61672qw.A00(c29xA002, num2, 0.0f, 1), num2, 2, zA1b);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A01;
        C194679Gh c194679Gh = this.A04;
        if (c194679Gh == null || (ht4A0N2 = AbstractC22360AkL.A0N(c194679Gh, C23681BHq.class, -1422944994, 1802858781)) == null || (ht4 = (HT4) ht4A0N2.A0P(C23680BHp.class, 355269926)) == null || (strA0n = ht4.A0n()) == null) {
            c53312Zh = null;
        } else {
            C36571hz c36571hzA0W = AbstractC22356AkH.A0W(fbUserSession);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0n);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            C51332Ox c51332OxA0E = c36571hzA0W.A0E(uriA04, EnumC51172Oe.A0T);
            C53292Zf c53292Zf = AbstractC26692Ci0.A01;
            MigColorScheme migColorScheme = this.A05;
            EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
            c53312Zh = new C53312Zh(fbUserSession, null, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, c51332OxA0E, null, null, null);
        }
        AbstractC22359AkK.A1K(c53312Zh, c41681s62, c2h4A0V2, c2h4A0V, c29xA0R);
        AbstractC22353AkE.A1K(c41681s62, c2h4A0V, C61672qw.A00(AbstractC22362AkN.A0c(null, EnumC45451zD.A04, num, zA1b ? 1 : 0), num2, 0.0f, 1));
        Integer num3 = C0RG.A01;
        C29X c29xA003 = C61682qx.A00(C61672qw.A00(null, num3, 1.0f, 1), C0RG.A05, zA1b ? 1 : 0, A07);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C194679Gh c194679Gh2 = this.A04;
        if (c194679Gh2 == null || (ht4A0N = AbstractC22360AkL.A0N(c194679Gh2, C23681BHq.class, -1422944994, 1802858781)) == null || (strA0l = ht4A0N.A0l()) == null) {
            strA0l = "";
        }
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0l);
        AbstractC165607oQ.A1H(spannableStringBuilderA0A, new TypefaceSpan(A08), zA1b ? 1 : 0, 33);
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA004 = C61672qw.A00(null, num3, 1.0f, 1);
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        C29T c29t = C29T.A02;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme2 = this.A05;
        C29W c29w = C29W.A08;
        Integer num4 = C0RG.A08;
        C29X c29xA01 = C61692qy.A01(null, num4, true, zA1b ? 1 : 0);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        AbstractC22359AkK.A1J(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA01, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, spannableStringBuilderA0A, null, spannableStringBuilderA0A, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s64, c2h4A0V5, c2h4A0V4, c29xA004);
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num3, 1.0f, 1), num2, 0.0f, 1);
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V6, zA1b ? 1 : 0);
        AbstractC22353AkE.A1D(EnumC34131dQ.A2l, this.A02, c49312FhA0V, migColorScheme2.BCP());
        c49312FhA0V.A0p(20.0f);
        c49312FhA0V.A0a(20.0f);
        c49312FhA0V.A0Y(0.0f);
        c49312FhA0V.A0Z(0.0f);
        AbstractC22353AkE.A1H(c49312FhA0V, c2h4A0V6, 2132017712);
        AbstractC165617oR.A1L(c49312FhA0V, new C187458rp(this, 42));
        AbstractC165607oQ.A1Q(c2h4A0V6, c49312FhA0V);
        c2h4A0V3.A00(AbstractC22354AkF.A0c(C2H5.A0e(c41681s64, c2h4A0V6, c29xA0M), c41681s63, c2h4A0V4, null, c28u));
        C29X c29xA005 = C61682qx.A00(null, C0RG.A0A, zA1b ? 1 : 0, A06);
        C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA006 = C61672qw.A00(null, num3, 0.0f, 1);
        C41681s6 c41681s65 = c2h4A0V7.A00;
        C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s65);
        C194679Gh c194679Gh3 = this.A04;
        C1GB c2h1 = null;
        if (c194679Gh3 != null) {
            String strA03 = ((C2VJ) AbstractC22356AkH.A0m(c2h4A0V8.A00, 68519)).A03(new BigDecimal(c194679Gh3.getTimeValue(1932333101)).multiply(new BigDecimal(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)).longValue());
            MigColorScheme migColorScheme3 = this.A05;
            C29T c29t2 = C29T.A04;
            C29V c29v2 = C29V.A0B;
            C24750yX.A0D(interfaceC90634Ku);
            c2h1 = new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC165637oT.A0U(C61692qy.A01(AbstractC165647oU.A0Q(null, num3, num2, 0.0f, 1), num4, true, zA1b ? 1 : 0), strA03, zA1b ? 1 : 0), c29w, enumC49722Gy, c29v2, null, c29t2, migColorScheme3, null, strA03, null, null, 1.0f, 16.0f, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b);
        }
        c2h4A0V8.A00(c2h1);
        MigColorScheme migColorScheme4 = this.A05;
        C29T c29t3 = C29T.A04;
        C29V c29v3 = C29V.A0B;
        C24750yX.A0D(interfaceC90634Ku);
        c2h4A0V8.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC165637oT.A0U(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num2, 0.0f, 1), num4, true, zA1b ? 1 : 0), "", zA1b ? 1 : 0), c29w, enumC49722Gy, c29v3, null, c29t3, migColorScheme4, null, " \u00b7 ", null, null, 1.0f, 16.0f, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        AbstractC165627oS.A1H(AbstractC165607oQ.A0c(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v3, null, c29t3, this.A05, null, c2h4A0V8.A00.A0K(2132019212), null, null, 1.0f, 16.0f, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s65, c2h4A0V8, c29xA006), c41681s63, c2h4A0V7, c2h4A0V3, c29xA005);
        return AbstractC165617oR.A0J(C2H5.A0C(c41681s62, c2h4A0V3, c29xA003), c41681s6, c2h4A0V, c29xA00);
    }
}
