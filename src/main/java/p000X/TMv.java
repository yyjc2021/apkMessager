package p000X;

/* loaded from: classes11.dex */
public final class TMv {
    public long A00;

    public static String A00(long j) {
        return j != 9205357640488583168L ? AbstractC10760Rg.A0y("Size(", C4T9.A00(AbstractC36440HSv.A00(j)), ", ", C4T9.A00(AbstractC56224RyX.A03(j)), ')') : "Size.Unspecified";
    }

    public static final boolean A01(long j) {
        return AnonymousClass001.A1O((j > 9205357640488583168L ? 1 : (j == 9205357640488583168L ? 0 : -1))) | (AbstractC36440HSv.A00(j) <= 0.0f) | (AbstractC56224RyX.A03(j) <= 0.0f);
    }

    public boolean equals(Object obj) {
        return (obj instanceof TMv) && this.A00 == ((TMv) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return A00(this.A00);
    }
}
