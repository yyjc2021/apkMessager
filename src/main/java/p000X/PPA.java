package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PPA extends PPC {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public QN2 A04;
    public C53528QMt A05;

    public boolean equals(Object o) {
        if (!(o instanceof PPA)) {
            return false;
        }
        PPA ppa = (PPA) o;
        return ppa.A00 == this.A00 && ppa.A01 == this.A01 && ppa.A02 == this.A02 && ppa.A03 == this.A03 && ppa.A05 == this.A05 && ppa.A04 == this.A04;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{PPA.class, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A05, this.A04});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AesCtrHmacAead Parameters (variant: ");
        sbA0k.append(this.A05);
        sbA0k.append(", hashType: ");
        AbstractC50864Ofz.A1T(sbA0k, this.A04);
        sbA0k.append(this.A02);
        sbA0k.append("-byte IV, and ");
        sbA0k.append(this.A03);
        sbA0k.append("-byte tags, and ");
        sbA0k.append(this.A00);
        sbA0k.append("-byte AES key, and ");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e("-byte HMAC key)", sbA0k);
    }
}
