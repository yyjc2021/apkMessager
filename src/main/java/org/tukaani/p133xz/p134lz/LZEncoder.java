package org.tukaani.p133xz.p134lz;

import com.facebook.common.dextricks.Constants;
import com.facebook.media.attachment.Kaleidoscope;
import p000X.AnonymousClass002;
import p000X.C0S6;
import p000X.C0S7;
import p000X.C0SQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public abstract class LZEncoder {
    public final int A05;
    public final int A06;
    public final int A07;
    public final byte[] A08;
    public int A02 = -1;
    public int A01 = -1;
    public boolean A04 = false;
    public int A03 = 0;
    public int A00 = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static LZEncoder A02(int i, int i2, int i3, int i4, int i5, int i6) {
        HC4 hc4;
        if (i5 == 4) {
            HC4 hc42 = new HC4(i, i2, i3, i4);
            hc42.A00 = -1;
            hc42.A04 = new C0S7(i);
            int i7 = i + 1;
            hc42.A01 = i7;
            hc42.A06 = new int[i7];
            hc42.A03 = i7;
            int i8 = i4 - 1;
            C0S6 c0s6 = new C0S6();
            c0s6.A00 = 0;
            c0s6.A02 = new int[i8];
            c0s6.A01 = new int[i8];
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            hc42.A05 = c0s6;
            if (i6 <= 0) {
                i6 = (i4 / 4) + 4;
            }
            hc42.A02 = i6;
            hc4 = hc42;
        } else {
            if (i5 != 20) {
                throw new IllegalArgumentException();
            }
            C0SQ c0sq = new C0SQ(i, i2, i3, i4);
            c0sq.A00 = -1;
            int i9 = i + 1;
            c0sq.A01 = i9;
            c0sq.A03 = i9;
            c0sq.A04 = new C0S7(i);
            c0sq.A06 = new int[i9 * 2];
            int i10 = i4 - 1;
            C0S6 c0s62 = new C0S6();
            c0s62.A00 = 0;
            c0s62.A02 = new int[i10];
            c0s62.A01 = new int[i10];
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c0sq.A05 = c0s62;
            if (i6 <= 0) {
                i6 = (i4 / 2) + 16;
            }
            c0sq.A02 = i6;
            hc4 = c0sq;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return hc4;
    }

    public static void A04(int[] iArr, int i) {
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            if (i3 <= i) {
                iArr[i2] = 0;
            } else {
                iArr[i2] = i3 - i;
            }
        }
    }

    public abstract C0S6 A06();

    public abstract void A07(int i);

    static {
        try {
            Class.forName("org.tukaani.xz.lz.LZEncoder");
        } catch (ClassNotFoundException e) {
            throw AnonymousClass002.A0A(e);
        }
    }

    public LZEncoder(int i, int i2, int i3, int i4) {
        int i5 = i2 + i;
        int i6 = i3 + 273;
        this.A08 = new byte[i5 + i6 + Math.min((i / 2) + Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED, Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION)];
        this.A06 = i5;
        this.A05 = i6;
        this.A07 = i4;
    }

    public static void A03(LZEncoder lZEncoder) {
        int i;
        int i2 = lZEncoder.A00;
        if (i2 <= 0 || (i = lZEncoder.A02) >= lZEncoder.A01) {
            return;
        }
        lZEncoder.A02 = i - i2;
        lZEncoder.A00 = 0;
        lZEncoder.A07(i2);
    }

    public int A05(int i, int i2) {
        int i3 = this.A02;
        int i4 = (i3 - i) - 1;
        int i5 = 0;
        while (i5 < i2) {
            byte[] bArr = this.A08;
            if (bArr[i3 + i5] != bArr[i4 + i5]) {
                break;
            }
            i5++;
        }
        return i5;
    }
}
