package p000X;

/* renamed from: X.Skl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57298Skl {
    public int A00;

    public boolean equals(Object obj) {
        return (obj instanceof C57298Skl) && this.A00 == ((C57298Skl) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        int i = this.A00;
        return i == 1 ? "Touch" : i == 2 ? "Keyboard" : "Error";
    }
}
