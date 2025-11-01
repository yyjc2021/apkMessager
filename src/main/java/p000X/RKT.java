package p000X;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes10.dex */
public abstract class RKT implements Iterable, Serializable {
    public static final RKT A00 = new C51906PMn(Qlj.A05);
    public int zzc = 0;

    public static int A00(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw AbstractC50865Og0.A0k(i);
        }
        if (i2 < i) {
            throw AbstractC50864Ofz.A0r("Beginning index larger than ending index: ", ", ", i, i2);
        }
        throw AbstractC50864Ofz.A0r("End index: ", " >= ", i2, i3);
    }

    public static C51906PMn A01(byte[] bArr, int i, int i2) {
        A00(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C51906PMn(bArr2);
    }

    public abstract byte A02(int i);

    public abstract byte A03(int i);

    public final int A04() {
        return this.zzc;
    }

    public abstract int A05();

    public abstract int A06(int i, int i2);

    public abstract RKT A07();

    public final String A08(Charset charset) {
        return A05() == 0 ? "" : A09(charset);
    }

    public abstract String A09(Charset charset);

    public abstract void A0A(QTW qtw);

    public abstract boolean A0B();

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iA06 = this.zzc;
        if (iA06 == 0) {
            int iA05 = A05();
            iA06 = A06(iA05, iA05);
            if (iA06 == 0) {
                iA06 = 1;
            }
            this.zzc = iA06;
        }
        return iA06;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new RXQ(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iA05 = A05();
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, Integer.valueOf(iA05), iA05 <= 50 ? AbstractC53273Q9z.A00(this) : AbstractC53273Q9z.A00(A07()).concat("..."));
    }
}
