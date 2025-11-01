package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.6OK, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6OK {
    public static final byte[] A02 = {0, 0, 0, 1};
    public static final float[] A03 = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object A01 = new Object();
    public static int[] A00 = new int[10];

    public static C7QR A00(C133276Od c133276Od) {
        c133276Od.A04();
        int iA03 = c133276Od.A03(6);
        int iA032 = c133276Od.A03(6);
        int iA033 = c133276Od.A03(3) - 1;
        C7QR c7qr = new C7QR();
        c7qr.A01 = iA03;
        c7qr.A00 = iA032;
        c7qr.A02 = iA033;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7qr;
    }

    public static C52662PrE A01(C52662PrE c52662PrE, C133276Od c133276Od, int i, boolean z) {
        int iA03;
        boolean zA06;
        int iA032;
        int i2;
        int[] iArr = new int[6];
        if (z) {
            iA03 = c133276Od.A03(2);
            zA06 = c133276Od.A06();
            iA032 = c133276Od.A03(5);
            int i3 = 0;
            i2 = 0;
            do {
                if (c133276Od.A06()) {
                    i2 |= 1 << i3;
                }
                i3++;
            } while (i3 < 32);
            int i4 = 0;
            do {
                iArr[i4] = c133276Od.A03(8);
                i4++;
            } while (i4 < 6);
        } else if (c52662PrE != null) {
            iA03 = c52662PrE.A03;
            zA06 = c52662PrE.A04;
            iA032 = c52662PrE.A02;
            i2 = c52662PrE.A01;
            iArr = c52662PrE.A05;
        } else {
            iA03 = 0;
            zA06 = false;
            iA032 = 0;
            i2 = 0;
        }
        int iA033 = c133276Od.A03(8);
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            if (c133276Od.A06()) {
                i5 += 88;
            }
            if (c133276Od.A06()) {
                i5 += 8;
            }
        }
        c133276Od.A05(i5);
        if (i > 0) {
            c133276Od.A05((8 - i) * 2);
        }
        C52662PrE c52662PrE2 = new C52662PrE();
        c52662PrE2.A03 = iA03;
        c52662PrE2.A04 = zA06;
        c52662PrE2.A02 = iA032;
        c52662PrE2.A01 = i2;
        c52662PrE2.A05 = iArr;
        c52662PrE2.A00 = iA033;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52662PrE2;
    }
}
