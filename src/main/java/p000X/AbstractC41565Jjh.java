package p000X;

import android.graphics.drawable.GradientDrawable;

/* renamed from: X.Jjh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41565Jjh {
    public static final long A00;
    public static final long A01;
    public static final long A02;
    public static final long A03;
    public static final long A04;
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public static final EnumC40033Iyx A09;
    public static final EnumC40033Iyx A0A = EnumC40033Iyx.A04;
    public static final EnumC40033Iyx A0B;
    public static final EnumC40033Iyx A0C;

    static {
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A0A;
        A09 = enumC40033Iyx;
        A0B = enumC40033Iyx;
        long jA0B = AbstractC165627oS.A0B();
        A03 = jA0B;
        A02 = jA0B;
        long jA0G = AbstractC165627oS.A0G();
        A01 = jA0G;
        A00 = jA0G;
        A08 = jA0G;
        A0C = EnumC40033Iyx.A0f;
        A07 = Double.doubleToRawLongBits(168.0d);
        A06 = AbstractC165617oR.A06();
        A04 = jA0G;
        A05 = jA0B;
    }

    public static final GradientDrawable A00(InterfaceC881248q interfaceC881248q, Integer num, float f, int i) {
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setShape(0);
        gradientDrawableA0c.setCornerRadius(f);
        gradientDrawableA0c.setColor(i);
        gradientDrawableA0c.setStroke(AbstractC22360AkL.A05(interfaceC881248q, 1.0d), num != null ? num.intValue() : 0);
        return gradientDrawableA0c;
    }
}
