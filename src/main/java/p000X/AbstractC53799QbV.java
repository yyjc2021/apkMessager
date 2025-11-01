package p000X;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.QbV */
/* loaded from: classes10.dex */
public abstract class AbstractC53799QbV {
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0065, code lost:
    
        android.util.Log.e(r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x00ad, code lost:
    
        r1 = "ExifUtil";
        r0 = "Invalid length";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(byte[] bArr) {
        String str;
        String strA00;
        int iA01;
        int i = 0;
        while (true) {
            int i2 = i + 3;
            int length = bArr.length;
            boolean z = true;
            if (i2 >= length) {
                break;
            }
            int i3 = i + 1;
            if ((bArr[i] & 255) != 255) {
                break;
            }
            int i4 = bArr[i3] & 255;
            if (i4 != 255) {
                i3++;
                if (i4 != 216 && i4 != 1) {
                    if (i4 == 217 || i4 == 218) {
                        break;
                    }
                    int iA012 = A01(bArr, i3, 2, false);
                    if (iA012 < 2 || i3 + iA012 > length) {
                        break;
                    }
                    if (i4 == 225 && iA012 >= 8 && A01(bArr, i3 + 2, 4, false) == 1165519206 && A01(bArr, i3 + 6, 2, false) == 0) {
                        int i5 = i3 + 8;
                        int i6 = iA012 - 8;
                        if (i6 > 8) {
                            int iA013 = A01(bArr, i5, 4, false);
                            if (iA013 == 1229531648) {
                                iA01 = A01(bArr, i5 + 4, 4, z) + 2;
                                if (iA01 >= 10 || iA01 > i6) {
                                    str = "ExifUtil";
                                    strA00 = C18M.A00(767);
                                } else {
                                    int i7 = i5 + iA01;
                                    int i8 = i6 - iA01;
                                    int iA014 = A01(bArr, i7 - 2, 2, z);
                                    while (true) {
                                        int i9 = iA014 - 1;
                                        if (iA014 <= 0 || i8 < 12) {
                                            break;
                                        }
                                        if (A01(bArr, i7, 2, z) == 274) {
                                            switch (A01(bArr, i7 + 8, 2, z)) {
                                            }
                                        } else {
                                            i7 += 12;
                                            i8 -= 12;
                                            iA014 = i9;
                                        }
                                    }
                                }
                            } else if (iA013 != 1296891946) {
                                str = "ExifUtil";
                                strA00 = "Invalid byte order";
                            } else {
                                z = false;
                                iA01 = A01(bArr, i5 + 4, 4, z) + 2;
                                if (iA01 >= 10) {
                                }
                                str = "ExifUtil";
                                strA00 = C18M.A00(767);
                            }
                        }
                    } else {
                        i = i3 + iA012;
                    }
                }
            }
            i = i3;
        }
        return 0;
    }

    public static int A01(byte[] bArr, int i, int i2, boolean z) {
        int i3 = 1;
        if (z) {
            i += i2 - 1;
            i3 = -1;
        }
        int i4 = 0;
        while (true) {
            int i5 = i2 - 1;
            if (i2 <= 0) {
                return i4;
            }
            i4 = (bArr[i] & 255) | (i4 << 8);
            i += i3;
            i2 = i5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x004d, code lost:
    
        throw p000X.AnonymousClass001.A0H("This EXIF util only supports JPEG");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static QZX A02(byte[] bArr) throws IOException {
        int iA02;
        int length;
        ByteOrder byteOrder;
        Charset charset = QZX.A03;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        QZX qzx = new QZX();
        qzx.A02 = new HashMap[3];
        qzx.A01 = new HashSet(3);
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        qzx.A00 = byteOrder2;
        int i = 0;
        do {
            try {
                qzx.A02[i] = AnonymousClass001.A0w();
                i++;
            } catch (IOException unused) {
            }
        } while (i < 3);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(byteArrayInputStream, 5000);
        bufferedInputStream.mark(5000);
        byte[] bArr2 = new byte[5000];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i2 = 0;
        while (true) {
            byte[] bArr3 = QZX.A06;
            if (i2 >= 3) {
                RJV rjv = new RJV(bufferedInputStream);
                rjv.A02 = byteOrder2;
                byte bA00 = rjv.A00();
                if (bA00 != -1) {
                    throw C18O.A0P("Invalid marker: ", Integer.toHexString(bA00 & 255));
                }
                if (rjv.A00() != -40) {
                    throw C18O.A0P("Invalid marker: ", Integer.toHexString(255));
                }
                do {
                    byte bA002 = rjv.A00();
                    if (bA002 != -1) {
                        throw C18O.A0P("Invalid marker:", Integer.toHexString(bA002 & 255));
                    }
                    byte bA003 = rjv.A00();
                    if (bA003 != -39 && bA003 != -38) {
                        iA02 = rjv.A02() - 2;
                        if (iA02 < 0) {
                            throw AnonymousClass001.A0H("Invalid length");
                        }
                        if (bA003 == -31) {
                            byte[] bArr4 = new byte[iA02];
                            rjv.A06(bArr4);
                            byte[] bArr5 = QZX.A05;
                            if (bArr5 != null && iA02 >= (length = bArr5.length)) {
                                boolean z = true;
                                for (int i3 = 0; i3 < length; i3++) {
                                    if (bArr4[i3] != bArr5[i3]) {
                                        z = false;
                                    }
                                }
                                if (z) {
                                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, length, iA02);
                                    RJV rjv2 = new RJV(new ByteArrayInputStream(bArrCopyOfRange));
                                    int length2 = bArrCopyOfRange.length;
                                    short sA04 = rjv2.A04();
                                    if (sA04 == 18761) {
                                        byteOrder = ByteOrder.LITTLE_ENDIAN;
                                    } else {
                                        if (sA04 != 19789) {
                                            throw C18O.A0P("Invalid byte order: ", Integer.toHexString(sA04));
                                        }
                                        byteOrder = ByteOrder.BIG_ENDIAN;
                                    }
                                    qzx.A00 = byteOrder;
                                    rjv2.A02 = byteOrder;
                                    int iA022 = rjv2.A02();
                                    if (iA022 != 42) {
                                        throw C18O.A0P("Invalid start code: ", Integer.toHexString(iA022));
                                    }
                                    int iA01 = rjv2.A01();
                                    if (iA01 < 8 || iA01 >= length2) {
                                        throw AbstractC50864Ofz.A0m("Invalid first Ifd offset: ", iA01);
                                    }
                                    int i4 = iA01 - 8;
                                    if (i4 > 0 && rjv2.A03(i4) != i4) {
                                        throw AbstractC50864Ofz.A0m("Couldn't jump to first Ifd: ", i4);
                                    }
                                    QZX.A00(rjv2, qzx, 0);
                                }
                            }
                            iA02 = 0;
                        }
                    }
                } while (rjv.A03(iA02) == iA02);
                throw AnonymousClass001.A0H("Invalid JPEG segment");
            }
            if (bArr2[i2] != bArr3[i2]) {
                break;
            }
            i2++;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qzx;
    }
}
