package p000X;

/* loaded from: classes10.dex */
public final class PP4 extends PPC {
    public C53532QMx A00;

    public boolean equals(Object o) {
        return (o instanceof PP4) && ((PP4) o).A00 == this.A00;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(PP4.class, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChaCha20Poly1305 Parameters (variant: ");
        return AbstractC50864Ofz.A15(this.A00, sbA0k);
    }
}
