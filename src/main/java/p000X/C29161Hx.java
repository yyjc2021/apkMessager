package p000X;

import com.google.common.base.Preconditions;
import java.math.RoundingMode;
import java.util.Arrays;

/* renamed from: X.1Hx */
/* loaded from: classes2.dex */
public final class C29161Hx {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final String A04;
    public final boolean A05;
    public final byte[] A06;
    public final char[] A07;
    public final boolean[] A08;

    public C29161Hx(String name, byte[] chars, char[] decodabet, boolean ignoreCase) {
        if (name != null) {
            this.A04 = name;
            if (decodabet != null) {
                this.A07 = decodabet;
                try {
                    int length = decodabet.length;
                    int iA01 = AbstractC29171Hy.A01(RoundingMode.UNNECESSARY, length);
                    this.A00 = iA01;
                    int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iA01);
                    int i = 1 << (3 - iNumberOfTrailingZeros);
                    this.A02 = i;
                    this.A01 = iA01 >> iNumberOfTrailingZeros;
                    this.A03 = length - 1;
                    this.A06 = chars;
                    boolean[] zArr = new boolean[i];
                    for (int i2 = 0; i2 < this.A01; i2++) {
                        int i3 = this.A00;
                        zArr[AbstractC29171Hy.A02(RoundingMode.CEILING, i2 * 8, i3)] = true;
                    }
                    this.A08 = zArr;
                    this.A05 = ignoreCase;
                    return;
                } catch (ArithmeticException e) {
                    throw new IllegalArgumentException(AbstractC10760Rg.A0V("Illegal alphabet length ", decodabet.length), e);
                }
            }
            Preconditions.checkNotNull(decodabet);
        } else {
            Preconditions.checkNotNull(name);
        }
        throw C0RU.createAndThrow();
    }

    public int A00(char ch) throws C3m5 {
        if (ch > '\u007f') {
            throw new C3m5(AbstractC10760Rg.A0Z("Unrecognized character: 0x", Integer.toHexString(ch)));
        }
        byte b = this.A06[ch];
        if (b != -1) {
            return b;
        }
        if (ch <= ' ' || ch == '\u007f') {
            throw new C3m5(AbstractC10760Rg.A0Z("Unrecognized character: 0x", Integer.toHexString(ch)));
        }
        throw new C3m5(AbstractC10760Rg.A0M("Unrecognized character: ", ch));
    }

    public boolean equals(Object other) {
        if (!(other instanceof C29161Hx)) {
            return false;
        }
        C29161Hx c29161Hx = (C29161Hx) other;
        return this.A05 == c29161Hx.A05 && Arrays.equals(this.A07, c29161Hx.A07);
    }

    public int hashCode() {
        return Arrays.hashCode(this.A07) + (this.A05 ? 1231 : 1237);
    }

    public String toString() {
        return this.A04;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C29161Hx(String name, char[] chars) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c < '\u0080') {
                if (bArr[c] == -1) {
                    bArr[c] = (byte) i;
                } else {
                    throw C18O.A0U("Duplicate character: %s", new Object[]{Character.valueOf(c)});
                }
            } else {
                throw C18O.A0U("Non-ASCII character: %s", new Object[]{Character.valueOf(c)});
            }
        }
        this(name, bArr, chars, false);
    }
}
