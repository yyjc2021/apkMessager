package p000X;

import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import java.util.Map;

/* renamed from: X.2Xi */
/* loaded from: classes2.dex */
public final class C52872Xi extends C4ED {
    @Override // p000X.C4ED
    public String A00() {
        return "messenger_check_friendship_status_with_one_to_one_thread_participant";
    }

    @Override // p000X.C4ED
    public boolean A01(Boolean bool, Long l, String str, Map map) {
        if (l == null) {
            return false;
        }
        int iLongValue = (int) l.longValue();
        String strA00 = AbstractC93724aA.A00(14);
        String strA002 = (String) (map != null ? map.get(strA00) : null);
        if (strA002 == null) {
            InterstitialTriggerContext interstitialTriggerContext = AbstractC140736iB.A00;
            if (interstitialTriggerContext == null) {
                return false;
            }
            strA002 = interstitialTriggerContext.A00(strA00);
        }
        return strA002.equals(C24750yX.A03(iLongValue != 0 ? iLongValue != 1 ? iLongValue != 2 ? iLongValue != 3 ? iLongValue != 4 ? EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : EnumC121675o9.CAN_REQUEST : EnumC121675o9.OUTGOING_REQUEST : EnumC121675o9.INCOMING_REQUEST : EnumC121675o9.ARE_FRIENDS : EnumC121675o9.CANNOT_REQUEST));
    }
}
