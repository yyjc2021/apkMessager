package p000X;

/* renamed from: X.Ptp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52813Ptp {
    public long A00;
    public long A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52813Ptp) {
                C52813Ptp c52813Ptp = (C52813Ptp) obj;
                if (this.A01 != c52813Ptp.A01 || this.A00 != c52813Ptp.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
