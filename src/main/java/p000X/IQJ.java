package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes8.dex */
public final class IQJ extends C1H4 {
    public final int A00;
    public final JAN A01;
    public final Integer A02;
    public final C29X A03;
    public final C2H6 A04;
    public final C2H6 A05;
    public final C2H6 A06;
    public final Float A07;
    public final Float A08;

    public IQJ(C29X c29x, C2H6 c2h6, C2H6 c2h62, C2H6 c2h63, JAN jan, Float f, Float f2, Integer num, int i) {
        C24750yX.A0G(num, 3);
        this.A00 = i;
        this.A02 = num;
        this.A04 = c2h6;
        this.A06 = c2h62;
        this.A05 = c2h63;
        this.A08 = f;
        this.A07 = f2;
        this.A03 = c29x;
        this.A01 = jan;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC36870Hef enumC36870Hef;
        C29Y c29y;
        C29X c29xA00;
        InterfaceC44222Kt4 interfaceC44222Kt4A02 = AbstractC41986JtH.A02(c479229a);
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00(interfaceC44222Kt4A02);
        int iIntValue = this.A02.intValue();
        if (iIntValue == 0) {
            enumC36870Hef = EnumC36870Hef.A03;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            enumC36870Hef = EnumC36870Hef.A02;
        }
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A1R, null);
        C03R c03rA17 = C18N.A17(EnumC39837Ivi.A03, EnumC39837Ivi.A02);
        C2H6 c2h6 = this.A04;
        long jA04 = c2h6 != null ? c2h6.A00 : AbstractC42038JuL.A04(c479229a, EnumC40024Iyo.A0A);
        Float f = this.A07;
        C2H6 c2h6A0n = (f == null && this.A05 == null) ? AbstractC36438HSt.A0n(AbstractC42038JuL.A01(c479229a, EnumC40029Iyt.A0a)) : this.A05;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, new C43398Kek(interfaceC44222Kt4A02, c479229a, enumC36870Hef, interfaceC44803L6iA00, this, c03rA17, iA03, jA04), new Object[]{interfaceC44222Kt4A02, interfaceC44803L6iA00, enumC36870Hef, Integer.valueOf(this.A00), Integer.valueOf(iA03), AbstractC22352AkD.A0f(jA04), c03rA17.first, c03rA17.second});
        C2H6 c2h62 = this.A06;
        if (c2h62 != null) {
            long j = c2h62.A00;
            c29y = C29X.A02;
            c29xA00 = C61682qx.A00(null, C0RG.A00, 0, j);
        } else {
            c29y = C29X.A02;
            c29xA00 = c29y;
        }
        Float f2 = this.A08;
        C29X c29xA002 = f2 != null ? C61672qw.A00(null, C0RG.A00, f2.floatValue(), 0) : c29y;
        C29X c29xA0i = c2h6A0n != null ? AbstractC36438HSt.A0i(null, 0, c2h6A0n.A00) : c29y;
        C29X c29xA003 = f != null ? C61672qw.A00(null, C0RG.A01, f.floatValue(), 0) : c29y;
        C29X c29x = this.A03;
        if (c29x == null) {
            c29x = c29y;
        }
        return new C25269BtP(drawableA00, ImageView.ScaleType.CENTER_CROP, c29x.A00(c29xA00).A00(c29xA002).A00(c29xA0i).A00(c29xA003));
    }
}
