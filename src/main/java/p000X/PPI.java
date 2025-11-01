package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PPI extends AbstractC51933POu {
    public int A00;
    public int A01;
    public QN3 A02;
    public QN1 A03;

    private int A00() {
        QN1 qn1 = this.A03;
        if (qn1 == QN1.A03) {
            return this.A01;
        }
        if (qn1 == QN1.A04 || qn1 == QN1.A01 || qn1 == QN1.A02) {
            return this.A01 + 5;
        }
        throw AnonymousClass001.A0P("Unknown variant");
    }

    public boolean equals(Object o) {
        if (!(o instanceof PPI)) {
            return false;
        }
        PPI ppi = (PPI) o;
        return ppi.A00 == this.A00 && ppi.A00() == A00() && ppi.A03 == this.A03 && ppi.A02 == this.A02;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{PPI.class, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A03, this.A02});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HMAC Parameters (variant: ");
        sbA0k.append(this.A03);
        sbA0k.append(", hashType: ");
        AbstractC50864Ofz.A1T(sbA0k, this.A02);
        sbA0k.append(this.A01);
        sbA0k.append("-byte tags, and ");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("-byte key)", sbA0k);
    }
}
