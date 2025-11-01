package p000X;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R1O implements InterfaceC161937hv {
    public int A00;

    @Override // p000X.InterfaceC161937hv
    public /* bridge */ /* synthetic */ Object CgR(C7BF c7bf, float f) {
        int i;
        int iA03;
        float f2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i2 = 0;
        boolean z = false;
        if (c7bf.A0E() == C0RG.A00) {
            z = true;
            c7bf.A0I();
        }
        while (c7bf.A0Q()) {
            AbstractC50863Ofy.A1S(arrayListA0t, (float) c7bf.A0B());
        }
        if (arrayListA0t.size() == 4 && C18N.A00(arrayListA0t.get(0)) == 1.0f) {
            arrayListA0t.set(0, AbstractC22355AkG.A0o());
            AbstractC50863Ofy.A1S(arrayListA0t, 1.0f);
            arrayListA0t.add(arrayListA0t.get(1));
            arrayListA0t.add(arrayListA0t.get(2));
            arrayListA0t.add(arrayListA0t.get(3));
            this.A00 = 2;
        }
        if (z) {
            c7bf.A0K();
        }
        int size = this.A00;
        if (size == -1) {
            size = arrayListA0t.size() / 4;
            this.A00 = size;
        }
        float[] fArr = new float[size];
        int[] iArr = new int[size];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = this.A00 * 4;
            if (i2 >= i) {
                break;
            }
            int i5 = i2 / 4;
            double dA00 = C18N.A00(arrayListA0t.get(i2));
            int i6 = i2 % 4;
            if (i6 == 0) {
                fArr[i5] = (i5 <= 0 || fArr[i5 + (-1)] < ((float) dA00)) ? (float) dA00 : ((float) dA00) + 0.01f;
            } else if (i6 == 1) {
                i3 = (int) (dA00 * 255.0d);
            } else if (i6 == 2) {
                i4 = (int) (dA00 * 255.0d);
            } else if (i6 == 3) {
                iArr[i5] = Color.argb(255, i3, i4, (int) (dA00 * 255.0d));
            }
            i2++;
        }
        C52847PuR c52847PuR = new C52847PuR();
        c52847PuR.A00 = fArr;
        c52847PuR.A01 = iArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (arrayListA0t.size() <= i) {
            return c52847PuR;
        }
        float[] fArr2 = c52847PuR.A00;
        int[] iArr2 = c52847PuR.A01;
        int size2 = (arrayListA0t.size() - i) / 2;
        float[] fArr3 = new float[size2];
        float[] fArr4 = new float[size2];
        int i7 = 0;
        while (i < arrayListA0t.size()) {
            int i8 = i % 2;
            float fA00 = C18N.A00(arrayListA0t.get(i));
            if (i8 == 0) {
                fArr3[i7] = fA00;
            } else {
                fArr4[i7] = fA00;
                i7++;
            }
            i++;
        }
        float[] fArrCopyOf = fArr2;
        int length = fArr2.length;
        if (length == 0) {
            fArrCopyOf = fArr3;
        } else if (size2 != 0) {
            int i9 = length + size2;
            fArrCopyOf = new float[i9];
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                float f3 = i11 < length ? fArr2[i11] : Float.NaN;
                float f4 = i12 < size2 ? fArr3[i12] : Float.NaN;
                if (Float.isNaN(f4) || f3 < f4) {
                    fArrCopyOf[i13] = f3;
                    i11++;
                } else if (Float.isNaN(f3) || f4 < f3) {
                    fArrCopyOf[i13] = f4;
                    i12++;
                } else {
                    fArrCopyOf[i13] = f3;
                    i11++;
                    i12++;
                    i10++;
                }
            }
            if (i10 != 0) {
                fArrCopyOf = Arrays.copyOf(fArrCopyOf, i9 - i10);
            }
        }
        int length2 = fArrCopyOf.length;
        int[] iArr3 = new int[length2];
        for (int i14 = 0; i14 < length2; i14++) {
            float f5 = fArrCopyOf[i14];
            int iBinarySearch = Arrays.binarySearch(fArr2, f5);
            int iBinarySearch2 = Arrays.binarySearch(fArr3, f5);
            if (iBinarySearch >= 0) {
                if (iBinarySearch2 <= 0) {
                    int i15 = iArr2[iBinarySearch];
                    if (size2 >= 2 && f5 > fArr3[0]) {
                        int i16 = 1;
                        do {
                            float f6 = fArr3[i16];
                            if (f6 >= f5 || i16 == size2 - 1) {
                                if (f6 <= f5) {
                                    f2 = fArr4[i16];
                                } else {
                                    int i17 = i16 - 1;
                                    float f7 = fArr3[i17];
                                    float f8 = (f5 - f7) / (f6 - f7);
                                    float f9 = fArr4[i17];
                                    float f10 = fArr4[i16];
                                    PointF pointF = C5NB.A00;
                                    f2 = f9 + (f8 * (f10 - f9));
                                }
                                iA03 = AbstractC50865Og0.A03(i15, (int) (f2 * 255.0f));
                            } else {
                                i16++;
                            }
                        } while (i16 < size2);
                        throw AnonymousClass001.A0L("Unreachable code.");
                    }
                    iA03 = AbstractC50865Og0.A03(i15, (int) (fArr4[0] * 255.0f));
                }
                iArr3[i14] = iA03;
            } else if (iBinarySearch2 < 0) {
                iBinarySearch2 = -(iBinarySearch2 + 1);
            }
            float f11 = fArr4[iBinarySearch2];
            if (iArr2.length >= 2 && f5 != fArr2[0]) {
                for (int i18 = 1; i18 < length; i18++) {
                    float f12 = fArr2[i18];
                    if (f12 >= f5 || i18 == length - 1) {
                        if (i18 != length - 1 || f5 < f12) {
                            float f13 = fArr2[i18 - 1];
                            iA03 = AbstractC50865Og0.A03(AbstractC53793QbP.A02((f5 - f13) / (f12 - f13), iArr2[i18 - 1], iArr2[i18]), (int) (f11 * 255.0f));
                        } else {
                            iA03 = Color.argb((int) (f11 * 255.0f), Color.red(iArr2[i18]), Color.green(iArr2[i18]), Color.blue(iArr2[i18]));
                        }
                    }
                }
                throw AnonymousClass001.A0L("Unreachable code.");
            }
            iA03 = iArr2[0];
            iArr3[i14] = iA03;
        }
        C52847PuR c52847PuR2 = new C52847PuR();
        c52847PuR2.A00 = fArrCopyOf;
        c52847PuR2.A01 = iArr3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52847PuR2;
    }
}
