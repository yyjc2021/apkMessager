package p000X;

import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import java.util.Map;

/* renamed from: X.2Xh */
/* loaded from: classes2.dex */
public final class C52862Xh extends C4ED {
    @Override // p000X.C4ED
    public String A00() {
        return "messenger_recipient_message_count_greater_or_equal";
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0028  */
    @Override // p000X.C4ED
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(Boolean bool, Long l, String str, Map map) {
        int iIntValue;
        if (l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        if (jLongValue < 0) {
            return false;
        }
        String strA00 = (String) (map != null ? map.get("messenger_recipient_message_count") : null);
        if (strA00 != null) {
            Integer numA0e = AbstractC18180ln.A0e(strA00);
            iIntValue = numA0e == null ? numA0e.intValue() : 0;
        } else {
            InterstitialTriggerContext interstitialTriggerContext = AbstractC140736iB.A00;
            if (interstitialTriggerContext != null) {
                strA00 = interstitialTriggerContext.A00("messenger_recipient_message_count");
                Integer numA0e2 = AbstractC18180ln.A0e(strA00);
                if (numA0e2 == null) {
                }
            }
        }
        return ((long) iIntValue) > jLongValue;
    }
}
