package p000X;

/* loaded from: classes10.dex */
public final class PPD extends AbstractC51932POt {
    public int A00;
    public C53534QMz A01;

    public boolean equals(Object o) {
        if (!(o instanceof PPD)) {
            return false;
        }
        PPD ppd = (PPD) o;
        return ppd.A00 == this.A00 && ppd.A01 == this.A01;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(PPD.class, Integer.valueOf(this.A00), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AesSiv Parameters (variant: ");
        AbstractC50864Ofz.A1T(sbA0k, this.A01);
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("-byte key)", sbA0k);
    }
}
