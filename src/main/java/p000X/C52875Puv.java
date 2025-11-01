package p000X;

/* renamed from: X.Puv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52875Puv {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C52875Puv)) {
                C52875Puv c52875Puv = (C52875Puv) obj;
                if (this.A08 != c52875Puv.A08 || this.A07 != c52875Puv.A07 || this.A04 != c52875Puv.A04 || this.A05 != c52875Puv.A05 || this.A06 != c52875Puv.A06 || this.A00 != c52875Puv.A00 || this.A01 != c52875Puv.A01 || this.A02 != c52875Puv.A02 || this.A03 != c52875Puv.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((this.A08 ? 1 : 0) * 31) + (this.A07 ? 1 : 0)) * 31) + this.A04) * 31 * 31 * 31 * 31) + (this.A05 ? 1 : 0)) * 31) + (this.A06 ? 1 : 0)) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03;
    }

    public String toString() {
        StringBuilder sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append("(");
        if (this.A08) {
            sbA0p.append("launchSingleTop ");
        }
        if (this.A07) {
            sbA0p.append("restoreState ");
        }
        int i = this.A00;
        if (i != -1 || this.A01 != -1 || this.A02 != -1 || this.A03 != -1) {
            sbA0p.append("anim(enterAnim=0x");
            C18N.A1Q(sbA0p, i);
            sbA0p.append(" exitAnim=0x");
            C18N.A1Q(sbA0p, this.A01);
            sbA0p.append(" popEnterAnim=0x");
            C18N.A1Q(sbA0p, this.A02);
            sbA0p.append(" popExitAnim=0x");
            C18N.A1Q(sbA0p, this.A03);
            sbA0p.append(")");
        }
        return C24750yX.A03(sbA0p);
    }
}
