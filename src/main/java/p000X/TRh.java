package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TRh {
    public static final U92 A01 = new TZ4();
    public static final U92 A00 = new TZ3();
    public static final U93 A05 = new TZ9();
    public static final U93 A04 = new TZ8();
    public static final InterfaceC60161UBr A02 = new TZ6();
    public static final InterfaceC60161UBr A03 = new TZ7();

    public static final TZ5 A00(float f) {
        C59839TyV c59839TyV = new C59839TyV(1);
        TZ5 tz5 = new TZ5();
        tz5.A00 = f;
        tz5.A03 = true;
        tz5.A02 = c59839TyV;
        tz5.A01 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tz5;
    }

    public static final void A01(int[] iArr, int[] iArr2, int i, boolean z) {
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = (i - i3) / (length + 1);
        float f2 = f;
        if (z) {
            for (int i5 = length - 1; -1 < i5; i5--) {
                int i6 = iArr[i5];
                iArr2[i5] = Math.round(f2);
                f2 += i6 + f;
            }
            return;
        }
        float f3 = f;
        int i7 = 0;
        while (i2 < length) {
            int i8 = iArr[i2];
            iArr2[i7] = Math.round(f3);
            f3 += i8 + f;
            i2++;
            i7++;
        }
    }
}
