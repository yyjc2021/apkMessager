package p000X;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IR0 extends C1H4 {
    public final CharSequence A00;
    public final C29X A01;
    public final L6Z A02;
    public final CharSequence A03;
    public final Function0 A04;
    public final boolean A05;
    public final boolean A06;

    public IR0(C29X c29x, L6Z l6z, CharSequence charSequence, CharSequence charSequence2, Function0 function0, boolean z, boolean z2) {
        AbstractC22360AkL.A1N(charSequence, charSequence2);
        this.A00 = charSequence;
        this.A02 = l6z;
        this.A04 = function0;
        this.A03 = charSequence2;
        this.A05 = z;
        this.A06 = z2;
        this.A01 = c29x;
    }

    private final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, C29X c29x, C40967JZw c40967JZw, boolean z) {
        Integer num = c40967JZw.A0D;
        if (num != null) {
            num.intValue();
        }
        C29Y c29y = C29X.A02;
        KKR kkr = c40967JZw.A07;
        if (!z || kkr == null) {
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
            Integer num2 = c40967JZw.A0G;
            Integer num3 = c40967JZw.A0F;
            return AbstractC22354AkF.A0b(new IQW(null, c29y, EnumC65342xb.CENTER, null, EnumC36706Hbu.CENTER, c40967JZw.A0A, (num2 == null || num3 == null) ? C39408IoY.A00 : C39409IoZ.A00(num2, num3), this.A00, null, null, 1, 0, false), c41681s6AgU, c2h4A0V, c29x);
        }
        C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU2);
        C24750yX.A0G(c29y, 2);
        C38413IKk c38413IKk = new C38413IKk();
        c38413IKk.A01 = kkr;
        c38413IKk.A00 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22354AkF.A0b(c38413IKk, c41681s6AgU2, c2h4A0V2, c29x);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float f;
        GradientDrawable gradientDrawableA09;
        Function0 function0;
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C40967JZw c40967JZw = (C40967JZw) AbstractC41986JtH.A04(c479229a, this.A02);
        AbstractC40092J0g abstractC40092J0g = c40967JZw.A08;
        if (C24750yX.areEqual(abstractC40092J0g, C39393IoJ.A00)) {
            f = 0.0f;
        } else {
            if (!C24750yX.areEqual(abstractC40092J0g, C39394IoK.A00)) {
                throw C18N.A16();
            }
            f = 1.0f;
        }
        Integer num = c40967JZw.A0B;
        if (num != null) {
            int iIntValue = num.intValue();
            int i = c40967JZw.A02;
            int i2 = c40967JZw.A01;
            int iA03 = C18P.A03(c40967JZw.A0C);
            gradientDrawableA09 = AbstractC22355AkG.A09(0);
            gradientDrawableA09.setColor(iIntValue);
            gradientDrawableA09.setStroke(AbstractC165637oT.A05(c479229a, i2), iA03);
            gradientDrawableA09.setCornerRadius(AbstractC165637oT.A05(c479229a, i));
        } else {
            gradientDrawableA09 = null;
        }
        boolean z2 = this.A05;
        float f2 = z2 ? 1.0f : c40967JZw.A00;
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(null, num2, f, 1);
        long jA05 = AbstractC22352AkD.A05(c40967JZw.A03);
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA00, C0RG.A0C, 0, jA05), C0RG.A0Y, 0, jA05);
        long jA052 = AbstractC22352AkD.A05(c40967JZw.A05);
        long jA053 = AbstractC22352AkD.A05(c40967JZw.A04);
        Integer num3 = C0RG.A1G;
        C29X c29xA003 = C80U.A00(C61692qy.A01(AbstractC22362AkN.A0U(c29xA002, AbstractC165607oQ.A0s(num3, 0, jA052), 0, jA053), C0RG.A00, gradientDrawableA09, 2), num3, AbstractC22352AkD.A05(c40967JZw.A06));
        CharSequence charSequence = this.A03;
        if (charSequence != null) {
            c29xA003 = AbstractC165637oT.A0U(c29xA003, charSequence, 0);
        }
        C29X c29xA004 = AbstractC120875mq.A00(AbstractC165637oT.A0R(C61692qy.A01(c29xA003, num2, "android.widget.Button", 0), C0RG.A0F, 2, z2), f2);
        InterfaceC44797L6b interfaceC44797L6b = c40967JZw.A09;
        if (!z2 || (function0 = this.A04) == null || (z = this.A06)) {
            return A05(c479229a, c29xA004.A00(this.A01), c40967JZw, this.A06);
        }
        AnonymousClass271 anonymousClass271A05 = A05(c479229a, c29xA004, c40967JZw, z);
        C29X c29x = this.A01;
        if (c29x == null) {
            c29x = c29y;
        }
        return AbstractC36435HSq.A16(anonymousClass271A05, c29x, interfaceC44797L6b, function0, null);
    }
}
