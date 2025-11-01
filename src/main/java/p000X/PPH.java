package p000X;

/* loaded from: classes10.dex */
public final class PPH extends AbstractC51933POu {
    public int A00;
    public int A01;
    public QN0 A02;

    private int A00() {
        QN0 qn0 = this.A02;
        if (qn0 == QN0.A03) {
            return this.A01;
        }
        if (qn0 == QN0.A04 || qn0 == QN0.A01 || qn0 == QN0.A02) {
            return this.A01 + 5;
        }
        throw AnonymousClass001.A0P("Unknown variant");
    }

    public boolean equals(Object o) {
        if (!(o instanceof PPH)) {
            return false;
        }
        PPH pph = (PPH) o;
        return pph.A00 == this.A00 && pph.A00() == A00() && pph.A02 == this.A02;
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(PPH.class, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AES-CMAC Parameters (variant: ");
        AbstractC50864Ofz.A1T(sbA0k, this.A02);
        sbA0k.append(this.A01);
        sbA0k.append("-byte tags, and ");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("-byte key)", sbA0k);
    }
}
