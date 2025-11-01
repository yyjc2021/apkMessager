package p000X;

import android.graphics.PointF;

/* renamed from: X.OvZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51567OvZ extends C7CJ {
    public C52847PuR A00;

    @Override // p000X.AbstractC50930OhC
    public /* bridge */ /* synthetic */ Object A07(C112065Mx c112065Mx, float f) {
        C52847PuR c52847PuR = this.A00;
        C52847PuR c52847PuR2 = (C52847PuR) c112065Mx.A0E;
        C52847PuR c52847PuR3 = (C52847PuR) c112065Mx.A07;
        if (c52847PuR2.equals(c52847PuR3) || f <= 0.0f) {
            int i = 0;
            while (true) {
                int[] iArr = c52847PuR2.A01;
                if (i >= iArr.length) {
                    break;
                }
                c52847PuR.A00[i] = c52847PuR2.A00[i];
                c52847PuR.A01[i] = iArr[i];
                i++;
            }
        } else if (f >= 1.0f) {
            int i2 = 0;
            while (true) {
                int[] iArr2 = c52847PuR3.A01;
                if (i2 >= iArr2.length) {
                    break;
                }
                c52847PuR.A00[i2] = c52847PuR3.A00[i2];
                c52847PuR.A01[i2] = iArr2[i2];
                i2++;
            }
        } else {
            int[] iArr3 = c52847PuR2.A01;
            int length = iArr3.length;
            int[] iArr4 = c52847PuR3.A01;
            int length2 = iArr4.length;
            if (length != length2) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0q("Cannot interpolate between gradients. Lengths vary (", " vs ", ")", length, length2));
            }
            for (int i3 = 0; i3 < length; i3++) {
                float[] fArr = c52847PuR.A00;
                float f2 = c52847PuR2.A00[i3];
                float f3 = c52847PuR3.A00[i3];
                PointF pointF = C5NB.A00;
                fArr[i3] = f2 + (f * (f3 - f2));
                c52847PuR.A01[i3] = AbstractC53793QbP.A02(f, iArr3[i3], iArr4[i3]);
            }
            int i4 = length;
            while (true) {
                float[] fArr2 = c52847PuR.A00;
                if (i4 >= fArr2.length) {
                    break;
                }
                int i5 = length - 1;
                fArr2[i4] = fArr2[i5];
                int[] iArr5 = c52847PuR.A01;
                iArr5[i4] = iArr5[i5];
                i4++;
            }
        }
        return c52847PuR;
    }
}
