package p000X;

/* renamed from: X.60s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1278960s extends C0JW {
    public final long A00;
    public final boolean A01;

    public C1278960s(boolean z, long j) {
        this.A01 = z;
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1278960s) {
                C1278960s c1278960s = (C1278960s) obj;
                if (this.A01 != c1278960s.A01 || this.A00 != c1278960s.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + C18O.A00(this.A00);
    }
}
