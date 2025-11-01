package p000X;

/* loaded from: classes11.dex */
public final class TGL {
    public long A00;

    public static String A00(long j) {
        if (j == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        StringBuilder sbA10 = AbstractC56225RyY.A10();
        sbA10.append((Object) C59565TsU.A00(AbstractC36440HSv.A00(j)));
        AnonymousClass001.A1G(sbA10);
        return AnonymousClass001.A0a(C59565TsU.A00(AbstractC56224RyX.A03(j)), sbA10);
    }

    public boolean equals(Object obj) {
        return (obj instanceof TGL) && this.A00 == ((TGL) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return A00(this.A00);
    }
}
