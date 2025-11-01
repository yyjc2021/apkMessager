package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.42N, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C42N {
    @NeverInline
    public static StringIndexOutOfBoundsException A00(String str, int i, int i2) {
        return new StringIndexOutOfBoundsException(AbstractC10760Rg.A0s("length=", "; regionStart=", "; regionLength=", str.length(), i, i2));
    }

    public static void A01(int i, int i2, int i3) {
        if ((i2 | i3) < 0 || i2 > i || i - i2 < i3) {
            throw new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0s("length=", "; regionStart=", "; regionLength=", i, i2, i3));
        }
    }
}
