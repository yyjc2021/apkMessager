package p000X;

/* renamed from: X.Qa7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53741Qa7 {
    public static final C53741Qa7 A02 = new C53741Qa7(0, 0);
    public final long A00;
    public final long A01;

    public C53741Qa7(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C53741Qa7 c53741Qa7 = (C53741Qa7) obj;
                if (this.A01 != c53741Qa7.A01 || this.A00 != c53741Qa7.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0w("[timeUs=", ", position=", "]", this.A01, this.A00);
    }
}
