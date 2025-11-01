package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143026mR extends C0JW implements InterfaceC118405he {
    public final Integer A00;
    public final boolean A01;
    public final Integer A02;

    @NeverInline
    public C143026mR(Integer num, Integer num2, boolean z) {
        C24750yX.A0G(num, 1);
        this.A00 = num;
        this.A01 = z;
        this.A02 = num2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C143026mR) {
                C143026mR c143026mR = (C143026mR) obj;
                if (this.A00 != c143026mR.A00 || this.A01 != c143026mR.A01 || this.A02 != c143026mR.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        String str2;
        int iHashCode;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "VIEW_ONCE";
                break;
            case 2:
                str = "ALLOW_REPLAY";
                break;
            case 3:
                str = "KEEP_IN_CHAT";
                break;
            default:
                str = "NONE";
                break;
        }
        int iA01 = AbstractC56782gY.A01((str.hashCode() + iIntValue) * 31, this.A01);
        Integer num = this.A02;
        if (num == null) {
            iHashCode = 0;
        } else {
            int iIntValue2 = num.intValue();
            switch (iIntValue2) {
                case 1:
                    str2 = "MESSAGE_OPENED";
                    break;
                case 2:
                    str2 = "SCREENSHOT";
                    break;
                default:
                    str2 = "NO_ACTION";
                    break;
            }
            iHashCode = str2.hashCode() + iIntValue2;
        }
        return iA01 + iHashCode;
    }
}
