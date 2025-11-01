package p000X;

import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.3tS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83193tS {
    public static final String A00 = String.valueOf(Integer.MIN_VALUE);
    public static final String A01 = String.valueOf(Long.MIN_VALUE);
    public static final int[] A02;
    public static final String[] A03;
    public static final String[] A04;

    static {
        int[] iArr = new int[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
        A02 = iArr;
        int i = 0;
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = 0;
            do {
                int i4 = 0;
                do {
                    iArr[i] = ((i2 + 48) << 16) | ((i3 + 48) << 8) | (i4 + 48);
                    i4++;
                    i++;
                } while (i4 < 10);
                i3++;
            } while (i3 < 10);
        }
        A03 = new String[]{ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_BACK, "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        A04 = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    public static int A00(int i) {
        return (int) ((i * 274877907) >>> 38);
    }

    public static int A01(int i, char[] cArr, int i2) {
        int i3;
        int[] iArr;
        int iA02;
        if (i < 0) {
            if (i == Integer.MIN_VALUE) {
                String str = A00;
                int length = str.length();
                str.getChars(0, length, cArr, i2);
                return i2 + length;
            }
            cArr[i2] = '-';
            i = -i;
            i2++;
        }
        if (i < 1000000) {
            if (i < 1000) {
                if (i >= 10) {
                    return A02(i, cArr, i2);
                }
                cArr[i2] = (char) (i + 48);
                return i2 + 1;
            }
            int iA00 = A00(i);
            i3 = i - (iA00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            iA02 = A02(iA00, cArr, i2);
            iArr = A02;
        } else {
            if (i >= 1000000000) {
                int i4 = i - 1000000000;
                int i5 = i2 + 1;
                char c = '1';
                if (i4 >= 1000000000) {
                    i4 -= 1000000000;
                    c = '2';
                }
                cArr[i2] = c;
                return A03(i4, cArr, i5);
            }
            int iA002 = A00(i);
            i3 = i - (iA002 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            int iA003 = A00(iA002);
            int i6 = iA002 - (iA003 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            int iA022 = A02(iA003, cArr, i2);
            iArr = A02;
            int i7 = iArr[i6];
            int i8 = iA022 + 1;
            cArr[iA022] = (char) (i7 >> 16);
            int i9 = i8 + 1;
            cArr[i8] = (char) ((i7 >> 8) & StringTreeSet.OFFSET_BASE_ENCODING);
            iA02 = i9 + 1;
            cArr[i9] = (char) (i7 & StringTreeSet.OFFSET_BASE_ENCODING);
        }
        int i10 = iArr[i3];
        int i11 = iA02 + 1;
        cArr[iA02] = (char) (i10 >> 16);
        int i12 = i11 + 1;
        cArr[i11] = (char) ((i10 >> 8) & StringTreeSet.OFFSET_BASE_ENCODING);
        int i13 = i12 + 1;
        cArr[i12] = (char) (i10 & StringTreeSet.OFFSET_BASE_ENCODING);
        return i13;
    }

    public static int A02(int i, char[] cArr, int i2) {
        int i3 = A02[i];
        if (i > 9) {
            if (i > 99) {
                cArr[i2] = (char) (i3 >> 16);
                i2++;
            }
            cArr[i2] = (char) ((i3 >> 8) & StringTreeSet.OFFSET_BASE_ENCODING);
            i2++;
        }
        int i4 = i2 + 1;
        cArr[i2] = (char) (i3 & StringTreeSet.OFFSET_BASE_ENCODING);
        return i4;
    }

    public static int A03(int i, char[] cArr, int i2) {
        int iA00 = A00(i);
        int i3 = i - (iA00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        int iA002 = A00(iA00);
        int[] iArr = A02;
        int i4 = iArr[iA002];
        int i5 = i2 + 1;
        cArr[i2] = (char) (i4 >> 16);
        int i6 = i5 + 1;
        cArr[i5] = (char) ((i4 >> 8) & StringTreeSet.OFFSET_BASE_ENCODING);
        int i7 = i6 + 1;
        cArr[i6] = (char) (i4 & StringTreeSet.OFFSET_BASE_ENCODING);
        int i8 = iArr[iA00 - (iA002 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)];
        int i9 = i7 + 1;
        cArr[i7] = (char) (i8 >> 16);
        int i10 = i9 + 1;
        cArr[i9] = (char) ((i8 >> 8) & StringTreeSet.OFFSET_BASE_ENCODING);
        int i11 = i10 + 1;
        cArr[i10] = (char) (i8 & StringTreeSet.OFFSET_BASE_ENCODING);
        int i12 = iArr[i3];
        int i13 = i11 + 1;
        cArr[i11] = (char) (i12 >> 16);
        int i14 = i13 + 1;
        cArr[i13] = (char) ((i12 >> 8) & StringTreeSet.OFFSET_BASE_ENCODING);
        int i15 = i14 + 1;
        cArr[i14] = (char) (i12 & StringTreeSet.OFFSET_BASE_ENCODING);
        return i15;
    }

    public static int A04(byte[] bArr, int i, int i2) {
        if (i < 0) {
            if (i == Integer.MIN_VALUE) {
                String str = A00;
                int length = str.length();
                int i3 = 0;
                while (i3 < length) {
                    bArr[i2] = (byte) str.charAt(i3);
                    i3++;
                    i2++;
                }
                return i2;
            }
            bArr[i2] = 45;
            i = -i;
            i2++;
        }
        if (i < 1000000) {
            if (i >= 1000) {
                int iA00 = A00(i);
                return A08(bArr, A02, i - (iA00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), A05(bArr, iA00, i2));
            }
            if (i >= 10) {
                return A05(bArr, i, i2);
            }
            int i4 = i2 + 1;
            bArr[i2] = (byte) (i + 48);
            return i4;
        }
        if (i < 1000000000) {
            int iA002 = A00(i);
            int i5 = i - (iA002 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            int iA003 = A00(iA002);
            int i6 = iA002 - (iA003 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            int iA05 = A05(bArr, iA003, i2);
            int[] iArr = A02;
            return A08(bArr, iArr, i5, A08(bArr, iArr, i6, iA05));
        }
        int i7 = i - 1000000000;
        int i8 = i2 + 1;
        byte b = 49;
        if (i7 >= 1000000000) {
            i7 -= 1000000000;
            b = 50;
        }
        bArr[i2] = b;
        return A06(bArr, i7, i8);
    }

    public static int A05(byte[] bArr, int i, int i2) {
        int i3 = A02[i];
        if (i > 9) {
            if (i > 99) {
                bArr[i2] = (byte) (i3 >> 16);
                i2++;
            }
            bArr[i2] = (byte) (i3 >> 8);
            i2++;
        }
        int i4 = i2 + 1;
        bArr[i2] = (byte) i3;
        return i4;
    }

    public static int A06(byte[] bArr, int i, int i2) {
        int iA00 = A00(i);
        int i3 = i - (iA00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        int iA002 = A00(iA00);
        int i4 = iA00 - (iA002 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        int[] iArr = A02;
        return A08(bArr, iArr, i3, A08(bArr, iArr, i4, A08(bArr, iArr, iA002, i2)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r10 <= 2147483647L) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A07(byte[] bArr, int i, long j) {
        int iA06;
        if (j < 0) {
            if (j <= -2147483648L) {
                if (j == Long.MIN_VALUE) {
                    String str = A01;
                    int length = str.length();
                    int i2 = 0;
                    while (i2 < length) {
                        bArr[i] = (byte) str.charAt(i2);
                        i2++;
                        i++;
                    }
                    return i;
                }
                bArr[i] = 45;
                j = -j;
                i++;
                long j2 = j / 1000000000;
                long j3 = j - (j2 * 1000000000);
                if (j2 < 1000000000) {
                    int i3 = (int) j2;
                    if (i3 >= 1000000) {
                        int iA00 = A00(i3);
                        int i4 = i3 - (iA00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        int iA002 = A00(iA00);
                        int i5 = iA00 - (iA002 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        int iA05 = A05(bArr, iA002, i);
                        int[] iArr = A02;
                        iA06 = A08(bArr, iArr, i4, A08(bArr, iArr, i5, iA05));
                    } else if (i3 < 1000) {
                        iA06 = A05(bArr, i3, i);
                    } else {
                        int iA003 = A00(i3);
                        int i6 = i3 - (iA003 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        int[] iArr2 = A02;
                        int i7 = iArr2[iA003];
                        if (iA003 > 9) {
                            if (iA003 > 99) {
                                bArr[i] = (byte) (i7 >> 16);
                                i++;
                            }
                            bArr[i] = (byte) (i7 >> 8);
                            i++;
                        }
                        bArr[i] = (byte) i7;
                        iA06 = A08(bArr, iArr2, i6, i + 1);
                    }
                } else {
                    long j4 = j2 / 1000000000;
                    iA06 = A06(bArr, (int) (j2 - (1000000000 * j4)), A05(bArr, (int) j4, i));
                }
                return A06(bArr, (int) j3, iA06);
            }
            return A04(bArr, (int) j, i);
        }
    }

    public static int A08(byte[] bArr, int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        int i4 = i2 + 1;
        bArr[i2] = (byte) (i3 >> 16);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i3 >> 8);
        int i6 = i5 + 1;
        bArr[i5] = (byte) i3;
        return i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        if (r10 <= 2147483647L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A09(char[] cArr, int i, long j) {
        int iA03;
        if (j < 0) {
            if (j <= -2147483648L) {
                if (j == Long.MIN_VALUE) {
                    String str = A01;
                    int length = str.length();
                    str.getChars(0, length, cArr, i);
                    return i + length;
                }
                cArr[i] = '-';
                j = -j;
                i++;
                long j2 = j / 1000000000;
                long j3 = j - (j2 * 1000000000);
                if (j2 < 1000000000) {
                    int i2 = (int) j2;
                    if (i2 >= 1000000) {
                        int iA00 = A00(i2);
                        int i3 = i2 - (iA00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        int iA002 = A00(iA00);
                        int i4 = iA00 - (iA002 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        int iA02 = A02(iA002, cArr, i);
                        int[] iArr = A02;
                        int i5 = iArr[i4];
                        int i6 = iA02 + 1;
                        cArr[iA02] = (char) (i5 >> 16);
                        int i7 = i6 + 1;
                        cArr[i6] = (char) ((i5 >> 8) & StringTreeSet.OFFSET_BASE_ENCODING);
                        int i8 = i7 + 1;
                        cArr[i7] = (char) (i5 & StringTreeSet.OFFSET_BASE_ENCODING);
                        int i9 = iArr[i3];
                        int i10 = i8 + 1;
                        cArr[i8] = (char) (i9 >> 16);
                        int i11 = i10 + 1;
                        cArr[i10] = (char) ((i9 >> 8) & StringTreeSet.OFFSET_BASE_ENCODING);
                        iA03 = i11 + 1;
                        cArr[i11] = (char) (i9 & StringTreeSet.OFFSET_BASE_ENCODING);
                    } else if (i2 < 1000) {
                        iA03 = A02(i2, cArr, i);
                    } else {
                        int iA003 = A00(i2);
                        int i12 = i2 - (iA003 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        int[] iArr2 = A02;
                        int i13 = iArr2[iA003];
                        if (iA003 > 9) {
                            if (iA003 > 99) {
                                cArr[i] = (char) (i13 >> 16);
                                i++;
                            }
                            cArr[i] = (char) ((i13 >> 8) & StringTreeSet.OFFSET_BASE_ENCODING);
                            i++;
                        }
                        int i14 = i + 1;
                        cArr[i] = (char) (i13 & StringTreeSet.OFFSET_BASE_ENCODING);
                        int i15 = iArr2[i12];
                        int i16 = i14 + 1;
                        cArr[i14] = (char) (i15 >> 16);
                        int i17 = i16 + 1;
                        cArr[i16] = (char) ((i15 >> 8) & StringTreeSet.OFFSET_BASE_ENCODING);
                        iA03 = i17 + 1;
                        cArr[i17] = (char) (i15 & StringTreeSet.OFFSET_BASE_ENCODING);
                    }
                } else {
                    long j4 = j2 / 1000000000;
                    iA03 = A03((int) (j2 - (1000000000 * j4)), cArr, A02((int) j4, cArr, i));
                }
                return A03((int) j3, cArr, iA03);
            }
            return A01((int) j, cArr, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A0A(double d, boolean z) {
        if (!z) {
            return Double.toString(d);
        }
        C92594Va c92594Va = new C92594Va();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        long j = 4503599627370495L & jDoubleToRawLongBits;
        int i = ((int) (jDoubleToRawLongBits >>> 52)) & 2047;
        if (i >= 2047) {
            return j != 0 ? "NaN" : jDoubleToRawLongBits > 0 ? "Infinity" : "-Infinity";
        }
        c92594Va.A00 = -1;
        if (jDoubleToRawLongBits < 0) {
            C92594Va.A01(c92594Va, 45);
        }
        if (i != 0) {
            int i2 = 1075 - i;
            long j2 = j | 4503599627370496L;
            if (i2 <= 0 || i2 >= 53) {
                C92594Va.A05(c92594Va, -i2, 0, j2);
            } else {
                long j3 = j2 >> i2;
                if ((j3 << i2) == j2) {
                    C92594Va.A06(c92594Va, 0, j3);
                }
            }
        } else {
            if (j == 0) {
                return jDoubleToRawLongBits == 0 ? "0.0" : "-0.0";
            }
            if (j < 3) {
                C92594Va.A05(c92594Va, -1074, -1, j * 10);
            } else {
                C92594Va.A05(c92594Va, -1074, 0, j);
            }
        }
        return new String(c92594Va.A01, 0, 0, c92594Va.A00 + 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A0B(float f, boolean z) {
        if (!z) {
            return Float.toString(f);
        }
        C4VZ c4vz = new C4VZ();
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        int i = 8388607 & iFloatToRawIntBits;
        int i2 = (iFloatToRawIntBits >>> 23) & 255;
        if (i2 >= 255) {
            return i != 0 ? "NaN" : iFloatToRawIntBits > 0 ? "Infinity" : "-Infinity";
        }
        c4vz.A00 = -1;
        if (iFloatToRawIntBits < 0) {
            C4VZ.A00(c4vz, 45);
        }
        if (i2 != 0) {
            int i3 = 150 - i2;
            int i4 = i | DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
            if (i3 <= 0 || i3 >= 24) {
                C4VZ.A03(c4vz, -i3, i4, 0);
            } else {
                int i5 = i4 >> i3;
                if ((i5 << i3) == i4) {
                    C4VZ.A02(c4vz, i5, 0);
                }
            }
        } else {
            if (i == 0) {
                return iFloatToRawIntBits == 0 ? "0.0" : "-0.0";
            }
            if (i < 8) {
                C4VZ.A03(c4vz, -149, i * 10, -1);
            } else {
                C4VZ.A03(c4vz, -149, i, 0);
            }
        }
        return new String(c4vz.A01, 0, 0, c4vz.A00 + 1);
    }

    public static String A0C(int i) {
        String[] strArr = A03;
        if (i < 11) {
            if (i >= 0) {
                return strArr[i];
            }
            int i2 = (-i) - 1;
            String[] strArr2 = A04;
            if (i2 < 10) {
                return strArr2[i2];
            }
        }
        return Integer.toString(i);
    }
}
