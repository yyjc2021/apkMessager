package p000X;

/* loaded from: classes10.dex */
public final class PP5 extends PPC {
    public C53533QMy A00;

    public boolean equals(Object o) {
        return (o instanceof PP5) && ((PP5) o).A00 == this.A00;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(PP5.class, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("XChaCha20Poly1305 Parameters (variant: ");
        return AbstractC50864Ofz.A15(this.A00, sbA0k);
    }
}
