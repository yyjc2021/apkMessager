package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PP8 extends PPC {
    public int A00;
    public int A01;
    public int A02;
    public C53530QMv A03;

    public boolean equals(Object o) {
        if (!(o instanceof PP8)) {
            return false;
        }
        PP8 pp8 = (PP8) o;
        return pp8.A01 == this.A01 && pp8.A00 == this.A00 && pp8.A02 == this.A02 && pp8.A03 == this.A03;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{PP8.class, Integer.valueOf(this.A01), Integer.valueOf(this.A00), Integer.valueOf(this.A02), this.A03});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AesGcm Parameters (variant: ");
        AbstractC50864Ofz.A1T(sbA0k, this.A03);
        sbA0k.append(this.A00);
        sbA0k.append("-byte IV, ");
        sbA0k.append(this.A02);
        sbA0k.append("-byte tag, and ");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e("-byte key)", sbA0k);
    }
}
