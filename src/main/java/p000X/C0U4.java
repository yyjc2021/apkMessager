package p000X;

/* renamed from: X.0U4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0U4 implements Comparable {
    public final long A00;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return C24750yX.A01(this.A00 ^ Long.MIN_VALUE, ((C0U4) obj).A00 ^ Long.MIN_VALUE);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0U4) && this.A00 == ((C0U4) obj).A00;
    }

    public int hashCode() {
        long j = this.A00;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        return AbstractC14570dp.A01(this.A00, 10);
    }
}
