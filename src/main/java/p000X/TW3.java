package p000X;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes11.dex */
public abstract class TW3 {
    public static byte A00(ByteBuffer byteBuffer, int i, int i2) {
        int iA02 = A02(byteBuffer, i, i2);
        if (iA02 != 0) {
            return byteBuffer.get(iA02);
        }
        return (byte) 0;
    }

    public static float A01(ByteBuffer byteBuffer, int i, int i2) {
        int iA02 = A02(byteBuffer, i, i2);
        if (iA02 != 0) {
            return byteBuffer.getFloat(iA02);
        }
        return 0.0f;
    }

    public static int A02(ByteBuffer byteBuffer, int i, int i2) {
        short s;
        int i3 = i - byteBuffer.getInt(i);
        int i4 = (i2 * 2) + 4;
        if (i4 >= byteBuffer.getShort(i3) || (s = byteBuffer.getShort(i3 + i4)) == 0) {
            return 0;
        }
        return s + i;
    }

    public static U86 A03(Class cls, ByteBuffer byteBuffer, int i, int i2) {
        int i3;
        int iA02 = A02(byteBuffer, i, i2);
        if (iA02 == 0 || (i3 = iA02 + byteBuffer.getInt(iA02)) == 0) {
            return null;
        }
        U86 u86 = (U86) cls.newInstance();
        u86.AMd(i3, byteBuffer);
        return u86;
    }

    public static U86 A04(Class cls, ByteBuffer byteBuffer, int i, int i2) {
        int iA02 = A02(byteBuffer, i, i2);
        if (iA02 == 0) {
            return null;
        }
        U86 u86 = (U86) cls.newInstance();
        u86.AMd(iA02, byteBuffer);
        return u86;
    }

    public static String A05(ByteBuffer byteBuffer, int i) {
        if (byteBuffer.hasArray()) {
            return new String(byteBuffer.array(), i + 4, byteBuffer.getInt(i), Charset.forName("UTF-8"));
        }
        int i2 = byteBuffer.getInt(i);
        byte[] bArr = new byte[i2];
        int iPosition = byteBuffer.position();
        byteBuffer.position(i + 4);
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return new String(bArr, 0, i2, Charset.forName("UTF-8"));
    }

    public static String A06(ByteBuffer byteBuffer, int i, int i2) {
        int i3;
        int iA02 = A02(byteBuffer, i, i2);
        if (iA02 == 0 || (i3 = iA02 + byteBuffer.getInt(iA02)) == 0) {
            return null;
        }
        return A05(byteBuffer, i3);
    }

    public static byte[] A07(ByteBuffer byteBuffer, int i, int i2) {
        int iA02 = A02(byteBuffer, i, i2);
        if (iA02 == 0) {
            return null;
        }
        byte[] bArr = new byte[byteBuffer.getInt(byteBuffer.getInt(iA02) + iA02)];
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferSlice.position(iA02 + byteBuffer.getInt(iA02) + 4);
        byteBufferSlice.get(bArr);
        return bArr;
    }

    public static float[] A08(ByteBuffer byteBuffer, int i, int i2) {
        int iA02 = A02(byteBuffer, i, i2);
        if (iA02 == 0) {
            return null;
        }
        int i3 = byteBuffer.getInt(byteBuffer.getInt(iA02) + iA02);
        int i4 = iA02 + byteBuffer.getInt(iA02) + 4;
        float[] fArr = new float[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            fArr[i5] = byteBuffer.getFloat((i5 * 4) + i4);
        }
        return fArr;
    }

    public static int[] A09(ByteBuffer byteBuffer, int i, int i2) {
        int iA02 = A02(byteBuffer, i, i2);
        if (iA02 == 0) {
            return null;
        }
        int i3 = byteBuffer.getInt(byteBuffer.getInt(iA02) + iA02);
        int i4 = iA02 + byteBuffer.getInt(iA02) + 4;
        int[] iArr = new int[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            iArr[i5] = byteBuffer.getInt((i5 * 4) + i4);
        }
        return iArr;
    }

    public static U86[] A0A(Class cls, ByteBuffer byteBuffer, int i, int i2) {
        int iA02 = A02(byteBuffer, i, i2);
        if (iA02 == 0) {
            return null;
        }
        int i3 = byteBuffer.getInt(byteBuffer.getInt(iA02) + iA02);
        int i4 = iA02 + byteBuffer.getInt(iA02) + 4;
        U86[] u86Arr = (U86[]) Array.newInstance((Class<?>) cls, i3);
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = (i5 * 4) + i4;
            int i7 = byteBuffer.getInt(i6);
            if (i7 != 0) {
                int i8 = i6 + i7;
                U86 u86 = (U86) cls.newInstance();
                u86.AMd(i8, byteBuffer);
                u86Arr[i5] = u86;
            }
        }
        return u86Arr;
    }

    public static U86[] A0B(Class cls, ByteBuffer byteBuffer, int i, int i2, int i3) {
        int iA02 = A02(byteBuffer, i, i2);
        if (iA02 == 0) {
            return null;
        }
        int i4 = byteBuffer.getInt(byteBuffer.getInt(iA02) + iA02);
        int i5 = iA02 + byteBuffer.getInt(iA02) + 4;
        U86[] u86Arr = (U86[]) Array.newInstance((Class<?>) cls, i4);
        for (int i6 = 0; i6 < i4; i6++) {
            U86 u86 = (U86) cls.newInstance();
            u86.AMd((i6 * i3) + i5, byteBuffer);
            u86Arr[i6] = u86;
        }
        return u86Arr;
    }
}
