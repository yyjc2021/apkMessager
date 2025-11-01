package p000X;

import android.util.Log;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import redex.C$StoreFenceHelper;

/* renamed from: X.QlB */
/* loaded from: classes10.dex */
public final class C53994QlB {
    public int A00;
    public int A01;
    public long A02 = -1;
    public byte[] A03;

    public C53994QlB(byte[] bArr, int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        this.A03 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C53994QlB A00(ByteOrder byteOrder, int[] iArr) {
        int i = C54098Qox.A0j[3];
        int length = iArr.length;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i * length]);
        byteBufferWrap.order(byteOrder);
        for (int i2 : iArr) {
            byteBufferWrap.putShort((short) i2);
        }
        return new C53994QlB(byteBufferWrap.array(), 3, length);
    }

    public static C53994QlB A01(ByteOrder byteOrder, long[] jArr) {
        int i = C54098Qox.A0j[4];
        int length = jArr.length;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i * length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new C53994QlB(byteBufferWrap.array(), 4, length);
    }

    public static C53994QlB A02(ByteOrder byteOrder, QN7[] qn7Arr) {
        int i = C54098Qox.A0j[5];
        int length = qn7Arr.length;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i * length]);
        byteBufferWrap.order(byteOrder);
        for (QN7 qn7 : qn7Arr) {
            byteBufferWrap.putInt((int) qn7.A01);
            byteBufferWrap.putInt((int) qn7.A00);
        }
        return new C53994QlB(byteBufferWrap.array(), 5, length);
    }

    public int A03(ByteOrder byteOrder) throws Throwable {
        Object objA04 = A04(byteOrder);
        if (objA04 == null) {
            throw AbstractC50863Ofy.A0k("NULL can't be converted to a integer value");
        }
        if (objA04 instanceof String) {
            return Integer.parseInt((String) objA04);
        }
        if (objA04 instanceof long[]) {
            long[] jArr = (long[]) objA04;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw AbstractC50863Ofy.A0k("There are more than one component");
        }
        if (!(objA04 instanceof int[])) {
            throw AbstractC50863Ofy.A0k("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objA04;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw AbstractC50863Ofy.A0k("There are more than one component");
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x017e: MOVE (r12 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:278:0x017e */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0181 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A04(ByteOrder byteOrder) throws Throwable {
        PdD pdD;
        InputStream inputStream;
        byte[] bArr;
        String string;
        double[] dArr;
        byte b;
        InputStream inputStream2 = null;
        try {
            try {
                bArr = this.A03;
                pdD = new PdD(bArr);
            } catch (IOException e) {
                e = e;
                pdD = null;
            } catch (Throwable th) {
                th = th;
                if (inputStream2 != null) {
                }
                throw th;
            }
            try {
                pdD.A02 = byteOrder;
                int i = 0;
                switch (this.A00) {
                    case 1:
                    case 6:
                        if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                            string = new String(bArr, C54098Qox.A0L);
                            try {
                                pdD.close();
                                return string;
                            } catch (IOException e2) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                return string;
                            }
                        }
                        String str = new String(new char[]{(char) (b + 48)});
                        try {
                            pdD.close();
                            return str;
                        } catch (IOException e3) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                            return str;
                        }
                    case 2:
                    case 7:
                        int i2 = this.A01;
                        byte[] bArr2 = C54098Qox.A0M;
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
                                pdD.close();
                                return string;
                            }
                            char c = '?';
                            if (b2 >= 32) {
                                c = (char) b2;
                            }
                            sbA0k.append(c);
                            i++;
                        }
                        string = sbA0k.toString();
                        pdD.close();
                        return string;
                    case 3:
                        int i4 = this.A01;
                        int[] iArr = new int[i4];
                        while (i < i4) {
                            iArr[i] = pdD.readUnsignedShort();
                            i++;
                        }
                        try {
                            pdD.close();
                            return iArr;
                        } catch (IOException e4) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                            return iArr;
                        }
                    case 4:
                        int i5 = this.A01;
                        long[] jArr = new long[i5];
                        while (i < i5) {
                            jArr[i] = pdD.readInt() & KeyPairVersion.UINT32MAX;
                            i++;
                        }
                        try {
                            pdD.close();
                            return jArr;
                        } catch (IOException e5) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                            return jArr;
                        }
                    case 5:
                        int i6 = this.A01;
                        QN7[] qn7Arr = new QN7[i6];
                        while (i < i6) {
                            qn7Arr[i] = new QN7(pdD.readInt() & KeyPairVersion.UINT32MAX, pdD.readInt() & KeyPairVersion.UINT32MAX);
                            i++;
                        }
                        try {
                            pdD.close();
                            return qn7Arr;
                        } catch (IOException e6) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                            return qn7Arr;
                        }
                    case 8:
                        int i7 = this.A01;
                        int[] iArr2 = new int[i7];
                        while (i < i7) {
                            iArr2[i] = pdD.readShort();
                            i++;
                        }
                        try {
                            pdD.close();
                            return iArr2;
                        } catch (IOException e7) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                            return iArr2;
                        }
                    case 9:
                        int i8 = this.A01;
                        int[] iArr3 = new int[i8];
                        while (i < i8) {
                            iArr3[i] = pdD.readInt();
                            i++;
                        }
                        try {
                            pdD.close();
                            return iArr3;
                        } catch (IOException e8) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                            return iArr3;
                        }
                    case 10:
                        int i9 = this.A01;
                        QN7[] qn7Arr2 = new QN7[i9];
                        while (i < i9) {
                            qn7Arr2[i] = new QN7(pdD.readInt(), pdD.readInt());
                            i++;
                        }
                        try {
                            pdD.close();
                            return qn7Arr2;
                        } catch (IOException e9) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                            return qn7Arr2;
                        }
                    case 11:
                        int i10 = this.A01;
                        dArr = new double[i10];
                        while (i < i10) {
                            dArr[i] = pdD.readFloat();
                            i++;
                        }
                        try {
                            pdD.close();
                            return dArr;
                        } catch (IOException e10) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                            return dArr;
                        }
                    case 12:
                        int i11 = this.A01;
                        dArr = new double[i11];
                        while (i < i11) {
                            dArr[i] = pdD.readDouble();
                            i++;
                        }
                        pdD.close();
                        return dArr;
                    default:
                        try {
                            pdD.close();
                            return null;
                        } catch (IOException e11) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                            return null;
                        }
                }
            } catch (IOException e12) {
                e = e12;
                Log.w("ExifInterface", "IOException occurred during reading a value", e);
                if (pdD == null) {
                    return null;
                }
                try {
                    pdD.close();
                    return null;
                } catch (IOException e13) {
                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                    return null;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream2 = inputStream;
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                    throw th;
                } catch (IOException e14) {
                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                    throw th;
                }
            }
            throw th;
        }
    }

    public String A05(ByteOrder byteOrder) throws Throwable {
        Object objA04 = A04(byteOrder);
        if (objA04 == null) {
            return null;
        }
        if (objA04 instanceof String) {
            return (String) objA04;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        if (objA04 instanceof long[]) {
            long[] jArr = (long[]) objA04;
            while (true) {
                int length = jArr.length;
                if (i >= length) {
                    break;
                }
                sbA0k.append(jArr[i]);
                if (i + 1 != length) {
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
                i++;
            }
        } else if (objA04 instanceof int[]) {
            int[] iArr = (int[]) objA04;
            while (true) {
                int length2 = iArr.length;
                if (i >= length2) {
                    break;
                }
                sbA0k.append(iArr[i]);
                if (i + 1 != length2) {
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
                i++;
            }
        } else if (objA04 instanceof double[]) {
            double[] dArr = (double[]) objA04;
            while (true) {
                int length3 = dArr.length;
                if (i >= length3) {
                    break;
                }
                sbA0k.append(dArr[i]);
                if (i + 1 != length3) {
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
                i++;
            }
        } else {
            if (!(objA04 instanceof QN7[])) {
                return null;
            }
            QN7[] qn7Arr = (QN7[]) objA04;
            while (true) {
                int length4 = qn7Arr.length;
                if (i >= length4) {
                    break;
                }
                QN7 qn7 = qn7Arr[i];
                sbA0k.append(qn7.A01);
                sbA0k.append('/');
                sbA0k.append(qn7.A00);
                if (i + 1 != length4) {
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
                i++;
            }
        }
        return sbA0k.toString();
    }

    public String toString() {
        return AbstractC10760Rg.A0J(this.A03.length, "(", C54098Qox.A0k[this.A00], ", data length:", ")");
    }
}
