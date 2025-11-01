package p000X;

import com.google.common.base.Preconditions;
import java.io.IOException;

/* renamed from: X.1IX */
/* loaded from: classes2.dex */
public final class C1IX extends C48A {
    @Override // p000X.C48A, p000X.AbstractC29151Hw
    public int A00(CharSequence target, byte[] chars) throws C3m5 {
        Preconditions.checkNotNull(chars);
        CharSequence charSequenceA02 = A02(target);
        C29161Hx c29161Hx = this.A00;
        if (!c29161Hx.A08[charSequenceA02.length() % c29161Hx.A02]) {
            throw new C3m5(AbstractC10760Rg.A0V("Invalid input length ", charSequenceA02.length()));
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceA02.length()) {
            int i3 = i + 1;
            int iA00 = c29161Hx.A00(charSequenceA02.charAt(i)) << 18;
            i = i3 + 1;
            int iA002 = iA00 | (c29161Hx.A00(charSequenceA02.charAt(i3)) << 12);
            int i4 = i2 + 1;
            chars[i2] = (byte) (iA002 >>> 16);
            if (i < charSequenceA02.length()) {
                int i5 = i + 1;
                int iA003 = iA002 | (c29161Hx.A00(charSequenceA02.charAt(i)) << 6);
                i2 = i4 + 1;
                chars[i4] = (byte) ((iA003 >>> 8) & 255);
                if (i5 < charSequenceA02.length()) {
                    i = i5 + 1;
                    i4 = i2 + 1;
                    chars[i2] = (byte) ((iA003 | c29161Hx.A00(charSequenceA02.charAt(i5))) & 255);
                } else {
                    i = i5;
                }
            }
            i2 = i4;
        }
        return i2;
    }

    @Override // p000X.C48A, p000X.AbstractC29151Hw
    public void A04(Appendable appendable, byte[] bArr, int i) throws IOException {
        Preconditions.checkNotNull(appendable);
        Preconditions.checkPositionIndexes(0, i, bArr.length);
        int i2 = 0;
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 1;
            int i5 = i4 + 1;
            int i6 = ((bArr[i2] & 255) << 16) | ((bArr[i4] & 255) << 8);
            i2 = i5 + 1;
            int i7 = i6 | (bArr[i5] & 255);
            char[] cArr = this.A00.A07;
            appendable.append(cArr[i7 >>> 18]);
            appendable.append(cArr[(i7 >>> 12) & 63]);
            appendable.append(cArr[(i7 >>> 6) & 63]);
            appendable.append(cArr[i7 & 63]);
        }
        if (i2 < i) {
            A07(appendable, bArr, i2, i - i2);
        }
    }

    @Override // p000X.C48A
    public AbstractC29151Hw A06(C29161Hx alphabet, Character paddingChar) {
        C1IX c1ix = new C1IX(alphabet, paddingChar);
        if (alphabet.A07.length == 64) {
            return c1ix;
        }
        Preconditions.checkArgument(false);
        throw C0RU.createAndThrow();
    }
}
