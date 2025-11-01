package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.0rF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21190rF {
    public Integer A00;
    public InterfaceC24730yV A01;

    static {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21190rF) {
                C21190rF c21190rF = (C21190rF) obj;
                if (this.A00 != c21190rF.A00 || !C24750yX.areEqual(this.A01, c21190rF.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iHashCode;
        Integer num = this.A00;
        if (num == null) {
            iHashCode = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "IN";
                    break;
                case 2:
                    str = "OUT";
                    break;
                default:
                    str = "INVARIANT";
                    break;
            }
            iHashCode = str.hashCode() + iIntValue;
        }
        int i = iHashCode * 31;
        InterfaceC24730yV interfaceC24730yV = this.A01;
        return i + (interfaceC24730yV != null ? interfaceC24730yV.hashCode() : 0);
    }

    public String toString() {
        int iIntValue;
        StringBuilder sbA0k;
        String str;
        Integer num = this.A00;
        if (num == null || (iIntValue = num.intValue()) == -1) {
            return "*";
        }
        if (iIntValue == 0) {
            return String.valueOf(this.A01);
        }
        if (iIntValue == 1) {
            sbA0k = AnonymousClass001.A0k();
            str = "in ";
        } else {
            if (iIntValue != 2) {
                throw new C0zg();
            }
            sbA0k = AnonymousClass001.A0k();
            str = "out ";
        }
        sbA0k.append(str);
        return AnonymousClass001.A0b(this.A01, sbA0k);
    }
}
