package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Atx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22925Atx extends C1H4 {
    public final int A00;
    public final MigColorScheme A01;
    public final boolean A02;
    public final int A03;
    public final int A04;
    public final View.OnClickListener A05;
    public final FbUserSession A06;
    public final EnumC94054aj A07;
    public final C2IH A08;
    public final CharSequence A09;
    public final CharSequence A0A;

    public C22925Atx(View.OnClickListener onClickListener, FbUserSession fbUserSession, EnumC94054aj enumC94054aj, MigColorScheme migColorScheme, C2IH c2ih, CharSequence charSequence, CharSequence charSequence2, int i, int i2, int i3, boolean z) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A06 = fbUserSession;
        this.A01 = migColorScheme;
        this.A0A = charSequence;
        this.A09 = charSequence2;
        this.A08 = c2ih;
        this.A00 = i;
        this.A03 = i2;
        this.A04 = i3;
        this.A07 = enumC94054aj;
        this.A02 = z;
        this.A05 = onClickListener;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A02;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean z2 = false;
        MigColorScheme migColorScheme = this.A01;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C22532AnB(19, c479229a, this), new Object[]{boolValueOf, migColorScheme});
        int iAwF = z ? migColorScheme.AwF() : migColorScheme.Ak8();
        C94074al c94074alA05 = C94064ak.A05(c479229a.A06);
        c94074alA05.A2Y(this.A06);
        CharSequence charSequence = this.A09;
        if (charSequence == null || charSequence.length() == 0) {
            charSequence = this.A0A;
        }
        c94074alA05.A2L(charSequence);
        int iA05 = AbstractC165637oT.A05(c479229a, this.A00);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = iA05;
        c94074alA05.A2V(this.A03);
        c94074alA05.A2S(this.A04);
        c94074alA05.A2b(this.A0A);
        c94074alA05.A2Z(this.A08);
        c94074alA05.A2a(AbstractC49822Hj.A04(C29T.A03));
        c94074alA05.A2d(false);
        if (z && this.A07 != EnumC94054aj.A03) {
            z2 = true;
        }
        c94074alA05.A2M(z2);
        c94064ak.A0H = this.A07;
        c94064ak.A0E = this.A05;
        c94074alA05.A2X(drawable);
        c94074alA05.A2Q();
        c94064ak.A07 = migColorScheme.BCP();
        c94074alA05.A2W(iAwF);
        return c94074alA05.A2N();
    }
}
