package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.2tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63062tG {
    public static final char[] A00 = "0123456789abcdef".toCharArray();

    public static int A00(char ch) {
        if (ch >= '0') {
            if (ch <= '9') {
                return ch - '0';
            }
            if (ch >= 'a' && ch <= 'f') {
                return (ch - 'a') + 10;
            }
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0M("Illegal hexadecimal character: ", ch));
    }

    public int A01() {
        C1JD c1jd = (C1JD) this;
        int length = c1jd.bytes.length;
        Preconditions.checkState(C18O.A1U(length, 4), "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", length);
        byte[] bArr = c1jd.bytes;
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    public int A02() {
        return ((C1JD) this).bytes.length * 8;
    }

    public abstract long A03();

    public boolean A04(AbstractC63062tG that) {
        C1JD c1jd = (C1JD) this;
        if (c1jd.bytes.length != that.A05().length) {
            return false;
        }
        int i = 0;
        boolean zA1P = true;
        while (true) {
            byte[] bArr = c1jd.bytes;
            if (i >= bArr.length) {
                return zA1P;
            }
            zA1P &= AnonymousClass001.A1P(bArr[i], that.A05()[i]);
            i++;
        }
    }

    public byte[] A05() {
        return A06();
    }

    public abstract byte[] A06();

    public final boolean equals(Object object) {
        if (!(object instanceof AbstractC63062tG)) {
            return false;
        }
        AbstractC63062tG abstractC63062tG = (AbstractC63062tG) object;
        return A02() == abstractC63062tG.A02() && A04(abstractC63062tG);
    }

    public final int hashCode() {
        if (A02() >= 32) {
            return A01();
        }
        byte[] bArrA05 = A05();
        int i = bArrA05[0] & 255;
        for (int i2 = 1; i2 < bArrA05.length; i2++) {
            i |= (bArrA05[i2] & 255) << (i2 * 8);
        }
        return i;
    }

    public final String toString() {
        byte[] bArrA05 = A05();
        StringBuilder sbA0l = AnonymousClass001.A0l(bArrA05.length * 2);
        for (byte b : bArrA05) {
            char[] cArr = A00;
            sbA0l.append(cArr[(b >> 4) & 15]);
            sbA0l.append(cArr[b & 15]);
        }
        return sbA0l.toString();
    }
}
