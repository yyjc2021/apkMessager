package p000X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9Le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195839Le extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public U9Q A02;
    public MigColorScheme A03;
    public CharSequence A04;
    public Function0 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iA00 = C0CS.A00(AbstractC480329m.A00(c479229a), C5CC.A00(C0RG.A0C));
        float f = iA00 / 2.0f;
        Drawable drawable = AbstractC480329m.A00(c479229a).getDrawable(this.A00);
        if (drawable == null) {
            drawable = null;
        } else if (AbstractC204249mj.A00(AbstractC480329m.A00(c479229a))) {
            drawable = HV4.A00(drawable);
            C24750yX.A0F(drawable);
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61682qx.A00(C61672qw.A00(null, num, 1.0f, 1), C0RG.A00, 1, 9221401712017801216L);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2GG c2ggA05 = C2GF.A05(c2h4A0V.A00);
        c2ggA05.A19(iA00);
        c2ggA05.A1J(iA00);
        c2ggA05.A2O();
        c2ggA05.A2T(drawable);
        MigColorScheme migColorScheme = this.A03;
        c2ggA05.A2P(migColorScheme.CsG(this.A02));
        c2ggA05.A1Q(AbstractC50172Iv.A03(f, migColorScheme.CsG(EnumC84673wg.A0B), migColorScheme.CsG(EnumC50162Iu.A04)));
        CharSequence charSequence = this.A04;
        c2ggA05.A2L(charSequence);
        c2ggA05.A28("android.widget.ImageView");
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        c2ggA05.A1x(anonymousClass277, AbstractC165607oQ.A02(enumC45451zD));
        c2ggA05.A1x(AnonymousClass277.HORIZONTAL, AbstractC165607oQ.A02(enumC45451zD));
        c2ggA05.A1x(AnonymousClass277.BOTTOM, 30.0f);
        AbstractC165617oR.A1L(c2ggA05, new C22690Apq(this, 32));
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        C29T c29t = C29T.A04;
        return AbstractC165607oQ.A0Z(new C2H1(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61672qw.A00(C61682qx.A00(null, C0RG.A0A, 0, C18O.A05(EnumC45451zD.A07)), num, 1.0f, 1), null, EnumC49722Gy.A04, C29V.A09, null, c29t, migColorScheme, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false), c41681s6, c2h4A0V, c29xA00);
    }
}
