package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TFw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58441TFw {
    public Integer A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    public C58441TFw() {
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 1);
        this.A00 = num;
        this.A03 = true;
        this.A02 = true;
        this.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58441TFw) {
                C58441TFw c58441TFw = (C58441TFw) obj;
                if (this.A00 != c58441TFw.A00 || this.A02 != c58441TFw.A02 || this.A01 != c58441TFw.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "SecureOn";
                break;
            case 2:
                str = "SecureOff";
                break;
            default:
                str = "Inherit";
                break;
        }
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01((str.hashCode() + iIntValue) * 31, this.A03), this.A02), this.A01);
    }
}
