package p000X;

import java.math.RoundingMode;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class NGY {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final String A04;
    public final boolean A05;
    public final byte[] A06;
    public final char[] A07;

    /* JADX WARN: Illegal instructions before constructor call */
    public NGY(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (!(c < '\u0080')) {
                throw AnonymousClass001.A0L(AbstractC47423Mht.A00("Non-ASCII character: %s", Character.valueOf(c)));
            }
            if (!(bArr[c] == -1)) {
                throw AnonymousClass001.A0L(AbstractC47423Mht.A00("Duplicate character: %s", Character.valueOf(c)));
            }
            bArr[c] = (byte) i;
        }
        this(str, bArr, cArr, false);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NGY)) {
            return false;
        }
        NGY ngy = (NGY) obj;
        return this.A05 == ngy.A05 && Arrays.equals(this.A07, ngy.A07);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.A07) + (true != this.A05 ? 1237 : 1231);
    }

    public final String toString() {
        return this.A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0070 A[LOOP:0: B:54:0x006c->B:56:0x0070, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NGY(String str, byte[] bArr, char[] cArr, boolean z) {
        int iNumberOfLeadingZeros;
        int i;
        this.A04 = str;
        if (cArr != null) {
            this.A07 = cArr;
            try {
                int length = cArr.length;
                RoundingMode roundingMode = RoundingMode.UNNECESSARY;
                if (length > 0) {
                    switch (C3Fd.A00[roundingMode.ordinal()]) {
                        case 1:
                            if (((length - 1) & length) != 0) {
                                throw new ArithmeticException(AbstractC93724aA.A00(94));
                            }
                        case 2:
                        case 3:
                            iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                            this.A01 = iNumberOfLeadingZeros;
                            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                            this.A02 = 1 << (3 - iNumberOfTrailingZeros);
                            this.A03 = iNumberOfLeadingZeros >> iNumberOfTrailingZeros;
                            this.A00 = length - 1;
                            this.A06 = bArr;
                            for (i = 0; i < this.A03; i++) {
                                AbstractC47424Mhu.A00(RoundingMode.CEILING, i * 8, this.A01);
                            }
                            this.A05 = z;
                            return;
                        case 4:
                        case 5:
                            iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                            this.A01 = iNumberOfLeadingZeros;
                            int iNumberOfTrailingZeros2 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                            this.A02 = 1 << (3 - iNumberOfTrailingZeros2);
                            this.A03 = iNumberOfLeadingZeros >> iNumberOfTrailingZeros2;
                            this.A00 = length - 1;
                            this.A06 = bArr;
                            while (i < this.A03) {
                            }
                            this.A05 = z;
                            return;
                        case 6:
                        case 7:
                        case 8:
                            int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                            iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((((-1257966797) >>> iNumberOfLeadingZeros2) - length) >>> 31);
                            this.A01 = iNumberOfLeadingZeros;
                            int iNumberOfTrailingZeros22 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                            this.A02 = 1 << (3 - iNumberOfTrailingZeros22);
                            this.A03 = iNumberOfLeadingZeros >> iNumberOfTrailingZeros22;
                            this.A00 = length - 1;
                            this.A06 = bArr;
                            while (i < this.A03) {
                            }
                            this.A05 = z;
                            return;
                        default:
                            throw new AssertionError();
                    }
                }
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException(AbstractC10760Rg.A0V(C18M.A00(755), cArr.length), e);
            }
        } else {
            throw null;
        }
    }
}
