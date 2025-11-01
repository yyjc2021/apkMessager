package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.PuR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52847PuR {
    public float[] A00;
    public int[] A01;

    public C52847PuR A00(float[] fArr) {
        int iA02;
        int length = fArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            float f = fArr[i];
            float[] fArr2 = this.A00;
            int iBinarySearch = Arrays.binarySearch(fArr2, f);
            if (iBinarySearch >= 0) {
                iA02 = this.A01[iBinarySearch];
            } else {
                int i2 = -(iBinarySearch + 1);
                if (i2 == 0) {
                    iA02 = AbstractC50863Ofy.A0G(this.A01);
                } else {
                    int[] iArr2 = this.A01;
                    int length2 = iArr2.length - 1;
                    if (i2 == length2) {
                        iA02 = iArr2[length2];
                    } else {
                        int i3 = i2 - 1;
                        float f2 = fArr2[i3];
                        iA02 = AbstractC53793QbP.A02((f - f2) / (fArr2[i2] - f2), iArr2[i3], iArr2[i2]);
                    }
                }
            }
            iArr[i] = iA02;
        }
        C52847PuR c52847PuR = new C52847PuR();
        c52847PuR.A00 = fArr;
        c52847PuR.A01 = iArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52847PuR;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C52847PuR c52847PuR = (C52847PuR) obj;
                if (!Arrays.equals(this.A00, c52847PuR.A00) || !Arrays.equals(this.A01, c52847PuR.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.A00) * 31) + Arrays.hashCode(this.A01);
    }
}
