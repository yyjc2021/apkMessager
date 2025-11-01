package p000X;

/* loaded from: classes10.dex */
public final class PP6 extends PPC {
    public C53525QMq A00;
    public String A01;

    public boolean equals(Object o) {
        if (!(o instanceof PP6)) {
            return false;
        }
        PP6 pp6 = (PP6) o;
        return pp6.A01.equals(this.A01) && pp6.A00.equals(this.A00);
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(PP6.class, this.A01, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LegacyKmsAead Parameters (keyUri: ");
        sbA0k.append(this.A01);
        sbA0k.append(", variant: ");
        return AbstractC50864Ofz.A15(this.A00, sbA0k);
    }
}
