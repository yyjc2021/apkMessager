package p000X;

/* loaded from: classes10.dex */
public final class PPB extends PPC {
    public final int A00;
    public final C53531QMw A01;

    public PPB(C53531QMw keySizeBytes, int variant) {
        this.A00 = variant;
        this.A01 = keySizeBytes;
    }

    public boolean equals(Object o) {
        if (!(o instanceof PPB)) {
            return false;
        }
        PPB ppb = (PPB) o;
        return ppb.A00 == this.A00 && ppb.A01 == this.A01;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(PPB.class, Integer.valueOf(this.A00), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AesGcmSiv Parameters (variant: ");
        AbstractC50864Ofz.A1T(sbA0k, this.A01);
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("-byte key)", sbA0k);
    }
}
