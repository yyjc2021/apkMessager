package p000X;

import java.util.Arrays;

/* renamed from: X.Qxk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54178Qxk implements U9I {
    public final float[] A00;
    public final float[] A01;

    public C54178Qxk(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length) {
            throw AnonymousClass001.A0L("Array lengths must match and be nonzero");
        }
        this.A00 = fArr;
        this.A01 = fArr2;
    }

    public static final float A00(float[] fArr, float[] fArr2, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fA00;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            fA00 = fArr2[iBinarySearch];
        } else {
            int i = (-(iBinarySearch + 1)) - 1;
            int length = fArr.length - 1;
            if (i >= length) {
                float f6 = fArr[length];
                float f7 = fArr2[length];
                if (f6 != 0.0f) {
                    return f * (f7 / f6);
                }
                return 0.0f;
            }
            if (i == -1) {
                f3 = fArr[0];
                f5 = fArr2[0];
                f4 = 0.0f;
                f2 = 0.0f;
            } else {
                f2 = fArr[i];
                int i2 = i + 1;
                f3 = fArr[i2];
                f4 = fArr2[i];
                f5 = fArr2[i2];
            }
            fA00 = AbstractC36435HSq.A00(f5, f4, AbstractC50864Ofz.A01(1.0f, f2 == f3 ? 0.0f : (fAbs - f2) / (f3 - f2), 0.0f));
        }
        return fSignum * fA00;
    }

    @Override // p000X.U9I
    public float AIQ(float f) {
        return A00(this.A01, this.A00, f);
    }

    @Override // p000X.U9I
    public float AIU(float f) {
        return A00(this.A00, this.A01, f);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C54178Qxk)) {
                C54178Qxk c54178Qxk = (C54178Qxk) obj;
                if (!Arrays.equals(this.A00, c54178Qxk.A00) || !Arrays.equals(this.A01, c54178Qxk.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.A00) * 31) + Arrays.hashCode(this.A01);
    }

    public String toString() {
        String string = Arrays.toString(this.A00);
        C24750yX.A0C(string);
        String string2 = Arrays.toString(this.A01);
        C24750yX.A0C(string2);
        return AbstractC10760Rg.A0y("FontScaleConverter{fromSpValues=", string, ", toDpValues=", string2, '}');
    }
}
