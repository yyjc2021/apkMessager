package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.9Nh */
/* loaded from: classes5.dex */
public final class C196389Nh extends C1H4 {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final Drawable A05;
    public final Drawable A06;
    public final EnumC78663l7 A07;
    public final C2GD A08;

    public C196389Nh(Drawable drawable, Drawable drawable2, EnumC78663l7 enumC78663l7, C2GD c2gd, float f, float f2, float f3, float f4, float f5) {
        C24750yX.A0G(drawable2, 5);
        this.A07 = enumC78663l7;
        this.A02 = f;
        this.A06 = drawable;
        this.A01 = f2;
        this.A05 = drawable2;
        this.A00 = f3;
        this.A04 = f4;
        this.A03 = f5;
        this.A08 = c2gd;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Drawable drawable = this.A06;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, drawable, 2));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(this.A01);
        C29X c29xA00 = C61682qx.A00(c29xA0d, num, zA1b ? 1 : 0, jDoubleToRawLongBits);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, zA1b ? 1 : 0, jDoubleToRawLongBits);
        float f = this.A04;
        Integer num3 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61672qw.A00(c29xA002, num3, f, 2), C0RG.A0F, zA1b ? 1 : 0, Double.doubleToRawLongBits(this.A03)), C0RG.A0Y, this.A08, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(this.A00);
        C29X c29xA012 = C61692qy.A01(C61682qx.A00(C61682qx.A00(null, num, zA1b ? 1 : 0, jDoubleToRawLongBits2), num2, zA1b ? 1 : 0, jDoubleToRawLongBits2), num, this.A05, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC78663l7 enumC78663l7 = this.A07;
        if (enumC78663l7 != null) {
            Integer num4 = C0RG.A0Q;
            C29X c29xA003 = C61672qw.A00(C61672qw.A00(null, num3, 1.0f, 1), num2, 0.0f, 1);
            long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(this.A02);
            c2h4A0V2.A00(new C78673l8(C61682qx.A00(C61682qx.A00(c29xA003, num, zA1b ? 1 : 0, jDoubleToRawLongBits3), num2, zA1b ? 1 : 0, jDoubleToRawLongBits3), enumC78663l7, num2, num4));
        }
        return AbstractC165607oQ.A0a(C2H5.A0B(c41681s62, c2h4A0V2, c29xA012), c41681s6, c2h4A0V, c29xA01);
    }
}
