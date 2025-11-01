package p000X;

/* loaded from: classes11.dex */
public final class TGJ {
    public int A00;

    public static String A00(int i) {
        return i == 1 ? "Left" : i == 2 ? "Right" : i == 3 ? "Center" : i == 4 ? "Justify" : i == 5 ? "Start" : i == 6 ? "End" : i == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return (obj instanceof TGJ) && this.A00 == ((TGJ) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return A00(this.A00);
    }
}
