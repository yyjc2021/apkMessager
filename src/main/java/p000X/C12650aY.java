package p000X;

/* renamed from: X.0aY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12650aY implements Comparable {
    public short A00;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return C24750yX.A00(this.A00 & 65535, ((C12650aY) obj).A00 & 65535);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C12650aY) && this.A00 == ((C12650aY) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return String.valueOf(this.A00 & 65535);
    }
}
