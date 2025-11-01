package p000X;

/* loaded from: classes8.dex */
public final class JAO {
    public int A00;
    public int A01;
    public int A02;
    public EnumC39755IuO A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAO) {
                JAO jao = (JAO) obj;
                if (this.A03 != jao.A03 || this.A01 != jao.A01 || this.A00 != jao.A00 || this.A02 != jao.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((C18N.A06(this.A03) + this.A01) * 31) + this.A00) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ItemConfig(iconShape=");
        sbA0k.append(this.A03);
        sbA0k.append(", iconSizeDp=");
        sbA0k.append(this.A01);
        sbA0k.append(", iconMarginDp=");
        sbA0k.append(this.A00);
        sbA0k.append(", itemMinHeightDp=");
        return AbstractC36440HSv.A0h(sbA0k, this.A02);
    }
}
