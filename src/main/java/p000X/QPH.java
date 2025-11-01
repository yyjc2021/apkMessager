package p000X;

/* loaded from: classes10.dex */
public final class QPH {
    public long A00;
    public long A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                QPH qph = (QPH) obj;
                if (this.A00 != qph.A00 || this.A01 != qph.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(Long.valueOf(this.A00), Long.valueOf(this.A01));
    }
}
