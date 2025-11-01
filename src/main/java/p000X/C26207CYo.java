package p000X;

/* renamed from: X.CYo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26207CYo {
    public int value;

    public boolean equals(Object obj) {
        return (obj instanceof C26207CYo) && this.value == ((C26207CYo) obj).value;
    }

    public int hashCode() {
        return this.value;
    }

    public String toString() {
        int i = this.value;
        return i == 0 ? "None" : i == 1 ? "Software" : i == 2 ? "Hardware" : i == -1 ? "Auto" : "Unknown";
    }
}
