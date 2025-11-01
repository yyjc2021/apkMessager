package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.86M */
/* loaded from: classes5.dex */
public final class C86M extends C1H4 {
    public final int A00;
    public final Integer A01;
    public final Function0 A02;
    public final FbUserSession A03;
    public final C1GB A04;
    public final C1GB A05;
    public final EnumC78663l7 A06;
    public final C28u A07;
    public final CharSequence A08;

    public C86M(FbUserSession fbUserSession, C1GB c1gb, C1GB c1gb2, EnumC78663l7 enumC78663l7, C28u c28u, CharSequence charSequence, Integer num, Function0 function0, int i) {
        C24750yX.A0G(charSequence, 2);
        C24750yX.A0G(fbUserSession, 10);
        this.A07 = c28u;
        this.A08 = charSequence;
        this.A06 = enumC78663l7;
        this.A01 = num;
        this.A05 = c1gb;
        this.A04 = c1gb2;
        this.A00 = i;
        this.A02 = function0;
        this.A03 = fbUserSession;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2GF c2gf;
        C2IK c2ikA0i;
        C24750yX.A0G(c479229a, 0);
        C28u c28u = this.A07;
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C50192Ix(C0RG.A0Y, new C186558qE(this, 6)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        Integer num = C0RG.A00;
        C29X c29x2 = new C29X(new C29X(new C29X(null, new C61692qy(num, c28u, 1)), new C61682qx(C0RG.A06, 0, AbstractC480029j.A05(c2h4, C01882._name_removed__res_0x7f19001b))), new C61682qx(C0RG.A03, 0, AbstractC480029j.A05(c2h4, 2132344832)));
        C41681s6 c41681s62 = c2h4.A00;
        C2H4 c2h42 = new C2H4(c41681s62, new ArrayList());
        EnumC78663l7 enumC78663l7 = this.A06;
        if (enumC78663l7 != null) {
            C41681s6 c41681s63 = c2h42.A00;
            AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
            C24750yX.A0C(c41681s63.A0C);
            Drawable drawableA00 = C86N.A00(enumC78663l7, C0RG.A0C, num);
            C2GG c2ggA05 = C2GF.A05(c41681s63);
            Integer num2 = this.A01;
            c2ggA05.A2P(num2 != null ? num2.intValue() : this.A00);
            c2ggA05.A2T(drawableA00);
            c2ggA05.A21(anonymousClass277, C01882._name_removed__res_0x7f190008);
            c2ggA05.A1K(C01882._name_removed__res_0x7f19000e);
            c2ggA05.A1A(C01882._name_removed__res_0x7f19000e);
            c2ggA05.A1o(C28u.CENTER);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c2ggA05.A0D();
            }
            c2gf = c2ggA05.A00;
            C24750yX.A0C(c2gf);
        } else {
            c2gf = null;
        }
        c2h42.A00(c2gf);
        CharSequence charSequence = this.A08;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        int i = this.A00;
        long jA05 = AbstractC480029j.A05(c2h42, C01882._name_removed__res_0x7f190030);
        Typeface typeface = Typeface.DEFAULT;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        C41681s6 c41681s64 = c2h42.A00;
        C2IM c2imA05 = C2IK.A05(c41681s64, 0);
        c2imA05.A34(charSequence);
        c2imA05.A2z(null);
        c2imA05.A2o(i);
        c2imA05.A2s(C2H6.A00(AbstractC480329m.A01(c2h42), jA05));
        c2imA05.A2u(0);
        c2imA05.A2v(typeface);
        c2imA05.A2n(-7829368);
        c2imA05.A2g(C2H6.A00(AbstractC480329m.A01(c2h42), jDoubleToRawLongBits));
        c2imA05.A2c(C2H6.A00(AbstractC480329m.A01(c2h42), jDoubleToRawLongBits));
        c2imA05.A2e(C2H6.A00(AbstractC480329m.A01(c2h42), jDoubleToRawLongBits));
        c2imA05.A2b(C2H6.A00(AbstractC480329m.A01(c2h42), jDoubleToRawLongBits));
        c2imA05.A30(null);
        c2imA05.A2k(0);
        c2imA05.A31(enumC49722Gy);
        c2imA05.A2h(1.0f);
        c2imA05.A37(false);
        c2imA05.A2m(0);
        c2imA05.A2l(3);
        c2imA05.A33(null);
        c2imA05.A32(null);
        c2imA05.A2Y(C2H6.A00(AbstractC480329m.A01(c2h42), jDoubleToRawLongBits));
        c2imA05.A2Z(0.0f);
        c2imA05.A39(false);
        c2imA05.A35(true);
        c2imA05.A38(false);
        c2imA05.A36(false);
        c2imA05.A2x(truncateAt);
        c2imA05.A1m(null);
        c2imA05.A2y(null);
        c2h42.A00(c2imA05.A2N());
        C1GB c1gb = this.A04;
        if (c1gb != null) {
            long jA052 = AbstractC480029j.A05(c2h42, C01882._name_removed__res_0x7f190030);
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s64, " \u00b7 ", 0, i);
            AbstractC165637oT.A1D(c2h42, c2imA0Y, 0, jA052);
            AbstractC165647oU.A0r(typeface, c2h42, c2imA0Y, jDoubleToRawLongBits);
            c2imA0Y.A30(null);
            AbstractC165647oU.A16(c2imA0Y, 1, false);
            AbstractC165637oT.A1E(c2h42, c2imA0Y, jDoubleToRawLongBits);
            c2imA0Y.A39(false);
            c2imA0Y.A35(false);
            c2imA0Y.A38(false);
            c2imA0Y.A36(false);
            c2imA0Y.A1m(null);
            c2ikA0i = AbstractC165607oQ.A0i(null, c2imA0Y);
        } else {
            c2ikA0i = null;
        }
        c2h42.A00(c2ikA0i);
        c2h42.A00(c1gb);
        c2h4.A00(C2H5.A0g(c41681s62, c2h42, c29x2, null, null, null, null, null, false));
        c2h4.A00(this.A05);
        return C2H5.A0H(c41681s6, c2h4, c29x, null, null, c28u, null, null, false);
    }
}
