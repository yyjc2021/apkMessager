package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import java.util.Arrays;

/* renamed from: X.48A */
/* loaded from: classes3.dex */
public class C48A extends AbstractC29151Hw {
    public final C29161Hx A00;
    public final Character A01;
    public volatile AbstractC29151Hw A02;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C48A(C29161Hx alphabet, Character paddingChar) {
        boolean z;
        this.A00 = alphabet;
        if (paddingChar != null) {
            char cCharValue = paddingChar.charValue();
            byte[] bArr = alphabet.A06;
            if (cCharValue < bArr.length) {
                z = bArr[cCharValue] == -1;
            }
        }
        if (z) {
            this.A01 = paddingChar;
        } else {
            Preconditions.checkArgument(z, "Padding character %s was already in alphabet", paddingChar);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC29151Hw
    public int A00(CharSequence target, byte[] chars) throws C3m5 {
        Preconditions.checkNotNull(chars);
        CharSequence charSequenceA02 = A02(target);
        C29161Hx c29161Hx = this.A00;
        int length = charSequenceA02.length();
        boolean[] zArr = c29161Hx.A08;
        int i = c29161Hx.A02;
        if (!zArr[length % i]) {
            throw new C3m5(AbstractC10760Rg.A0V(C18M.A00(765), charSequenceA02.length()));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < charSequenceA02.length(); i3 += i) {
            long jA00 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                jA00 <<= c29161Hx.A00;
                if (i3 + i5 < charSequenceA02.length()) {
                    jA00 |= c29161Hx.A00(charSequenceA02.charAt(i4 + i3));
                    i4++;
                }
            }
            int i6 = c29161Hx.A01;
            int i7 = (i6 * 8) - (i4 * c29161Hx.A00);
            int i8 = (i6 - 1) * 8;
            while (i8 >= i7) {
                chars[i2] = (byte) ((jA00 >>> i8) & 255);
                i8 -= 8;
                i2++;
            }
        }
        return i2;
    }

    @Override // p000X.AbstractC29151Hw
    public AbstractC29151Hw A01() {
        C29161Hx c29161Hx;
        AbstractC29151Hw abstractC29151HwA06 = this.A02;
        if (abstractC29151HwA06 == null) {
            C29161Hx c29161Hx2 = this.A00;
            char[] cArr = c29161Hx2.A07;
            int length = cArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    c29161Hx = c29161Hx2;
                    break;
                }
                char c = cArr[i];
                if (c < 'A' || c > 'Z') {
                    i++;
                } else {
                    boolean z = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        char c2 = cArr[i2];
                        if (c2 >= 'a' && c2 <= 'z') {
                            z = true;
                            break;
                        }
                        i2++;
                    }
                    boolean z2 = !z;
                    if (!z2) {
                        Preconditions.checkState(z2, "Cannot call lowerCase() on a mixed-case alphabet");
                        throw C0RU.createAndThrow();
                    }
                    char[] cArr2 = new char[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        char c3 = cArr[i3];
                        if (c3 >= 'A' && c3 <= 'Z') {
                            c3 = (char) (c3 ^ ' ');
                        }
                        cArr2[i3] = c3;
                    }
                    c29161Hx = new C29161Hx(AbstractC10760Rg.A0Z(c29161Hx2.A04, ".lowerCase()"), cArr2);
                    if (c29161Hx2.A05 && !c29161Hx.A05) {
                        byte[] bArr = c29161Hx.A06;
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        int i4 = 65;
                        while (true) {
                            if (i4 > 90) {
                                c29161Hx = new C29161Hx(AbstractC10760Rg.A0Z(c29161Hx.A04, ".ignoreCase()"), bArrCopyOf, c29161Hx.A07, true);
                                break;
                            }
                            int i5 = i4 | 32;
                            byte b = bArr[i4];
                            byte b2 = bArr[i5];
                            if (b == -1) {
                                bArrCopyOf[i4] = b2;
                            } else {
                                boolean z3 = b2 == -1;
                                char c4 = (char) i4;
                                char c5 = (char) i5;
                                if (!z3) {
                                    throw AnonymousClass001.A0P(Strings.lenientFormat("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                }
                                bArrCopyOf[i5] = b;
                            }
                            i4++;
                        }
                    }
                }
            }
            abstractC29151HwA06 = c29161Hx == c29161Hx2 ? this : A06(c29161Hx, this.A01);
            this.A02 = abstractC29151HwA06;
        }
        return abstractC29151HwA06;
    }

    @Override // p000X.AbstractC29151Hw
    public CharSequence A02(CharSequence chars) {
        if (chars == null) {
            Preconditions.checkNotNull(chars);
            throw C0RU.createAndThrow();
        }
        Character ch = this.A01;
        if (ch == null) {
            return chars;
        }
        char cCharValue = ch.charValue();
        int length = chars.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (chars.charAt(length) == cCharValue);
        return chars.subSequence(0, length + 1);
    }

    @Override // p000X.AbstractC29151Hw
    public void A04(Appendable appendable, byte[] bArr, int i) {
        Preconditions.checkNotNull(appendable);
        Preconditions.checkPositionIndexes(0, i, bArr.length);
        int i2 = 0;
        while (i2 < i) {
            int i3 = this.A00.A01;
            A07(appendable, bArr, i2, Math.min(i3, i - i2));
            i2 += i3;
        }
    }

    public AbstractC29151Hw A06(C29161Hx alphabet, Character paddingChar) {
        return new C48A(alphabet, paddingChar);
    }

    public void A07(Appendable target, byte[] bytes, int off, int len) {
        Preconditions.checkNotNull(target);
        Preconditions.checkPositionIndexes(off, off + len, bytes.length);
        C29161Hx c29161Hx = this.A00;
        int i = c29161Hx.A01;
        int i2 = 0;
        Preconditions.checkArgument(len <= i);
        long j = 0;
        for (int i3 = 0; i3 < len; i3++) {
            j = (j | (bytes[off + i3] & 255)) << 8;
        }
        int i4 = c29161Hx.A00;
        int i5 = ((len + 1) * 8) - i4;
        while (i2 < len * 8) {
            target.append(c29161Hx.A07[((int) (j >>> (i5 - i2))) & c29161Hx.A03]);
            i2 += i4;
        }
        Character ch = this.A01;
        if (ch != null) {
            while (i2 < i * 8) {
                target.append(ch.charValue());
                i2 += i4;
            }
        }
    }

    public boolean equals(Object other) {
        if (!(other instanceof C48A)) {
            return false;
        }
        C48A c48a = (C48A) other;
        return this.A00.equals(c48a.A00) && AbstractC57752iI.A00(this.A01, c48a.A01);
    }

    public int hashCode() {
        return this.A00.hashCode() ^ AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        C29161Hx c29161Hx = this.A00;
        sb.append(c29161Hx);
        if (8 % c29161Hx.A00 != 0) {
            Character ch = this.A01;
            if (ch == null) {
                str = ".omitPadding()";
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                str = "')";
            }
            sb.append(str);
        }
        return sb.toString();
    }
}
