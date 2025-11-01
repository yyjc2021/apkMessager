package p000X;

/* loaded from: classes8.dex */
public final class JZL {
    public final EnumC39714Itj A00;
    public final int A01;
    public final String A02;
    public final boolean A03;

    public JZL(String str, EnumC39714Itj enumC39714Itj, int i, boolean z) {
        this.A00 = enumC39714Itj;
        this.A02 = str;
        this.A03 = z;
        this.A01 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZL) {
                JZL jzl = (JZL) obj;
                if (this.A00 != jzl.A00 || !C24750yX.areEqual(this.A02, jzl.A02) || this.A03 != jzl.A03 || this.A01 != jzl.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((C18N.A06(this.A00) + C18P.A05(this.A02)) * 31, this.A03) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ZeroBalanceStateResult(state=");
        sbA0k.append(this.A00);
        sbA0k.append(", joinId=");
        sbA0k.append(this.A02);
        sbA0k.append(", isVerified=");
        sbA0k.append(this.A03);
        sbA0k.append(", carrierId=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }
}
