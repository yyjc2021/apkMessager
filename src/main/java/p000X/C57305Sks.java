package p000X;

/* renamed from: X.Sks, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57305Sks {
    public int A00;

    public boolean equals(Object obj) {
        return (obj instanceof C57305Sks) && this.A00 == ((C57305Sks) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        int i = this.A00;
        return i == 1 ? "Linearity.Linear" : i == 2 ? "Linearity.FontHinting" : i == 3 ? "Linearity.None" : "Invalid";
    }
}
