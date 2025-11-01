package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.Arrays;

/* renamed from: X.Qhj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53872Qhj {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C5MX A05;
    public boolean A06;
    public boolean A07;
    public C53918Qir[] A08;

    public static void A00(C53872Qhj c53872Qhj, int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            C53918Qir[] c53918QirArr = c53872Qhj.A08;
            int length = c53918QirArr.length;
            while (true) {
                length--;
                i2 = c53872Qhj.A03;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = c53918QirArr[length].A00;
                i -= i4;
                c53872Qhj.A00 -= i4;
                c53872Qhj.A01--;
                i3++;
            }
            int i5 = i2 + 1;
            System.arraycopy(c53918QirArr, i5, c53918QirArr, i5 + i3, c53872Qhj.A01);
            C53918Qir[] c53918QirArr2 = c53872Qhj.A08;
            int i6 = c53872Qhj.A03 + 1;
            Arrays.fill(c53918QirArr2, i6, i6 + i3, (Object) null);
            c53872Qhj.A03 += i3;
        }
    }

    public static void A01(C53872Qhj c53872Qhj, int i, int i2, int i3) {
        int i4;
        C5MX c5mx = c53872Qhj.A05;
        if (i < i2) {
            i4 = i | i3;
        } else {
            c5mx.DME(i3 | i2);
            i4 = i - i2;
            while (i4 >= 128) {
                c5mx.DME(128 | (i4 & StringTreeSet.OFFSET_BASE_ENCODING));
                i4 >>>= 7;
            }
        }
        c5mx.DME(i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C53872Qhj c53872Qhj, C111865Md c111865Md) {
        int iA06;
        int i;
        int iA062;
        if (c53872Qhj.A07) {
            long j = 0;
            int i2 = 0;
            while (true) {
                iA062 = c111865Md.A06();
                if (i2 >= iA062) {
                    break;
                }
                j += QWM.A02[c111865Md.A05(i2) & 255];
                i2++;
            }
            if (((int) ((j + 7) >> 3)) < iA062) {
                C5MX c5mx = new C5MX();
                long j2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < c111865Md.A06(); i4++) {
                    int iA05 = c111865Md.A05(i4) & 255;
                    int i5 = QWM.A03[iA05];
                    byte b = QWM.A02[iA05];
                    j2 = (j2 << b) | i5;
                    i3 += b;
                    while (i3 >= 8) {
                        i3 -= 8;
                        c5mx.DME((int) (j2 >> i3));
                    }
                }
                if (i3 > 0) {
                    c5mx.DME((int) ((j2 << (8 - i3)) | (255 >>> i3)));
                }
                c111865Md = c5mx.A08();
                iA06 = c111865Md.A06();
                i = 128;
            } else {
                iA06 = c111865Md.A06();
                i = 0;
            }
        }
        A01(c53872Qhj, iA06, StringTreeSet.OFFSET_BASE_ENCODING, i);
        c111865Md.A0C(c53872Qhj.A05);
    }
}
