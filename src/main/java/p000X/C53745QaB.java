package p000X;

/* renamed from: X.QaB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53745QaB {
    public static final C53745QaB A02 = new C53745QaB(0, 0);
    public final long A00;
    public final long A01;

    public C53745QaB(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C53745QaB c53745QaB = (C53745QaB) obj;
                if (this.A01 != c53745QaB.A01 || this.A00 != c53745QaB.A00) {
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
