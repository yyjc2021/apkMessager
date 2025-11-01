package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139876gd extends C0JW implements InterfaceC118405he {
    public final long A00;
    public final InterfaceC138806en A01;
    public final Integer A02;

    @NeverInline
    public C139876gd(InterfaceC138806en interfaceC138806en, Integer num, long j) {
        this.A00 = j;
        this.A01 = interfaceC138806en;
        this.A02 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C139876gd) {
                C139876gd c139876gd = (C139876gd) obj;
                if (this.A00 != c139876gd.A00 || !C24750yX.areEqual(this.A01, c139876gd.A01) || this.A02 != c139876gd.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        long j = this.A00;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        InterfaceC138806en interfaceC138806en = this.A01;
        int iHashCode = 0;
        int iHashCode2 = (i + (interfaceC138806en == null ? 0 : interfaceC138806en.hashCode())) * 31;
        Integer num = this.A02;
        if (num != null) {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "IN_PROGRESS";
                    break;
                case 2:
                    str = "SUCCESS";
                    break;
                case 3:
                    str = "FAILURE";
                    break;
                default:
                    str = "NOT_STARTED";
                    break;
            }
            iHashCode = str.hashCode() + iIntValue;
        }
        return iHashCode2 + iHashCode;
    }
}
