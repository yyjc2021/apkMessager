package p000X;

/* loaded from: classes6.dex */
public final class CZE {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZE) {
                CZE cze = (CZE) obj;
                if (this.A05 != cze.A05 || this.A04 != cze.A04 || this.A03 != cze.A03 || this.A01 != cze.A01 || this.A00 != cze.A00 || this.A02 != cze.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((this.A05 * 31) + this.A04) * 31) + this.A03) * 31) + this.A01) * 31) + this.A00) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DotConfig(smallDotSizeDp=");
        sbA0k.append(this.A05);
        sbA0k.append(", mediumDotSizeDp=");
        sbA0k.append(this.A04);
        sbA0k.append(", largeDotSizeDp=");
        sbA0k.append(this.A03);
        sbA0k.append(", dotSpacingDp=");
        sbA0k.append(this.A01);
        sbA0k.append(", activeDotColor=");
        sbA0k.append(this.A00);
        sbA0k.append(", inactiveDotColor=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
