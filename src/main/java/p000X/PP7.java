package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PP7 extends PPC {
    public int A00;
    public int A01;
    public int A02;
    public C53529QMu A03;

    public boolean equals(Object o) {
        if (!(o instanceof PP7)) {
            return false;
        }
        PP7 pp7 = (PP7) o;
        return pp7.A01 == this.A01 && pp7.A00 == this.A00 && pp7.A02 == this.A02 && pp7.A03 == this.A03;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{PP7.class, Integer.valueOf(this.A01), Integer.valueOf(this.A00), Integer.valueOf(this.A02), this.A03});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AesEax Parameters (variant: ");
        AbstractC50864Ofz.A1T(sbA0k, this.A03);
        sbA0k.append(this.A00);
        sbA0k.append("-byte IV, ");
        sbA0k.append(this.A02);
        sbA0k.append("-byte tag, and ");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e("-byte key)", sbA0k);
    }
}
