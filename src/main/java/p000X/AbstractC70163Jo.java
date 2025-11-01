package p000X;

import com.google.common.collect.ImmutableMap;
import java.nio.ByteBuffer;

/* renamed from: X.3Jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC70163Jo {
    public static void A01(C55392dk c55392dk, ImmutableMap.Builder builder, int i, int i2) {
        String strA00 = C55242dV.A00(c55392dk, i);
        if (strA00 != null) {
            builder.put(Integer.valueOf(i2), strA00);
        }
    }

    public C94274b7 A02(int i, int i2) {
        C55222dT c55222dT;
        int iA08;
        int iA01;
        short s;
        short s2;
        short s3;
        short s4;
        short s5;
        short s6;
        if (this instanceof C1GP) {
            return null;
        }
        C55242dV c55242dV = (C55242dV) this;
        int i3 = i - c55242dV.A00;
        if (i3 < 0 || i3 >= c55242dV.A01 || (iA08 = (c55222dT = c55242dV.A06).A08(16)) == 0 || (iA01 = C18P.A01(c55222dT, iA08, i3)) == c55222dT.A00) {
            return null;
        }
        ByteBuffer byteBuffer = ((ECQ) c55222dT).A01;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        C55392dk c55392dk = new C55392dk();
        int iA09 = C18N.A09(byteBuffer, iA01);
        if (4 < byteBuffer.getShort(iA09) && (s6 = byteBuffer.getShort(iA09 + 4)) != 0) {
            C18Q.A0U(c55392dk, byteBuffer, s6, iA01);
            A01(c55392dk, builder, i2, 0);
        }
        C55392dk c55392dk2 = new C55392dk();
        int iA092 = C18N.A09(byteBuffer, iA01);
        if (6 < byteBuffer.getShort(iA092) && (s5 = byteBuffer.getShort(iA092 + 6)) != 0) {
            C18Q.A0U(c55392dk2, byteBuffer, s5, iA01);
            A01(c55392dk2, builder, i2, 1);
        }
        C55392dk c55392dk3 = new C55392dk();
        int iA093 = C18N.A09(byteBuffer, iA01);
        if (8 < byteBuffer.getShort(iA093) && (s4 = byteBuffer.getShort(iA093 + 8)) != 0) {
            C18Q.A0U(c55392dk3, byteBuffer, s4, iA01);
            A01(c55392dk3, builder, i2, 2);
        }
        C55392dk c55392dk4 = new C55392dk();
        int iA094 = C18N.A09(byteBuffer, iA01);
        if (10 < byteBuffer.getShort(iA094) && (s3 = byteBuffer.getShort(iA094 + 10)) != 0) {
            C18Q.A0U(c55392dk4, byteBuffer, s3, iA01);
            A01(c55392dk4, builder, i2, 3);
        }
        C55392dk c55392dk5 = new C55392dk();
        int iA095 = C18N.A09(byteBuffer, iA01);
        if (12 < byteBuffer.getShort(iA095) && (s2 = byteBuffer.getShort(iA095 + 12)) != 0) {
            C18Q.A0U(c55392dk5, byteBuffer, s2, iA01);
            A01(c55392dk5, builder, i2, 4);
        }
        C55392dk c55392dk6 = new C55392dk();
        int iA096 = C18N.A09(byteBuffer, iA01);
        if (14 < byteBuffer.getShort(iA096) && (s = byteBuffer.getShort(iA096 + 14)) != 0) {
            C18Q.A0U(c55392dk6, byteBuffer, s, iA01);
            A01(c55392dk6, builder, i2, 5);
        }
        return new C94274b7(builder.build());
    }

    public String A03(int i, int i2) {
        int iA01;
        C55242dV c55242dV = (C55242dV) this;
        int i3 = i - c55242dV.A04;
        if (i3 < 0 || i3 >= c55242dV.A05) {
            return null;
        }
        C55222dT c55222dT = c55242dV.A06;
        C55392dk c55392dk = new C55392dk();
        int iA08 = c55222dT.A08(10);
        if (iA08 == 0 || (iA01 = C18P.A01(c55222dT, iA08, i3)) == c55222dT.A02) {
            return null;
        }
        ByteBuffer byteBuffer = ((ECQ) c55222dT).A01;
        c55392dk.A00 = iA01;
        c55392dk.A01 = byteBuffer;
        return C55242dV.A00(c55392dk, i2);
    }

    public String[] A04(int i, int i2) {
        C55222dT c55222dT;
        int iA08;
        int iA01;
        int i3;
        int i4;
        short s;
        short s2;
        short s3;
        if (this instanceof C1GP) {
            return null;
        }
        C55242dV c55242dV = (C55242dV) this;
        int i5 = i - c55242dV.A02;
        if (i5 < 0 || i5 >= c55242dV.A03 || (iA08 = (c55222dT = c55242dV.A06).A08(22)) == 0 || (iA01 = C18P.A01(c55222dT, iA08, i5)) == c55222dT.A01) {
            return null;
        }
        ByteBuffer byteBuffer = ((ECQ) c55222dT).A01;
        int iA09 = C18N.A09(byteBuffer, iA01);
        if (4 >= byteBuffer.getShort(iA09) || (s3 = byteBuffer.getShort(iA09 + 4)) == 0) {
            i3 = 0;
        } else {
            int i6 = s3 + iA01;
            i3 = byteBuffer.getInt(i6 + byteBuffer.getInt(i6));
        }
        String[] strArr = new String[i3];
        int i7 = 0;
        while (true) {
            int iA092 = C18N.A09(byteBuffer, iA01);
            if (4 >= byteBuffer.getShort(iA092) || (s2 = byteBuffer.getShort(iA092 + 4)) == 0) {
                i4 = 0;
            } else {
                int i8 = s2 + iA01;
                i4 = byteBuffer.getInt(i8 + byteBuffer.getInt(i8));
            }
            if (i7 >= i4) {
                return strArr;
            }
            C55392dk c55392dk = new C55392dk();
            int iA093 = C18N.A09(byteBuffer, iA01);
            if (4 >= byteBuffer.getShort(iA093) || (s = byteBuffer.getShort(iA093 + 4)) == 0) {
                c55392dk = null;
            } else {
                int i9 = s + iA01;
                C18Q.A0U(c55392dk, byteBuffer, i9 + byteBuffer.getInt(i9) + 4, i7 * 4);
            }
            strArr[i7] = C55242dV.A00(c55392dk, i2);
            i7++;
        }
    }
}
