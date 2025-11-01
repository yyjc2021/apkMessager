package p000X;

/* loaded from: classes6.dex */
public final class CZF {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZF) {
                CZF czf = (CZF) obj;
                if (this.A04 != czf.A04 || this.A02 != czf.A02 || this.A00 != czf.A00 || this.A05 != czf.A05 || this.A03 != czf.A03 || this.A01 != czf.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((this.A04 * 31) + this.A02) * 31) + this.A00) * 31) + this.A05) * 31) + this.A03) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("QuickReplyBackgroundGradientColors(startColorDark=");
        sbA0k.append(this.A04);
        sbA0k.append(", midColorDark=");
        sbA0k.append(this.A02);
        sbA0k.append(", endColorDark=");
        sbA0k.append(this.A00);
        sbA0k.append(", startColorLight=");
        sbA0k.append(this.A05);
        sbA0k.append(", midColorLight=");
        sbA0k.append(this.A03);
        sbA0k.append(", endColorLight=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
