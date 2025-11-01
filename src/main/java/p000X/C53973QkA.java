package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: X.QkA */
/* loaded from: classes10.dex */
public final class C53973QkA {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public List A05;
    public InterfaceC56221RyP A06;
    public C53918Qir[] A07;

    public static int A00(C53973QkA c53973QkA, int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            int i5 = c53973QkA.A06.readByte() & 255;
            if ((i5 & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (i5 & StringTreeSet.OFFSET_BASE_ENCODING) << i4;
            i4 += 7;
        }
    }

    public static C111865Md A01(C53973QkA c53973QkA) throws IOException {
        int i = c53973QkA.A06.readByte() & 255;
        boolean zA1P = AnonymousClass001.A1P(i & 128, 128);
        int iA00 = A00(c53973QkA, i, StringTreeSet.OFFSET_BASE_ENCODING);
        if (!zA1P) {
            return c53973QkA.A06.Ckq(iA00);
        }
        QWM qwm = QWM.A01;
        byte[] bArrCkp = c53973QkA.A06.Ckp(iA00);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        QJG qjg = qwm.A00;
        int i2 = 0;
        int i3 = 0;
        for (byte b : bArrCkp) {
            i2 = (i2 << 8) | (b & 255);
            i3 += 8;
            while (i3 >= 8) {
                qjg = qjg.A02[(i2 >>> (i3 - 8)) & 255];
                if (qjg.A02 == null) {
                    byteArrayOutputStream.write(qjg.A00);
                    i3 -= qjg.A01;
                    qjg = qjg;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            QJG qjg2 = qjg.A02[(i2 << (8 - i3)) & 255];
            if (qjg2.A02 != null || qjg2.A01 > i3) {
                break;
            }
            byteArrayOutputStream.write(qjg2.A00);
            i3 -= qjg2.A01;
            qjg = qjg;
        }
        return C111865Md.A04(byteArrayOutputStream.toByteArray());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C111865Md A02(C53973QkA c53973QkA, int i) throws IOException {
        boolean z;
        C53918Qir c53918Qir;
        if (i >= 0) {
            z = i <= 60;
        }
        C53918Qir[] c53918QirArr = QVG.A01;
        if (!z) {
            int i2 = c53973QkA.A04 + 1 + (i - 61);
            if (i2 >= 0) {
                C53918Qir[] c53918QirArr2 = c53973QkA.A07;
                if (i2 < c53918QirArr2.length) {
                    c53918Qir = c53918QirArr2[i2];
                }
            }
            throw AbstractC50864Ofz.A0m("Header index too large ", i + 1);
        }
        c53918Qir = c53918QirArr[i];
        return c53918Qir.A01;
    }

    public static void A03(C53973QkA c53973QkA, int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            C53918Qir[] c53918QirArr = c53973QkA.A07;
            int length = c53918QirArr.length;
            while (true) {
                length--;
                i2 = c53973QkA.A04;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = c53918QirArr[length].A00;
                i -= i4;
                c53973QkA.A00 -= i4;
                c53973QkA.A01--;
                i3++;
            }
            int i5 = i2 + 1;
            System.arraycopy(c53918QirArr, i5, c53918QirArr, i5 + i3, c53973QkA.A01);
            c53973QkA.A04 += i3;
        }
    }
}
