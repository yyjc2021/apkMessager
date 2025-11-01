package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QZX {
    public static final Charset A03;
    public static final byte[] A05;
    public static final C53469QIt[][] A09;
    public static final HashMap A0A;
    public static final HashSet A0B;
    public static final C53469QIt[] A0C;
    public static final C53469QIt[] A0D;
    public static final C53469QIt[] A0E;
    public static final HashMap[] A0F;
    public ByteOrder A00;
    public Set A01;
    public HashMap[] A02;
    public static final byte[] A06 = {-1, -40, -1};
    public static final String[] A08 = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};
    public static final int[] A07 = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] A04 = {65, 83, 67, 73, 73, 0, 0, 0};

    static {
        C53469QIt[] c53469QItArr = {new C53469QIt("Orientation", 274, 3), new C53469QIt("SubIFDPointer", 330, 4), new C53469QIt("ExifIFDPointer", 34665, 4)};
        A0E = c53469QItArr;
        C53469QIt[] c53469QItArr2 = {new C53469QIt("ExposureTime", 33434, 5), new C53469QIt("PhotographicSensitivity", 34855, 3), new C53469QIt("ShutterSpeedValue", 37377, 10), new C53469QIt("ApertureValue", 37378, 5), new C53469QIt("FocalLength", 37386, 5), new C53469QIt("WhiteBalance", 41987, 3), new C53469QIt("DigitalZoomRatio", 41988, 5), new C53469QIt("FocalLengthIn35mmFilm", 41989, 3)};
        A0D = c53469QItArr2;
        A09 = new C53469QIt[][]{c53469QItArr, c53469QItArr2, c53469QItArr};
        A0C = new C53469QIt[]{new C53469QIt("SubIFDPointer", 330, 4), new C53469QIt("ExifIFDPointer", 34665, 4)};
        A0F = new HashMap[3];
        A0B = AnonymousClass001.A0y(new String[]{"DigitalZoomRatio", "ExposureTime"});
        A0A = AnonymousClass001.A0w();
        Charset charsetForName = Charset.forName("US-ASCII");
        A03 = charsetForName;
        A05 = "Exif\u0000\u0000".getBytes(charsetForName);
        int i = 0;
        while (true) {
            C53469QIt[][] c53469QItArr3 = A09;
            if (i >= 3) {
                AnonymousClass001.A1E(Integer.valueOf(A0C[1].A00), A0A, 1);
                return;
            }
            HashMap[] mapArr = A0F;
            mapArr[i] = AnonymousClass001.A0w();
            for (C53469QIt c53469QIt : c53469QItArr3[i]) {
                mapArr[i].put(Integer.valueOf(c53469QIt.A00), c53469QIt);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(RJV rjv, QZX qzx, int i) throws IOException {
        long j;
        Number numberA0j;
        int iA02;
        long jA01;
        int i2;
        Set set = qzx.A01;
        set.add(Integer.valueOf(rjv.A00));
        int i3 = rjv.A00 + 2;
        int i4 = rjv.A03;
        if (i3 <= i4) {
            short sA04 = rjv.A04();
            if (rjv.A00 + (sA04 * 12) > i4 || sA04 <= 0) {
                return;
            }
            short s = 0;
            do {
                int iA022 = rjv.A02();
                int iA023 = rjv.A02();
                int iA01 = rjv.A01();
                long j2 = rjv.A00 + 4;
                HashMap map = A0F[i];
                Integer numValueOf = Integer.valueOf(iA022);
                C53469QIt c53469QIt = (C53469QIt) map.get(numValueOf);
                if (c53469QIt == null || iA023 <= 0) {
                    rjv.A05(j2);
                } else {
                    int[] iArr = A07;
                    if (iA023 < 14) {
                        int i5 = c53469QIt.A01;
                        if (i5 == 7) {
                            if (iA023 == 7) {
                                iA023 = i5;
                            }
                            j = iA01 * iArr[iA023];
                            if (j < 0 && j <= 2147483647L) {
                                if (j > 4) {
                                    long jA012 = rjv.A01();
                                    if (jA012 + j <= i4) {
                                        rjv.A05(jA012);
                                        numberA0j = AbstractC50863Ofy.A0j(numValueOf, A0A);
                                        if (numberA0j == null) {
                                            if (iA023 == 3) {
                                                iA02 = rjv.A02();
                                            } else if (iA023 == 4) {
                                                jA01 = rjv.A01() & KeyPairVersion.UINT32MAX;
                                                if (jA01 > 0 && jA01 < i4 && !set.contains(Integer.valueOf((int) jA01))) {
                                                    rjv.A05(jA01);
                                                    A00(rjv, qzx, numberA0j.intValue());
                                                }
                                            } else if (iA023 == 8) {
                                                iA02 = rjv.A04();
                                            } else if (iA023 == 9 || iA023 == 13) {
                                                iA02 = rjv.A01();
                                            }
                                            jA01 = iA02;
                                            if (jA01 > 0) {
                                                rjv.A05(jA01);
                                                A00(rjv, qzx, numberA0j.intValue());
                                            }
                                        } else {
                                            byte[] bArr = new byte[(int) j];
                                            rjv.A06(bArr);
                                            QYa qYa = new QYa();
                                            qYa.A00 = iA023;
                                            qYa.A01 = iA01;
                                            qYa.A02 = bArr;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            qzx.A02[i].put(c53469QIt.A02, qYa);
                                            if (rjv.A00 != j2) {
                                            }
                                        }
                                    }
                                    rjv.A05(j2);
                                } else {
                                    numberA0j = AbstractC50863Ofy.A0j(numValueOf, A0A);
                                    if (numberA0j == null) {
                                    }
                                    rjv.A05(j2);
                                }
                            }
                        } else {
                            if (iA023 != 7) {
                                if (i5 != iA023) {
                                    if (i5 != 4) {
                                        i2 = i5 == 9 ? 8 : 3;
                                        rjv.A05(j2);
                                    }
                                    if (iA023 == i2) {
                                    }
                                }
                            }
                            j = iA01 * iArr[iA023];
                            if (j < 0) {
                                rjv.A05(j2);
                            }
                        }
                    }
                }
                s = (short) (s + 1);
            } while (s < sA04);
            if (rjv.A00 + 4 <= i4) {
                int iA012 = rjv.A01();
                long j3 = iA012;
                if (j3 <= 0 || iA012 >= i4 || set.contains(Integer.valueOf(iA012))) {
                    return;
                }
                rjv.A05(j3);
            }
        }
    }

    public double A01(String str) {
        int i = 0;
        do {
            QYa qYa = (QYa) this.A02[i].get(str);
            if (qYa != null) {
                try {
                    Object objA00 = QYa.A00(qYa, this.A00);
                    if (objA00 == null) {
                        throw AbstractC50863Ofy.A0k("NULL can't be converted to a double value");
                    }
                    if (objA00 instanceof String) {
                        return Double.parseDouble((String) objA00);
                    }
                    if (objA00 instanceof long[]) {
                        if (((long[]) objA00).length == 1) {
                            return r4[0];
                        }
                        throw AbstractC50863Ofy.A0k("There are more than one component");
                    }
                    if (objA00 instanceof int[]) {
                        if (((int[]) objA00).length == 1) {
                            return r4[0];
                        }
                        throw AbstractC50863Ofy.A0k("There are more than one component");
                    }
                    if (objA00 instanceof double[]) {
                        double[] dArr = (double[]) objA00;
                        if (dArr.length == 1) {
                            return dArr[0];
                        }
                        throw AbstractC50863Ofy.A0k("There are more than one component");
                    }
                    if (!(objA00 instanceof C52753Pso[])) {
                        throw AbstractC50863Ofy.A0k("Couldn't find a double value");
                    }
                    C52753Pso[] c52753PsoArr = (C52753Pso[]) objA00;
                    if (c52753PsoArr.length != 1) {
                        throw AbstractC50863Ofy.A0k("There are more than one component");
                    }
                    C52753Pso c52753Pso = c52753PsoArr[0];
                    return c52753Pso.A01 / c52753Pso.A00;
                } catch (NumberFormatException unused) {
                    return -1.0d;
                }
            }
            i++;
        } while (i < 3);
        return -1.0d;
    }

    public int A02(String str, int i) {
        int i2 = 0;
        do {
            QYa qYa = (QYa) this.A02[i2].get(str);
            if (qYa != null) {
                try {
                    Object objA00 = QYa.A00(qYa, this.A00);
                    if (objA00 == null) {
                        throw AbstractC50863Ofy.A0k("NULL can't be converted to a integer value");
                    }
                    if (objA00 instanceof String) {
                        return Integer.parseInt((String) objA00);
                    }
                    if (objA00 instanceof long[]) {
                        long[] jArr = (long[]) objA00;
                        if (jArr.length == 1) {
                            return (int) jArr[0];
                        }
                        throw AbstractC50863Ofy.A0k("There are more than one component");
                    }
                    if (!(objA00 instanceof int[])) {
                        throw AbstractC50863Ofy.A0k("Couldn't find a integer value");
                    }
                    int[] iArr = (int[]) objA00;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw AbstractC50863Ofy.A0k("There are more than one component");
                } catch (NumberFormatException unused) {
                    return i;
                }
            }
            i2++;
        } while (i2 < 3);
        return i;
    }
}
