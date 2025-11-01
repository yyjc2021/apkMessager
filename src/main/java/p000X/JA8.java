package p000X;

/* loaded from: classes8.dex */
public final class JA8 {
    public int A00;
    public int A01;
    public int A02;
    public String A03;

    public boolean equals(Object obj) {
        if (obj instanceof JA8) {
            return C24750yX.areEqual(((JA8) obj).A03, this.A03);
        }
        return false;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return this.A03;
    }
}
