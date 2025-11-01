package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BhU */
/* loaded from: classes6.dex */
public final class C24543BhU extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public C5X A02;
    public EnumC25967CLn A03;
    public List A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C30389EKx c30389EKx = (C30389EKx) AbstractC22355AkG.A0q(c479229a, 82152);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC22355AkG.A0q(c479229a, 66204);
        C29X c29x = this.A01;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = c29x.A00(C61682qx.A00(null, C0RG.A0C, 0, AbstractC22357AkI.A0A()));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (EnumC25967CLn enumC25967CLn : this.A04) {
            boolean zA1W = C18O.A1W(enumC25967CLn, this.A03);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C24750yX.A0C(AbstractC165607oQ.A09(c41681s62));
            EnumC34131dQ enumC34131dQ = enumC25967CLn.icon;
            C24750yX.A0G(enumC34131dQ, 1);
            Drawable drawableA0A = C30389EKx.A00(c30389EKx).A0A(enumC34131dQ, zA1W ? -1 : 872415231);
            ShapeDrawable shapeDrawableA05 = zA1W ? AbstractC50172Iv.A05(49.0f, migColorScheme.BCk()) : null;
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
            c49312FhA05.A26(AbstractC165607oQ.A09(((AbstractC88894Cm) c49312FhA05).A01).getString(enumC25967CLn.tabTitle));
            c49312FhA05.A2S(drawableA0A);
            c49312FhA05.A0u(10.0f);
            c49312FhA05.A1Q(shapeDrawableA05);
            c49312FhA05.A0a(30.0f);
            c49312FhA05.A0q(100.0f / r4.size());
            AbstractC165617oR.A1L(c49312FhA05, new C22667ApT(20, c2h4A0V, this, enumC25967CLn));
            AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}
