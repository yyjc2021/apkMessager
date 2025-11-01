package p000X;

/* loaded from: classes11.dex */
public final class TGH {
    public int A00;

    public static String A00(int i) {
        return i == 1 ? "Hyphens.None" : i == 2 ? "Hyphens.Auto" : i == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return (obj instanceof TGH) && this.A00 == ((TGH) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return A00(this.A00);
    }
}
