package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQ8 extends C1H4 {
    public int A00;
    public long A01;
    public EnumC39904Iwn A02;
    public String A03;
    public Function1 A04;
    public Function1 A05;
    public boolean A06;
    public boolean A07;

    public IQ8(EnumC39904Iwn enumC39904Iwn, String str, Function1 function1, Function1 function12, int i, long j, boolean z, boolean z2) {
        this.A00 = i;
        this.A02 = enumC39904Iwn;
        this.A03 = str;
        this.A01 = j;
        this.A07 = z;
        this.A04 = function1;
        this.A05 = function12;
        this.A06 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A07;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43752Kka.A00(c479229a, this, 35), AbstractC93744aC.A1a(z));
        EnumC40033Iyx enumC40033Iyx = z ? EnumC40033Iyx.A2Q : EnumC40033Iyx.A2w;
        long jA05 = AbstractC42038JuL.A05(c479229a, EnumC40029Iyt.A1H);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(this.A00 == 0 ? AbstractC42038JuL.A02(c479229a, EnumC40030Iyu.A1X) : 0.0d);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(this.A06 ? AbstractC42038JuL.A02(c479229a, EnumC40030Iyu.A1Z) : 0.0d);
        long jA06 = AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A1a);
        long jA062 = AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A1Y);
        long jA063 = AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A1b);
        long jA064 = AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A1c);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, jA05);
        Integer num = C0RG.A06;
        C29X c29xA0M = AbstractC165637oT.A0M(C61682qx.A00(C61682qx.A00(c29xA00, num, 0, jA062), C0RG.A0G, 0, jA06), AbstractC22354AkF.A0o(0, jDoubleToRawLongBits), 0, jDoubleToRawLongBits2);
        Integer num2 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22360AkL.A0W(AbstractC36439HSu.A0U(C61692qy.A01(c29xA0M, num2, drawableA00, 2), C0RG.A05, C37262Hm3.A00(c479229a, this.A01)), C43986Kod.A00(this, 9), 2), num2, C43986Kod.A00(this, 10));
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC165607oQ.A0a(new IQY(null, C61682qx.A00(C61682qx.A00(null, C0RG.A0D, 0, jA063), num, 0, jA064), EnumC65342xb.CENTER, null, enumC40033Iyx, EnumC40028Iys.A0v, C39687ItF.A00, this.A03, null, null, null, 1, 0, false), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0Y);
    }
}
