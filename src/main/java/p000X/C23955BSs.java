package p000X;

import java.util.List;
import java.util.UUID;

/* renamed from: X.BSs */
/* loaded from: classes6.dex */
public final class C23955BSs extends C0JW {

    /* renamed from: $t */
    public final int f1090$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23955BSs(int i) {
        this();
        this.f1090$t = i;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f1090$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23955BSs)) {
                    return false;
                }
                C23955BSs c23955BSs = (C23955BSs) obj;
                if (c23955BSs.f1090$t != 0 || !C24750yX.areEqual(this.A04, c23955BSs.A04) || !C24750yX.areEqual(this.A00, c23955BSs.A00) || !C24750yX.areEqual(this.A02, c23955BSs.A02) || !C24750yX.areEqual(this.A01, c23955BSs.A01)) {
                    return false;
                }
                obj2 = this.A03;
                obj3 = c23955BSs.A03;
                break;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23955BSs)) {
                    return false;
                }
                C23955BSs c23955BSs2 = (C23955BSs) obj;
                if (c23955BSs2.f1090$t != 1 || this.A01 != c23955BSs2.A01 || !C24750yX.areEqual(this.A04, c23955BSs2.A04) || this.A03 != c23955BSs2.A03 || !C24750yX.areEqual(this.A00, c23955BSs2.A00)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = c23955BSs2.A02;
                break;
                break;
            default:
                return super.equals(obj);
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        String str;
        int iA04;
        switch (this.f1090$t) {
            case 0:
                return C18N.A07(this.A03, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A00, C18P.A05(this.A04) * 31))));
            case 1:
                int iA06 = (C18N.A06(this.A01) + C18P.A05(this.A04)) * 31;
                Number number = (Number) this.A03;
                if (number == null) {
                    iA04 = 0;
                } else {
                    int iIntValue = number.intValue();
                    switch (iIntValue) {
                        case 1:
                            str = "WifiDirect";
                            break;
                        case 2:
                            str = "WifiDirectClient";
                            break;
                        case 3:
                            str = "LocalWifi";
                            break;
                        case 4:
                            str = "WiredTcp";
                            break;
                        case 5:
                            str = "MockedTcp";
                            break;
                        default:
                            str = "SoftAp";
                            break;
                    }
                    iA04 = AbstractC22353AkE.A04(str, iIntValue);
                }
                return ((((iA06 + iA04) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A02);
            default:
                return super.hashCode();
        }
    }

    public C23955BSs(String str, List list, List list2, List list3, List list4) {
        this.f1090$t = 0;
        this.A04 = str;
        this.A00 = list;
        this.A02 = list2;
        this.A01 = list3;
        this.A03 = list4;
    }

    public C23955BSs(EnumC39776Iuj enumC39776Iuj, Integer num, String str, UUID uuid, UUID uuid2) {
        this.f1090$t = 1;
        C24750yX.A0G(enumC39776Iuj, 1);
        this.A01 = enumC39776Iuj;
        this.A04 = str;
        this.A03 = num;
        this.A00 = uuid;
        this.A02 = uuid2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C23955BSs() {
        this.f1090$t = 0;
        C17700kr c17700kr = C17700kr.A00;
        this((String) null, c17700kr, c17700kr, c17700kr, c17700kr);
    }
}
