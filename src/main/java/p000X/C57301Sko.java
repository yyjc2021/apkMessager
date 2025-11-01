package p000X;

/* renamed from: X.Sko, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57301Sko {
    public int A00;

    public boolean equals(Object obj) {
        return (obj instanceof C57301Sko) && this.A00 == ((C57301Sko) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        int i = this.A00;
        return i == 0 ? "Normal" : i == 1 ? "Italic" : "Invalid";
    }
}
