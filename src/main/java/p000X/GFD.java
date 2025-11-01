package p000X;

import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GFD {
    public static final C32982Fgf A00(ImmutableList immutableList) {
        String strA0i;
        C4GG c4ggA0e = C18N.A0e(immutableList);
        long j = 0;
        long j2 = 0;
        C32421FJo c32421FJo = null;
        float fA03 = Float.MAX_VALUE;
        String strA0Z = null;
        while (c4ggA0e.hasNext()) {
            C32423FJq c32423FJq = (C32423FJq) c4ggA0e.next();
            C32421FJo c32421FJoA0C = c32423FJq.A0C();
            if (c32421FJoA0C == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c32421FJo == null) {
                c32421FJo = c32421FJoA0C;
            } else {
                String strA0C = c32421FJoA0C.A0C();
                if (strA0C == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (!strA0C.equals(c32421FJo.A0C())) {
                    throw C18N.A0k();
                }
            }
            int iA08 = c32423FJq.A08(14);
            long j3 = (iA08 == 0 || (strA0i = C18O.A0i(c32423FJq, iA08)) == null || strA0i.length() == 0) ? 0L : Long.parseLong(strA0i);
            if (j3 > j2) {
                j2 = j3;
            }
            int iA082 = c32423FJq.A08(24);
            if ((iA082 == 0 || c32423FJq.A01.get(iA082 + c32423FJq.A00) == 0) && j3 > j) {
                j = j3;
            }
            int iA07 = c32421FJoA0C.A07();
            if (iA07 != 0) {
                if (ECQ.A01(c32421FJoA0C, iA07) != 0.0f) {
                    int iA072 = c32421FJoA0C.A07();
                    if ((iA072 != 0 ? ECQ.A01(c32421FJoA0C, iA072) : 0.0f) < fA03) {
                        fA03 = AbstractC165647oU.A03(c32421FJoA0C, c32421FJoA0C.A07());
                        strA0Z = AbstractC165647oU.A0Z(c32421FJoA0C, 14);
                    }
                }
            }
        }
        ImmutableList.m410of();
        if (c32421FJo == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Float fValueOf = fA03 == Float.MAX_VALUE ? null : Float.valueOf(fA03);
        C32982Fgf c32982Fgf = new C32982Fgf();
        c32982Fgf.A02 = c32421FJo;
        c32982Fgf.A00 = j;
        c32982Fgf.A01 = j2;
        c32982Fgf.A03 = immutableList;
        c32982Fgf.A04 = fValueOf;
        c32982Fgf.A05 = strA0Z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32982Fgf;
    }

    public static final String A01(C32982Fgf c32982Fgf) {
        boolean z;
        short sA0q;
        short sA0q2;
        C24750yX.A0G(c32982Fgf, 0);
        C32421FJo c32421FJo = c32982Fgf.A02;
        ByteBuffer byteBuffer = null;
        int iA07 = 0;
        int iA04 = c32421FJo.A04();
        if (iA04 != 0) {
            iA07 = AbstractC165647oU.A07(c32421FJo, iA04);
            byteBuffer = c32421FJo.A01;
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iA09 = C18N.A09(byteBuffer, iA07);
        if (4 >= byteBuffer.getShort(iA09) || (sA0q = ECJ.A0q(byteBuffer, iA09)) == 0) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iA0A = ECK.A0A(byteBuffer, sA0q, iA07);
        int iA092 = C18N.A09(byteBuffer, iA0A);
        if (4 >= byteBuffer.getShort(iA092) || (sA0q2 = ECJ.A0q(byteBuffer, iA092)) == 0) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        return ECQ.A03(byteBuffer, sA0q2 + iA0A);
    }
}
