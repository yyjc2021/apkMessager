package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* loaded from: classes6.dex */
public final class BVr extends C0JW implements InterfaceC30046E6j {
    public static final AnonymousClass289 A06;
    public long A00;
    public EnumC182918jA A01;
    public Integer A02;
    public Long A03;
    public String A04;
    public String A05;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A06 = new AnonymousClass289(BVr.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVr) {
                BVr bVr = (BVr) obj;
                if (this.A01 != bVr.A01 || this.A00 != bVr.A00 || !C24750yX.areEqual(this.A05, bVr.A05) || !C24750yX.areEqual(this.A03, bVr.A03) || !C24750yX.areEqual(this.A04, bVr.A04) || this.A02 != bVr.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04 = 0;
        int iA042 = (((AnonymousClass001.A04(this.A05, AbstractC22364AkP.A00(this.A00, C18N.A06(this.A01))) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A04)) * 31;
        Integer num = this.A02;
        if (num != null) {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "PARTICIPATION_REQUEST_REQUIRED";
                    break;
                case 2:
                    str = "PARTICIPATION_REQUEST_PENDING";
                    break;
                default:
                    str = "CAN_PARTICIPATE";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue);
        }
        return iA042 + iA04;
    }
}
