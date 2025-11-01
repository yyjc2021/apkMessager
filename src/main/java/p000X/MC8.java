package p000X;

/* loaded from: classes9.dex */
public class MC8 extends AbstractC48239Mxg {
    public final NGY A00;
    public final Character A01;
    public volatile AbstractC48239Mxg A02;

    public MC8(NGY ngy, Character ch) {
        this.A00 = ngy;
        if (ch != null) {
            byte[] bArr = ngy.A06;
            if (bArr.length > 61 && bArr[61] != -1) {
                throw AnonymousClass001.A0L(AbstractC47423Mht.A00("Padding character %s was already in alphabet", ch));
            }
        }
        this.A01 = ch;
    }

    public final void A01(Appendable appendable, byte[] bArr, int i, int i2) {
        NHW.A02(i, i + i2, bArr.length);
        NGY ngy = this.A00;
        int i3 = ngy.A03;
        int i4 = 0;
        if (i2 > i3) {
            throw new IllegalArgumentException();
        }
        long j = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            j = (j | (bArr[i + i5] & 255)) << 8;
        }
        int i6 = (i2 + 1) * 8;
        while (i4 < i2 * 8) {
            int i7 = ngy.A01;
            appendable.append(ngy.A07[ngy.A00 & ((int) (j >>> ((i6 - i7) - i4)))]);
            i4 += i7;
        }
        if (this.A01 != null) {
            while (i4 < i3 * 8) {
                appendable.append('=');
                i4 += ngy.A01;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof MC8)) {
            return false;
        }
        MC8 mc8 = (MC8) obj;
        return this.A00.equals(mc8.A00) && AbstractC57752iI.A00(this.A01, mc8.A01);
    }

    public final int hashCode() {
        Character ch = this.A01;
        return AnonymousClass001.A00(ch) ^ this.A00.hashCode();
    }

    public final String toString() {
        String strA00;
        StringBuilder sbA0o = AnonymousClass001.A0o(AbstractC76793hO.A00(263));
        NGY ngy = this.A00;
        sbA0o.append(ngy);
        if (8 % ngy.A01 != 0) {
            Character ch = this.A01;
            if (ch == null) {
                strA00 = AbstractC76793hO.A00(249);
            } else {
                sbA0o.append(AbstractC76793hO.A00(250));
                sbA0o.append(ch);
                strA00 = "')";
            }
            sbA0o.append(strA00);
        }
        return sbA0o.toString();
    }
}
