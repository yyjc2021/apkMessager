package p000X;

import android.util.Log;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QYa {
    public int A00;
    public int A01;
    public byte[] A02;

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x025f: MOVE (r21 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:148:0x025f */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0263 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(QYa qYa, ByteOrder byteOrder) {
        RJV rjv;
        AutoCloseable autoCloseable;
        byte[] bArr;
        String string;
        long j;
        long j2;
        byte b;
        AutoCloseable autoCloseable2 = null;
        try {
            try {
                bArr = qYa.A02;
                rjv = new RJV(new ByteArrayInputStream(bArr));
            } catch (IOException e) {
                e = e;
                rjv = null;
            } catch (Throwable th) {
                th = th;
                if (autoCloseable2 != null) {
                }
                throw th;
            }
            try {
                rjv.A02 = byteOrder;
                int i = 0;
                switch (qYa.A00) {
                    case 1:
                    case 6:
                        if (bArr.length == 1 && (b = bArr[0]) >= 0 && b <= 1) {
                            String str = new String(new char[]{(char) (b + 48)});
                            try {
                                rjv.close();
                                return str;
                            } catch (IOException e2) {
                                A01(e2);
                                return str;
                            }
                        }
                        string = new String(bArr, QZX.A03);
                        break;
                    case 2:
                    case 7:
                        int i2 = qYa.A01;
                        byte[] bArr2 = QZX.A04;
                        if (i2 >= 8) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= 8) {
                                    i = 8;
                                } else if (bArr[i3] == bArr2[i3]) {
                                    i3++;
                                }
                            }
                        }
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        while (i < i2) {
                            byte b2 = bArr[i];
                            if (b2 == 0) {
                                string = sbA0k.toString();
                                break;
                            } else {
                                char c = '?';
                                if (b2 >= 32) {
                                    c = (char) b2;
                                }
                                sbA0k.append(c);
                                i++;
                            }
                        }
                        string = sbA0k.toString();
                    case 3:
                        int i4 = qYa.A01;
                        int[] iArr = new int[i4];
                        while (i < i4) {
                            iArr[i] = rjv.A02();
                            i++;
                        }
                        try {
                            rjv.close();
                            return iArr;
                        } catch (IOException e3) {
                            A01(e3);
                            return iArr;
                        }
                    case 4:
                        int i5 = qYa.A01;
                        long[] jArr = new long[i5];
                        while (i < i5) {
                            jArr[i] = rjv.A01() & KeyPairVersion.UINT32MAX;
                            i++;
                        }
                        try {
                            rjv.close();
                            return jArr;
                        } catch (IOException e4) {
                            A01(e4);
                            return jArr;
                        }
                    case 5:
                        int i6 = qYa.A01;
                        C52753Pso[] c52753PsoArr = new C52753Pso[i6];
                        while (i < i6) {
                            long jA01 = rjv.A01() & KeyPairVersion.UINT32MAX;
                            long jA012 = rjv.A01() & KeyPairVersion.UINT32MAX;
                            C52753Pso c52753Pso = new C52753Pso();
                            if (jA012 == 0) {
                                c52753Pso.A00 = 1L;
                            } else {
                                c52753Pso.A01 = jA01;
                                c52753Pso.A00 = jA012;
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c52753PsoArr[i] = c52753Pso;
                            i++;
                        }
                        try {
                            rjv.close();
                            return c52753PsoArr;
                        } catch (IOException e5) {
                            A01(e5);
                            return c52753PsoArr;
                        }
                    case 8:
                        int i7 = qYa.A01;
                        int[] iArr2 = new int[i7];
                        while (i < i7) {
                            iArr2[i] = rjv.A04();
                            i++;
                        }
                        try {
                            rjv.close();
                            return iArr2;
                        } catch (IOException e6) {
                            A01(e6);
                            return iArr2;
                        }
                    case 9:
                        int i8 = qYa.A01;
                        int[] iArr3 = new int[i8];
                        while (i < i8) {
                            iArr3[i] = rjv.A01();
                            i++;
                        }
                        try {
                            rjv.close();
                            return iArr3;
                        } catch (IOException e7) {
                            A01(e7);
                            return iArr3;
                        }
                    case 10:
                        int i9 = qYa.A01;
                        C52753Pso[] c52753PsoArr2 = new C52753Pso[i9];
                        while (i < i9) {
                            long jA013 = rjv.A01();
                            long jA014 = rjv.A01();
                            C52753Pso c52753Pso2 = new C52753Pso();
                            if (jA014 == 0) {
                                c52753Pso2.A00 = 1L;
                            } else {
                                c52753Pso2.A01 = jA013;
                                c52753Pso2.A00 = jA014;
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c52753PsoArr2[i] = c52753Pso2;
                            i++;
                        }
                        try {
                            rjv.close();
                            return c52753PsoArr2;
                        } catch (IOException e8) {
                            A01(e8);
                            return c52753PsoArr2;
                        }
                    case 11:
                        int i10 = qYa.A01;
                        double[] dArr = new double[i10];
                        while (i < i10) {
                            dArr[i] = Float.intBitsToFloat(rjv.A01());
                            i++;
                        }
                        try {
                            rjv.close();
                            return dArr;
                        } catch (IOException e9) {
                            A01(e9);
                            return dArr;
                        }
                    case 12:
                        int i11 = qYa.A01;
                        double[] dArr2 = new double[i11];
                        while (i < i11) {
                            int i12 = rjv.A00 + 8;
                            rjv.A00 = i12;
                            if (i12 > rjv.A03) {
                                throw AbstractC50863Ofy.A0c();
                            }
                            DataInputStream dataInputStream = rjv.A01;
                            int i13 = dataInputStream.read();
                            int i14 = dataInputStream.read();
                            int i15 = dataInputStream.read();
                            int i16 = dataInputStream.read();
                            int i17 = dataInputStream.read();
                            int i18 = dataInputStream.read();
                            int i19 = dataInputStream.read();
                            int i20 = dataInputStream.read();
                            if ((i13 | i14 | i15 | i16 | i17 | i18 | i19 | i20) < 0) {
                                throw AbstractC50863Ofy.A0c();
                            }
                            ByteOrder byteOrder2 = rjv.A02;
                            if (byteOrder2 == RJV.A05) {
                                j = (i20 << 56) + (i19 << 48) + (i18 << 40) + (i17 << 32) + (i16 << 24) + (i15 << 16) + (i14 << 8);
                                j2 = i13;
                            } else {
                                if (byteOrder2 != RJV.A04) {
                                    throw AbstractC50865Og0.A0e(byteOrder2, "Invalid byte order: ", AnonymousClass001.A0k());
                                }
                                j = (i13 << 56) + (i14 << 48) + (i15 << 40) + (i16 << 32) + (i17 << 24) + (i18 << 16) + (i19 << 8);
                                j2 = i20;
                            }
                            dArr2[i] = Double.longBitsToDouble(j + j2);
                            i++;
                        }
                        try {
                            rjv.close();
                            return dArr2;
                        } catch (IOException e10) {
                            A01(e10);
                            return dArr2;
                        }
                    default:
                        try {
                            rjv.close();
                            return null;
                        } catch (IOException e11) {
                            A01(e11);
                            return null;
                        }
                }
                try {
                    rjv.close();
                    return string;
                } catch (IOException e12) {
                    Log.e("ExifReader", "IOException occurred while closing InputStream", e12);
                    return string;
                }
            } catch (IOException e13) {
                e = e13;
                Charset charset = QZX.A03;
                Log.w("ExifReader", "IOException occurred during reading a value", e);
                if (rjv == null) {
                    return null;
                }
                try {
                    rjv.close();
                    return null;
                } catch (IOException e14) {
                    Log.e("ExifReader", "IOException occurred while closing InputStream", e14);
                    return null;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            autoCloseable2 = autoCloseable;
            if (autoCloseable2 != null) {
                try {
                    autoCloseable2.close();
                    throw th;
                } catch (IOException e15) {
                    A01(e15);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static void A01(Throwable th) {
        Charset charset = QZX.A03;
        Log.e("ExifReader", "IOException occurred while closing InputStream", th);
    }

    public String toString() {
        return AbstractC10760Rg.A0J(this.A02.length, "(", QZX.A08[this.A00], ", data length:", ")");
    }
}
