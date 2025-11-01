package p000X;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: X.6Q8, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6Q8 {
    public static int A00(ByteBuffer byteBuffer, int i, int i2) {
        short s;
        int i3 = i - byteBuffer.getInt(i);
        int i4 = (i2 * 2) + 4;
        if (i4 >= byteBuffer.getShort(i3) || (s = byteBuffer.getShort(i3 + i4)) == 0) {
            return 0;
        }
        return s + i;
    }

    public static InterfaceC162237iP A01(Class cls, ByteBuffer byteBuffer, int i, int i2) {
        int i3;
        int iA00 = A00(byteBuffer, i, i2);
        if (iA00 == 0 || (i3 = iA00 + byteBuffer.getInt(iA00)) == 0) {
            return null;
        }
        InterfaceC162237iP interfaceC162237iP = (InterfaceC162237iP) cls.newInstance();
        interfaceC162237iP.AMd(i3, byteBuffer);
        return interfaceC162237iP;
    }

    public static String A02(ByteBuffer byteBuffer, int i) {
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

    public static String A03(ByteBuffer byteBuffer, int i, int i2) {
        int i3;
        int iA00 = A00(byteBuffer, i, i2);
        if (iA00 == 0 || (i3 = iA00 + byteBuffer.getInt(iA00)) == 0) {
            return null;
        }
        return A02(byteBuffer, i3);
    }

    public static byte[] A04(ByteBuffer byteBuffer, int i, int i2) {
        int iA00 = A00(byteBuffer, i, i2);
        if (iA00 == 0) {
            return null;
        }
        byte[] bArr = new byte[byteBuffer.getInt(byteBuffer.getInt(iA00) + iA00)];
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferSlice.position(iA00 + byteBuffer.getInt(iA00) + 4);
        byteBufferSlice.get(bArr);
        return bArr;
    }

    public static float[] A05(ByteBuffer byteBuffer, int i, int i2) {
        int iA00 = A00(byteBuffer, i, i2);
        if (iA00 == 0) {
            return null;
        }
        int i3 = byteBuffer.getInt(byteBuffer.getInt(iA00) + iA00);
        int i4 = iA00 + byteBuffer.getInt(iA00) + 4;
        float[] fArr = new float[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            fArr[i5] = byteBuffer.getFloat((i5 * 4) + i4);
        }
        return fArr;
    }

    public static InterfaceC162237iP[] A06(Class cls, ByteBuffer byteBuffer, int i, int i2) {
        int iA00 = A00(byteBuffer, i, i2);
        if (iA00 == 0) {
            return null;
        }
        int i3 = byteBuffer.getInt(byteBuffer.getInt(iA00) + iA00);
        int i4 = iA00 + byteBuffer.getInt(iA00) + 4;
        InterfaceC162237iP[] interfaceC162237iPArr = (InterfaceC162237iP[]) Array.newInstance((Class<?>) cls, i3);
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = (i5 * 4) + i4;
            int i7 = byteBuffer.getInt(i6);
            if (i7 != 0) {
                int i8 = i6 + i7;
                InterfaceC162237iP interfaceC162237iP = (InterfaceC162237iP) cls.newInstance();
                interfaceC162237iP.AMd(i8, byteBuffer);
                interfaceC162237iPArr[i5] = interfaceC162237iP;
            }
        }
        return interfaceC162237iPArr;
    }

    public static String[] A07(ByteBuffer byteBuffer, int i, int i2) {
        int iA00 = A00(byteBuffer, i, i2);
        if (iA00 == 0) {
            return null;
        }
        int i3 = byteBuffer.getInt(byteBuffer.getInt(iA00) + iA00);
        int i4 = iA00 + byteBuffer.getInt(iA00) + 4;
        String[] strArr = new String[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = (i5 * 4) + i4;
            int i7 = byteBuffer.getInt(i6);
            if (i7 != 0) {
                strArr[i5] = A02(byteBuffer, i6 + i7);
            }
        }
        return strArr;
    }
}
