package p000X;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NP5 {
    public static final Charset A00 = Charset.forName("UTF-8");

    public static int A00(ByteBuffer byteBuffer, int i, int i2) {
        short s;
        int i3 = i - byteBuffer.getInt(i);
        int i4 = (i2 * 2) + 4;
        if (i4 >= byteBuffer.getShort(i3) || (s = byteBuffer.getShort(i3 + i4)) == 0) {
            return 0;
        }
        return s + i;
    }

    public static Object A01(OWF owf, ByteBuffer byteBuffer, int i, int i2) {
        int iA00 = A00(byteBuffer, i, i2);
        int i3 = iA00 != 0 ? iA00 + byteBuffer.getInt(iA00) : 0;
        if (i3 == 0) {
            return null;
        }
        try {
            return owf.BTe(byteBuffer, i3);
        } catch (IllegalAccessException e) {
            throw C18N.A0r("Access to constructor denied", e);
        } catch (InstantiationException e2) {
            throw C18N.A0r("Not able to create object", e2);
        }
    }

    public static String A02(ByteBuffer byteBuffer, int i) {
        int i2 = byteBuffer.getInt(i);
        if (byteBuffer.hasArray()) {
            return new String(byteBuffer.array(), byteBuffer.arrayOffset() + i + 4, i2, A00);
        }
        byte[] bArr = new byte[i2];
        synchronized (byteBuffer) {
            int iPosition = byteBuffer.position();
            byteBuffer.position(i + 4);
            byteBuffer.get(bArr);
            byteBuffer.position(iPosition);
        }
        return new String(bArr, 0, i2, A00);
    }

    public static String A03(ByteBuffer byteBuffer, int i, int i2) {
        int i3;
        int iA00 = A00(byteBuffer, i, i2);
        if (iA00 == 0 || (i3 = iA00 + byteBuffer.getInt(iA00)) == 0) {
            return null;
        }
        return A02(byteBuffer, i3);
    }

    public static List A04(OWF owf, ByteBuffer byteBuffer, int i, int i2) {
        try {
            int iA00 = A00(byteBuffer, i, i2);
            int i3 = iA00 != 0 ? iA00 + byteBuffer.getInt(iA00) : 0;
            if (i3 == 0) {
                return null;
            }
            int i4 = byteBuffer.getInt(i3);
            if (i4 < 0) {
                throw new IndexOutOfBoundsException(Integer.toString(i4));
            }
            int i5 = i3 + 4;
            List list = (List) ArrayList.class.newInstance();
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = (i6 * 4) + i5;
                int i8 = byteBuffer.getInt(i7);
                if (i8 == 0) {
                    list.add(null);
                } else {
                    list.add(owf.BTe(byteBuffer, i7 + i8));
                }
            }
            return list;
        } catch (IllegalAccessException e) {
            throw C18N.A0r("Access to constructor denied", e);
        } catch (InstantiationException e2) {
            throw C18N.A0r("Not able to create object", e2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:?, code lost:
    
        throw new java.util.NoSuchElementException("Out of bound for iteration");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map A05(ByteBuffer byteBuffer, int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        int i4;
        ByteBuffer byteBuffer2 = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        ByteBuffer byteBuffer3 = null;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int iA00 = A00(byteBuffer, i, i2);
        int i11 = iA00 != 0 ? iA00 + byteBuffer.getInt(iA00) : 0;
        if (i11 == 0) {
            return null;
        }
        int iA002 = A00(byteBuffer, i11, 0);
        if (iA002 == 0 || (i4 = iA002 + byteBuffer.getInt(iA002)) == 0) {
            z = false;
        } else {
            i10 = i4 + 4;
            i9 = byteBuffer.getInt(i4);
            if (i9 < 0) {
                throw new IndexOutOfBoundsException(Integer.toString(i9));
            }
            z = true;
            byteBuffer3 = byteBuffer;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        int iA003 = A00(byteBuffer, i11, 1);
        if (iA003 == 0 || (i3 = iA003 + byteBuffer.getInt(iA003)) == 0) {
            z2 = false;
        } else {
            i7 = i3 + 4;
            i6 = byteBuffer.getInt(i3);
            if (i6 < 0) {
                throw new IndexOutOfBoundsException(Integer.toString(i6));
            }
            z2 = true;
            byteBuffer2 = byteBuffer;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (!z || !z2) {
            try {
                return (Map) HashMap.class.newInstance();
            } catch (IllegalAccessException e) {
                throw C18N.A0r("Access to constructor denied", e);
            } catch (InstantiationException e2) {
                throw C18N.A0r("Not able to create object", e2);
            }
        }
        try {
            Map map = (Map) HashMap.class.newInstance();
            while (true) {
                int i12 = i8;
                if (!(i8 < i9)) {
                    return map;
                }
                int i13 = i5;
                if (!(i5 < i6)) {
                    return map;
                }
                if (i8 < 0 || i8 >= i9) {
                    break;
                }
                i8++;
                int i14 = i10 + (i12 * 4);
                int i15 = byteBuffer3.getInt(i14);
                String strA02 = i15 == 0 ? null : A02(byteBuffer3, i14 + i15);
                if (i5 < 0 || i5 >= i6) {
                    break;
                }
                i5++;
                int i16 = i7 + (i13 * 4);
                int i17 = byteBuffer2.getInt(i16);
                map.put(strA02, i17 == 0 ? null : A02(byteBuffer2, i16 + i17));
            }
            throw new NoSuchElementException("Out of bound for iteration");
        } catch (IllegalAccessException e3) {
            throw C18N.A0r("Access to constructor denied", e3);
        } catch (InstantiationException e4) {
            throw C18N.A0r("Not able to create object", e4);
        }
    }
}
