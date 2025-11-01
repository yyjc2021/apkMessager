package p000X;

import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import java.util.Map;

/* renamed from: X.2XZ */
/* loaded from: classes2.dex */
public final class C2XZ extends C4ED {
    @Override // p000X.C4ED
    public String A00() {
        return "messenger_thread_is_meta_ai_chat";
    }

    @Override // p000X.C4ED
    public boolean A01(Boolean bool, Long l, String str, Map map) {
        Object objA00;
        if (map == null || (objA00 = map.get("thread_id")) == null) {
            InterstitialTriggerContext interstitialTriggerContext = AbstractC140736iB.A00;
            objA00 = interstitialTriggerContext != null ? interstitialTriggerContext.A00("thread_id") : null;
        }
        C272118f.A01(67762);
        return C24750yX.areEqual(Boolean.valueOf(C24750yX.areEqual(objA00, C34781ei.A0E(C1BN.A00()))), bool);
    }
}
