package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.6Dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130816Dl extends C0JW implements InterfaceC118405he {
    public final Integer A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;

    public C130816Dl(Integer num, String str, boolean z, boolean z2) {
        C24750yX.A0G(num, 2);
        this.A02 = z;
        this.A00 = num;
        this.A01 = str;
        this.A03 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130816Dl) {
                C130816Dl c130816Dl = (C130816Dl) obj;
                if (this.A02 != c130816Dl.A02 || this.A00 != c130816Dl.A00 || !C24750yX.areEqual(this.A01, c130816Dl.A01) || this.A03 != c130816Dl.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA02 = AbstractC56782gY.A02(this.A02) * 31;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "UNLOADED";
                break;
            case 2:
                str = "FAILED";
                break;
            case 3:
                str = "NONE";
                break;
            case 4:
                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                break;
            default:
                str = "LOADED";
                break;
        }
        return ((((iA02 + str.hashCode() + iIntValue) * 31) + this.A01.hashCode()) * 31) + AbstractC56782gY.A02(this.A03);
    }
}
