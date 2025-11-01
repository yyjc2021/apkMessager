package p000X;

/* renamed from: X.8WQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8WQ extends C0JW {
    public final int A00;
    public final long A01;

    public C8WQ(int i, long j) {
        this.A00 = i;
        this.A01 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8WQ) {
                C8WQ c8wq = (C8WQ) obj;
                if (this.A00 != c8wq.A00 || this.A01 != c8wq.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + C18O.A00(this.A01);
    }
}
