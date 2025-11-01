package p000X;

import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import java.util.Map;

/* renamed from: X.2XY */
/* loaded from: classes2.dex */
public final class C2XY extends C4ED {
    @Override // p000X.C4ED
    public String A00() {
        return "messenger_thread_is_pinnable";
    }

    @Override // p000X.C4ED
    public boolean A01(Boolean bool, Long l, String str, Map map) {
        Object objA00;
        String str2;
        if (map == null || (objA00 = map.get("thread_is_pinnable")) == null) {
            InterstitialTriggerContext interstitialTriggerContext = AbstractC140736iB.A00;
            objA00 = interstitialTriggerContext != null ? interstitialTriggerContext.A00("thread_is_pinnable") : null;
        }
        if (!(objA00 instanceof String) || (str2 = (String) objA00) == null) {
            return false;
        }
        return C24750yX.areEqual(Boolean.valueOf(Boolean.parseBoolean(str2)), bool);
    }
}
