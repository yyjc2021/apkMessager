package p000X;

/* loaded from: classes11.dex */
public final class Sl8 {
    public int A00;
    public long A01;
    public long A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Sl8) {
                long j = this.A02;
                Sl8 sl8 = (Sl8) obj;
                long j2 = sl8.A02;
                C57306Skt[] c57306SktArr = C58567TSv.A02;
                if (j != j2 || this.A01 != sl8.A01 || this.A00 != sl8.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A02;
        C57306Skt[] c57306SktArr = C58567TSv.A02;
        return AnonymousClass002.A01(this.A01, AnonymousClass002.A00(j)) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Placeholder(width=");
        AbstractC56225RyY.A19(this.A02, sbA0k);
        sbA0k.append(", height=");
        AbstractC56225RyY.A19(this.A01, sbA0k);
        sbA0k.append(", placeholderVerticalAlign=");
        int i = this.A00;
        return AnonymousClass001.A0a(i == 1 ? "AboveBaseline" : i == 2 ? "Top" : i == 3 ? "Bottom" : i == 4 ? "Center" : i == 5 ? "TextTop" : i == 6 ? "TextBottom" : i == 7 ? "TextCenter" : "Invalid", sbA0k);
    }
}
