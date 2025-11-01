package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EvO */
/* loaded from: classes7.dex */
public final class C31897EvO extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public MigColorScheme A02;
    public CharSequence A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02));
        long jA07 = AbstractC22359AkK.A07();
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA0d, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, jA07), zA1b ? 1 : 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        CharSequence charSequence = this.A03;
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A02;
        c2h4A00.A00(new C2H1(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61672qw.A00(C61682qx.A00(null, C0RG.A03, zA1b ? 1 : 0, C18O.A05(enumC45451zD)), C0RG.A01, 1.0f, 1), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        C2H4 c2h4A002 = C1GB.A00(c41681s6);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s62);
        c22824AsIA05.A2R(this.A02);
        c22824AsIA05.A2Q(2132032741);
        c22824AsIA05.A1a(this.A01);
        c2h4A002.A00(c22824AsIA05.A2N());
        return AbstractC165607oQ.A0Z(C2H5.A01(c41681s6, c2h4A002), c41681s6, c2h4A00, c29xA0L);
    }
}
