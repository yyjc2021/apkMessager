package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Qbp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53814Qbp {
    public static Function1 A00 = C55324Rfa.A00;

    public static final float A00(float[] fArr, float[] fArr2, int i, int i2) {
        int i3 = i * 4;
        return (fArr[i3] * fArr2[i2]) + (fArr[i3 + 1] * fArr2[i2 + 4]) + (fArr[i3 + 2] * fArr2[i2 + 8]) + (fArr[i3 + 3] * fArr2[i2 + 12]);
    }

    public static final void A01(float[] fArr, float[] fArr2) {
        float fA00 = A00(fArr2, fArr, 0, 0);
        float fA002 = A00(fArr2, fArr, 0, 1);
        float fA003 = A00(fArr2, fArr, 0, 2);
        float fA004 = A00(fArr2, fArr, 0, 3);
        float fA005 = A00(fArr2, fArr, 1, 0);
        float fA006 = A00(fArr2, fArr, 1, 1);
        float fA007 = A00(fArr2, fArr, 1, 2);
        float fA008 = A00(fArr2, fArr, 1, 3);
        float fA009 = A00(fArr2, fArr, 2, 0);
        float fA0010 = A00(fArr2, fArr, 2, 1);
        float fA0011 = A00(fArr2, fArr, 2, 2);
        float fA0012 = A00(fArr2, fArr, 2, 3);
        float fA0013 = A00(fArr2, fArr, 3, 0);
        float fA0014 = A00(fArr2, fArr, 3, 1);
        float fA0015 = A00(fArr2, fArr, 3, 2);
        float fA0016 = A00(fArr2, fArr, 3, 3);
        fArr[0] = fA00;
        fArr[1] = fA002;
        fArr[2] = fA003;
        fArr[3] = fA004;
        AbstractC50866Og1.A1W(fArr, fA005, fA006, fA007);
        fArr[7] = fA008;
        fArr[8] = fA009;
        fArr[9] = fA0010;
        fArr[10] = fA0011;
        fArr[11] = fA0012;
        fArr[12] = fA0013;
        fArr[13] = fA0014;
        fArr[14] = fA0015;
        fArr[15] = fA0016;
    }
}
