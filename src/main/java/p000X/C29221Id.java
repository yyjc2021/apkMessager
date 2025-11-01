package p000X;

import com.google.common.base.Preconditions;
import java.io.IOException;

/* renamed from: X.1Id */
/* loaded from: classes2.dex */
public final class C29221Id extends C48A {
    public final char[] A00;

    public C29221Id(C29161Hx alphabet) {
        super(alphabet, null);
        char[] cArr = new char[512];
        this.A00 = cArr;
        char[] cArr2 = alphabet.A07;
        int i = 0;
        if (cArr2.length != 16) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        do {
            cArr[i] = cArr2[i >>> 4];
            cArr[i | 256] = cArr2[i & 15];
            i++;
        } while (i < 256);
    }

    @Override // p000X.C48A, p000X.AbstractC29151Hw
    public int A00(CharSequence target, byte[] chars) throws C3m5 {
        if (target.length() % 2 == 1) {
            throw new C3m5(AbstractC10760Rg.A0V("Invalid input length ", target.length()));
        }
        int i = 0;
        int i2 = 0;
        while (i < target.length()) {
            C29161Hx c29161Hx = super.A00;
            chars[i2] = (byte) ((c29161Hx.A00(target.charAt(i)) << 4) | c29161Hx.A00(target.charAt(i + 1)));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // p000X.C48A, p000X.AbstractC29151Hw
    public void A04(Appendable appendable, byte[] bArr, int i) throws IOException {
        int length = bArr.length;
        if (i < 0 || i > length) {
            Preconditions.checkPositionIndexes(0, i, length);
        }
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.A00;
            appendable.append(cArr[i3]);
            appendable.append(cArr[i3 | 256]);
        }
    }

    @Override // p000X.C48A
    public AbstractC29151Hw A06(C29161Hx alphabet, Character paddingChar) {
        return new C29221Id(alphabet);
    }
}
