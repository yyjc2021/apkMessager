package p000X;

/* renamed from: X.BRs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23941BRs extends C0JW {

    /* renamed from: $t */
    public final int f1065$t;
    public int A00;
    public final String A01;

    public C23941BRs(int i, String str, int i2) {
        this.f1065$t = i2;
        if (1 - i2 != 0) {
            C24750yX.A0G(str, 2);
        }
        this.A00 = i;
        this.A01 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f1065$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (!(obj instanceof C23941BRs)) {
                    return false;
                }
                C23941BRs c23941BRs = (C23941BRs) obj;
                return c23941BRs.f1065$t == i && C24750yX.areEqual(this.A01, c23941BRs.A01) && this.A00 == c23941BRs.A00;
            case 1:
                if (this == obj) {
                    return true;
                }
                i2 = 1;
                if (!(obj instanceof C23941BRs)) {
                    return false;
                }
                C23941BRs c23941BRs2 = (C23941BRs) obj;
                return c23941BRs2.f1065$t == i2 && this.A00 == c23941BRs2.A00 && C24750yX.areEqual(this.A01, c23941BRs2.A01);
            case 2:
                if (this == obj) {
                    return true;
                }
                i2 = 2;
                if (!(obj instanceof C23941BRs)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (!(obj instanceof C23941BRs)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i2 = 4;
                if (!(obj instanceof C23941BRs)) {
                }
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i = 5;
                if (!(obj instanceof C23941BRs)) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA03;
        int iHashCode;
        switch (this.f1065$t) {
            case 1:
            case 2:
            case 4:
                iA03 = this.A00 * 31;
                iHashCode = this.A01.hashCode();
                break;
            case 3:
            default:
                iA03 = AbstractC93734aB.A03(this.A01);
                iHashCode = this.A00;
                break;
        }
        return iA03 + iHashCode;
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        switch (this.f1065$t) {
            case 2:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("ImmersiveContextLines(size=");
                sbA0k.append(this.A00);
                str = ", subtitle=";
                break;
            case 3:
            default:
                return super.toString();
            case 4:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("PurchasePriceCurrencyAmount(amountInHundredths=");
                sbA0k.append(this.A00);
                str = ", currency=";
                break;
        }
        sbA0k.append(str);
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }

    public C23941BRs(String str, int i, int i2) {
        this.f1065$t = i2;
        switch (i2) {
            case 0:
            case 3:
                C24750yX.A0G(str, 1);
                break;
        }
        this.A01 = str;
        this.A00 = i;
    }
}
