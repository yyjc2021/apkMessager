package p000X;

/* loaded from: classes8.dex */
public final class JAJ {
    public int A00;
    public int A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAJ) {
                JAJ jaj = (JAJ) obj;
                if (!C24750yX.areEqual(this.A02, jaj.A02) || this.A01 != jaj.A01 || this.A00 != jaj.A00 || this.A03 != jaj.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AbstractC93734aB.A03(this.A02) + this.A01) * 31) + this.A00) * 31, this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TableCellData(text=");
        sbA0k.append(this.A02);
        sbA0k.append(", rowIndex=");
        sbA0k.append(this.A01);
        sbA0k.append(", columnIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", isHeader=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
