package p000X;

import java.io.IOException;
import java.math.RoundingMode;

/* renamed from: X.Mxg */
/* loaded from: classes9.dex */
public abstract class AbstractC48239Mxg {
    public static final AbstractC48239Mxg A00;
    public static final AbstractC48239Mxg A01;
    public static final AbstractC48239Mxg A02;
    public static final AbstractC48239Mxg A03;
    public static final AbstractC48239Mxg A04;

    static {
        NGY ngy = new NGY("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray());
        MC6 mc6 = new MC6(ngy, '=');
        if (ngy.A07.length != 64) {
            throw new IllegalArgumentException();
        }
        A01 = mc6;
        NGY ngy2 = new NGY("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray());
        MC6 mc62 = new MC6(ngy2, '=');
        if (ngy2.A07.length != 64) {
            throw new IllegalArgumentException();
        }
        A02 = mc62;
        A03 = new MC8(new NGY("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567".toCharArray()), '=');
        A04 = new MC8(new NGY("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV".toCharArray()), '=');
        A00 = new MC7(new NGY("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public final String A00(byte[] bArr, int i) throws IOException {
        int length = bArr.length;
        NHW.A02(0, i, length);
        MC8 mc8 = (MC8) this;
        NGY ngy = mc8.A00;
        StringBuilder sbA0l = AnonymousClass001.A0l(ngy.A02 * AbstractC47424Mhu.A00(RoundingMode.CEILING, i, ngy.A03));
        try {
            if (mc8 instanceof MC6) {
                int i2 = 0;
                NHW.A02(0, i, length);
                for (int i3 = i; i3 >= 3; i3 -= 3) {
                    int i4 = i2 + 1;
                    int i5 = i4 + 1;
                    int i6 = ((bArr[i2] & 255) << 16) | ((bArr[i4] & 255) << 8) | (bArr[i5] & 255);
                    char[] cArr = mc8.A00.A07;
                    sbA0l.append(cArr[i6 >>> 18]);
                    sbA0l.append(cArr[(i6 >>> 12) & 63]);
                    sbA0l.append(cArr[(i6 >>> 6) & 63]);
                    sbA0l.append(cArr[i6 & 63]);
                    i2 = i5 + 1;
                }
                if (i2 < i) {
                    mc8.A01(sbA0l, bArr, i2, i - i2);
                }
            } else if (mc8 instanceof MC7) {
                MC7 mc7 = (MC7) mc8;
                NHW.A02(0, i, length);
                for (int i7 = 0; i7 < i; i7++) {
                    int i8 = bArr[i7] & 255;
                    char[] cArr2 = mc7.A00;
                    sbA0l.append(cArr2[i8]);
                    sbA0l.append(cArr2[i8 | 256]);
                }
            } else {
                int i9 = 0;
                NHW.A02(0, i, length);
                while (i9 < i) {
                    int i10 = mc8.A00.A03;
                    mc8.A01(sbA0l, bArr, i9, Math.min(i10, i - i9));
                    i9 += i10;
                }
            }
            return sbA0l.toString();
        } catch (IOException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}
