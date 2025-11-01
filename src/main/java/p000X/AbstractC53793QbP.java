package p000X;

/* renamed from: X.QbP */
/* loaded from: classes10.dex */
public abstract class AbstractC53793QbP {
    public static float A00(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float A01(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int A02(float f, int i, int i2) {
        if (i == i2 || f <= 0.0f) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float fA00 = A00(((i >> 16) & 255) / 255.0f);
        float fA002 = A00(((i >> 8) & 255) / 255.0f);
        float fA003 = A00((i & 255) / 255.0f);
        float fA004 = A00(((i2 >> 16) & 255) / 255.0f);
        float fA005 = A00(((i2 >> 8) & 255) / 255.0f);
        float fA006 = A00((i2 & 255) / 255.0f);
        float fA007 = AbstractC36435HSq.A00(((i2 >> 24) & 255) / 255.0f, ((i >> 24) & 255) / 255.0f, f);
        float fA008 = AbstractC36435HSq.A00(fA004, fA00, f);
        float fA009 = AbstractC36435HSq.A00(fA005, fA002, f);
        return (Math.round(A01(fA008) * 255.0f) << 16) | (Math.round(fA007 * 255.0f) << 24) | (Math.round(A01(fA009) * 255.0f) << 8) | Math.round(A01(fA003 + (f * (fA006 - fA003))) * 255.0f);
    }
}
