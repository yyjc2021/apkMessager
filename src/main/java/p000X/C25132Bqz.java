package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.Bqz */
/* loaded from: classes6.dex */
public final class C25132Bqz extends C1H4 {
    public static final float A0D = AbstractC22353AkE.A01() * 2.0f;
    public static final float A0E = AbstractC22353AkE.A02() * 2.0f;
    public int A00;
    public int A01;
    public Drawable A02;
    public View.OnClickListener A03;
    public View.OnClickListener A04;
    public View.OnClickListener A05;
    public View.OnClickListener A06;
    public FbUserSession A07;
    public C29X A08;
    public MigColorScheme A09;
    public CharSequence A0A;
    public String A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        int i;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A09;
        C29X c29xA00 = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(migColorScheme)).A00(this.A08);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Drawable drawable = this.A02;
        String str = this.A0B;
        CharSequence charSequence = this.A0A;
        C41681s6 c41681s62 = c2h4A0V.A00;
        boolean z = AbstractC165607oQ.A09(c41681s62).getBoolean(R.bool._name_removed__res_0x7f050002);
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (z) {
            C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V2, zA1b ? 1 : 0);
            c49312FhA0V.A2Q();
            c49312FhA0V.A0a(170.0f);
            c49312FhA0V.A0s(52.0f);
            c49312FhA0V.A2S(drawable);
            AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA0V);
        }
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s63, zA1b);
        c2heA0o.A2p(migColorScheme);
        AbstractC22356AkH.A1P(c2heA0o, str);
        c2heA0o.A2D(true);
        c2heA0o.A2U();
        c2heA0o.A0s(A0D);
        float f = A0E;
        c2heA0o.A0u(f);
        c2heA0o.A2Q();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s63, c2h4A0V2, c2heA0o, zA1b ? 1 : 0);
        c2heA0e.A2v(zA1b);
        c2heA0e.A2p(migColorScheme);
        AbstractC22358AkJ.A1R(c2heA0e, charSequence);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC93744aC.A1E(c2heA0e, enumC45451zD);
        c2heA0e.A0u(f);
        c2heA0e.A2Q();
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0e);
        C26T c26tA01 = C2H5.A01(c41681s62, c2h4A0V2);
        EnumC49622Gn enumC49622Gn = z ? EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER;
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c2h4A0V3.A00);
        c22826AsKA05.A1o(c28u);
        C22826AsK.A07(c26tA01, c2h4A0V3, c22826AsKA05);
        c2h4A0V.A00(C2H5.A0M(c41681s62, c2h4A0V3, c29xA0I, enumC49622Gn));
        int i2 = this.A00;
        int i3 = this.A01;
        boolean z2 = this.A0C;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        C29X c29xA0U = AbstractC22360AkL.A0U(AbstractC22363AkO.A0J(null, enumC45451zD2, zA1b ? 1 : 0), C0RG.A0C, 1);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s64);
        if (z2) {
            c22824AsIA05.A2R(migColorScheme);
            c22824AsIA05.A2Q(2132029437);
            AbstractC93744aC.A1E(c22824AsIA05, enumC45451zD2);
            i = 18;
        } else {
            c22824AsIA05.A2R(migColorScheme);
            c22824AsIA05.A2Q(i2);
            AbstractC93744aC.A1E(c22824AsIA05, enumC45451zD2);
            i = 16;
        }
        AbstractC165617oR.A1L(c22824AsIA05, C29974E3p.A00(this, c2h4A0V4, i));
        c2h4A0V4.A00(c22824AsIA05.A2N());
        C22978Aup c22978AupA05 = C22977Auo.A05(c41681s64);
        c22978AupA05.A2P(i3);
        AbstractC22362AkN.A1N(c22978AupA05, enumC45451zD, enumC45451zD2);
        AbstractC165617oR.A1L(c22978AupA05, C29974E3p.A00(this, c2h4A0V4, 17));
        c22978AupA05.A2Q(migColorScheme);
        AbstractC165627oS.A1I(c22978AupA05.A2N(), c41681s62, c2h4A0V4, c2h4A0V, c29xA0U);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
