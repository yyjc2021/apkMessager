package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BpN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25032BpN extends C1H4 {
    public Drawable A00;
    public FbUserSession A01;
    public BS0 A02;
    public MigColorScheme A03;
    public Integer A04;
    public Integer A05;

    public static final C2IK A05(InterfaceC881248q interfaceC881248q, CharSequence charSequence, int i, int i2, int i3) {
        long jA0A = AbstractC165637oT.A0A(i2);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(null, C0RG.A04, 0, AbstractC480029j.A03(interfaceC881248q)), C0RG.A01, 1.0f, 1);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(interfaceC881248q.AgU(), charSequence, 0, i);
        AbstractC165627oS.A1M(c2imA0Y, interfaceC881248q.BAl(), 0, jA0A);
        AbstractC165647oU.A0s(typeface, c2imA0Y, interfaceC881248q, jA04);
        AbstractC165637oT.A1G(c2imA0Y, null, false);
        c2imA0Y.A2l(i3);
        c2imA0Y.A33(null);
        c2imA0Y.A32(null);
        AbstractC165647oU.A17(c2imA0Y, AbstractC22356AkH.A02(interfaceC881248q, jA04), true, false);
        return AbstractC165627oS.A0Z(c29xA00, c2imA0Y);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int color;
        C2GF c2gfA0E;
        int color2;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, AbstractC480029j.A00(c479229a)), zA1b ? 1 : 0, AbstractC480029j.A00(c479229a));
        Integer num = this.A05;
        C29X c29xA0P = AbstractC22361AkM.A0P(C61682qx.A00(c29xA0L, C0RG.A00, zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, num != null ? num.intValue() : C01882._name_removed__res_0x7f19002d)), new C22405Al5(this, 49));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        BS0 bs0 = this.A02;
        if (bs0.A05 != null) {
            color = this.A03.Ak6();
        } else {
            Number number = (Number) bs0.A01;
            color = number != null ? c41681s62.A0C.getColor(number.intValue()) : this.A03.B7S();
        }
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        Drawable drawable = this.A00;
        if (drawable == null) {
            Context context = c41681s62.A0C;
            Number number2 = (Number) bs0.A02;
            if (number2 != null) {
                drawable = context.getDrawable(number2.intValue());
                c2ggA05.A2T(drawable);
                c2ggA05.A2P(color);
                c2ggA05.A1K(C01882._name_removed__res_0x7f19005f);
                c2ggA05.A1A(C01882._name_removed__res_0x7f19005f);
                c2ggA05.A0M();
                c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
            } else {
                c2gfA0E = null;
            }
        } else {
            c2ggA05.A2T(drawable);
            c2ggA05.A2P(color);
            c2ggA05.A1K(C01882._name_removed__res_0x7f19005f);
            c2ggA05.A1A(C01882._name_removed__res_0x7f19005f);
            c2ggA05.A0M();
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
        }
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(c2gfA0E, c41681s62, c2h4A0V);
        C41681s6 c41681s63 = c2h4A0P.A00;
        BS0 bs02 = this.A02;
        if (bs02.A05 != null) {
            color2 = this.A03.Ak8();
        } else {
            Number number3 = (Number) bs02.A01;
            color2 = number3 != null ? c41681s63.A0C.getColor(number3.intValue()) : this.A03.B7S();
        }
        String text = bs02.A06;
        if (text == null) {
            Number number4 = (Number) bs02.A03;
            text = number4 != null ? AbstractC165607oQ.A09(c41681s63).getText(number4.intValue()) : "";
        }
        C24750yX.A0F(text);
        Integer num2 = this.A04;
        c2h4A0P.A00(A05(c2h4A0P, text, color2, 16, num2 != null ? num2.intValue() : 1));
        int iAk8 = this.A03.Ak8();
        String str = this.A02.A05;
        AbstractC165627oS.A1G(str == null ? null : A05(c2h4A0P, str, iAk8, 10, 3), c41681s62, c2h4A0P, c2h4A0V);
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA0P);
    }
}
