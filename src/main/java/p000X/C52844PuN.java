package p000X;

/* renamed from: X.PuN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52844PuN {
    public int A00;

    public boolean equals(Object obj) {
        return (obj instanceof C52844PuN) && this.A00 == ((C52844PuN) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        int i = this.A00;
        return i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
    }
}
