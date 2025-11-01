package p000X;

/* renamed from: X.0qV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20770qV implements Comparable {
    public byte A00;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return C24750yX.A00(this.A00 & 255, ((C20770qV) obj).A00 & 255);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C20770qV) && this.A00 == ((C20770qV) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return String.valueOf(this.A00 & 255);
    }
}
