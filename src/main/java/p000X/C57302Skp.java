package p000X;

/* renamed from: X.Skp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57302Skp {
    public int A00;

    public boolean equals(Object obj) {
        return (obj instanceof C57302Skp) && this.A00 == ((C57302Skp) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        int i = this.A00;
        return i == 0 ? "None" : i == 1 ? "Weight" : i == 2 ? "Style" : i == 65535 ? "All" : "Invalid";
    }
}
