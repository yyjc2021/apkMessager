package p000X;

/* loaded from: classes8.dex */
public final class JAM {
    public long A00;
    public long A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAM) {
                JAM jam = (JAM) obj;
                if (this.A00 != jam.A00 || this.A01 != jam.A01 || this.A02 != jam.A02 || this.A03 != jam.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A01(this.A01, AnonymousClass002.A00(this.A00)), this.A02), this.A03);
        int iA00 = AbstractC56782gY.A00();
        return ((iA01 + iA00) * 31) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Corners(cornerRadius=");
        AbstractC36439HSu.A0t(this.A00, sbA0k);
        sbA0k.append(", elevation=");
        AbstractC36439HSu.A0t(this.A01, sbA0k);
        sbA0k.append(", clipTopLeft=");
        sbA0k.append(this.A02);
        sbA0k.append(", clipTopRight=");
        sbA0k.append(this.A03);
        boolean zA1b = AbstractC36440HSv.A1b(", clipBottomLeft=", sbA0k);
        sbA0k.append(", clipBottomRight=");
        return AbstractC36440HSv.A0i(sbA0k, zA1b);
    }
}
