package p000X;

/* renamed from: X.6QZ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6QZ {
    public static float A00(C7JE c7je, float f, float f2, float f3) {
        if (c7je == null) {
            return f;
        }
        float[] fArr = ((C7Pn) c7je).A00;
        int length = fArr.length;
        int iA02 = AbstractC133766Qb.A02(fArr, f2, length);
        if (iA02 >= 0) {
            return c7je.A00[iA02];
        }
        int i = -(iA02 + 1);
        if (i == 0) {
            return c7je.A00[0];
        }
        float[] fArr2 = c7je.A00;
        if (i == length) {
            return fArr2[length - 1];
        }
        int i2 = i - 1;
        float f4 = fArr2[i2];
        return ((fArr2[i] - f4) * AbstractC133766Qb.A00(c7je.A01[i2], fArr[i2], fArr[i], f2, f3)) + f4;
    }
}
