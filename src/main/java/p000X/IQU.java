package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQU extends C1H4 {
    public final C36894Hf4 A00;
    public final CharSequence A01;
    public final Function0 A02;
    public final long A03;
    public final C29X A04;
    public final EnumC40024Iyo A05;
    public final CharSequence A06;
    public final Function0 A07;
    public final Function0 A08;
    public final Function1 A09;
    public final boolean A0A;
    public final boolean A0B;

    public IQU(C29X c29x, C36894Hf4 c36894Hf4, EnumC40024Iyo enumC40024Iyo, CharSequence charSequence, CharSequence charSequence2, Function0 function0, Function0 function02, Function0 function03, Function1 function1, long j, boolean z, boolean z2) {
        C18Q.A0W(charSequence, charSequence2, function1);
        C24750yX.A0G(c36894Hf4, 5);
        this.A01 = charSequence;
        this.A06 = charSequence2;
        this.A09 = function1;
        this.A07 = function0;
        this.A00 = c36894Hf4;
        this.A03 = j;
        this.A0B = z;
        this.A02 = function02;
        this.A08 = function03;
        this.A0A = z2;
        this.A05 = enumC40024Iyo;
        this.A04 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43628KiY.A00);
        CharSequence charSequence = this.A01;
        C2JI.A00(c479229a, C43752Kka.A00(c2jgA00, this, 27), new Object[]{charSequence});
        long jA0C = AbstractC36439HSu.A0C(c479229a, C43746KkU.A00(c479229a, 39), new Object[0]);
        long jA05 = AbstractC22352AkD.A05(AbstractC165627oS.A1Y(c2jgA00) ? 0 : 12);
        boolean z = this.A0B;
        float f = z ? 1.0f : 0.5f;
        long jA06 = AbstractC165617oR.A06();
        C29X c29x = this.A04;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0H, 0, jA0C);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61682qxA0s);
        long j = this.A03;
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A2d, null);
        Integer numValueOf = Integer.valueOf(iA03);
        C41681s6 c41681s6 = c479229a.A06;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c479229a, anonymousClass277, numValueOf, iA03), anonymousClass277, j);
        C1287664v c1287664vA01 = c1287564uA0K.A01();
        Integer num = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(AbstractC120875mq.A00(C61692qy.A01(c29xA0d, num, c1287664vA01, 1), f), C0RG.A0F, Boolean.valueOf(z), 2);
        Integer num2 = C0RG.A0C;
        C29X c29xA0U = AbstractC22360AkL.A0U(c29xA01, num2, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        CharSequence charSequence2 = this.A06;
        Function0 function0 = this.A07;
        Function1 function1 = this.A09;
        Function0 function02 = this.A08;
        C36894Hf4 c36894Hf4 = this.A00;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, jA06);
        Integer num3 = C0RG.A00;
        C29X c29xA0Q = AbstractC165637oT.A0Q(AbstractC22360AkL.A0T(AbstractC165647oU.A0Q(c29xA00, num3, num, 100.0f, 0), 0, jA05), num3, AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A0G, null), 2);
        int iA05 = AbstractC165637oT.A05(c2h4A0V, AbstractC42038JuL.A00(c2h4A0V, this.A05));
        C29X c29xA0U2 = AbstractC36439HSu.A0U(c29xA0Q, C0RG.A05, new C37262Hm3(iA05, iA05, iA05, iA05));
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43746KkU.A00(c479229a, 40), new Object[0]);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        long jA08 = AbstractC22358AkJ.A08();
        C25269BtP c25269BtP = new C25269BtP(drawableA00, scaleType, C61682qx.A00(C61682qx.A00(null, num2, 0, jA08), num3, 0, jA08));
        boolean z2 = this.A0A;
        C43752Kka c43752KkaA00 = C43752Kka.A00(c2jgA00, this, 28);
        C43746KkU c43746KkUA00 = C43746KkU.A00(c2jgA00, 38);
        C24750yX.A0G(charSequence, 1);
        C18O.A1N(charSequence2, 2, function1);
        C24750yX.A0G(c36894Hf4, 9);
        C38498INr c38498INr = new C38498INr();
        c38498INr.A04 = charSequence;
        c38498INr.A03 = charSequence2;
        c38498INr.A06 = c43752KkaA00;
        c38498INr.A07 = c43746KkUA00;
        c38498INr.A09 = function1;
        c38498INr.A05 = function0;
        c38498INr.A00 = c25269BtP;
        c38498INr.A0A = z2;
        c38498INr.A02 = c36894Hf4;
        c38498INr.A08 = function02;
        c38498INr.A01 = c29xA0U2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(c38498INr, c41681s6, c2h4A0V, c29xA0U);
    }
}
