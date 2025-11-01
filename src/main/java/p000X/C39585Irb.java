package p000X;

/* renamed from: X.Irb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39585Irb extends J19 {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39585Irb) {
                C39585Irb c39585Irb = (C39585Irb) obj;
                if (!C24750yX.areEqual(this.A01, c39585Irb.A01) || !C24750yX.areEqual(this.A00, c39585Irb.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        return AbstractC36439HSu.A0s("Image(uri=", this.A01, ", taskName=", this.A00);
    }
}
