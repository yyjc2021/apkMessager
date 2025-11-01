package p000X;

import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import java.util.Map;

/* renamed from: X.2Xe */
/* loaded from: classes2.dex */
public final class C52842Xe extends C4ED {
    @Override // p000X.C4ED
    public String A00() {
        return "messenger_max_group_thread_participants_size";
    }

    @Override // p000X.C4ED
    public boolean A01(Boolean bool, Long l, String str, Map map) {
        InterstitialTriggerContext interstitialTriggerContext;
        if (l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        if (jLongValue < 0 || (interstitialTriggerContext = AbstractC140736iB.A00) == null) {
            return false;
        }
        int iA03 = C18P.A03(AbstractC18180ln.A0e(interstitialTriggerContext.A00("target_group_size")));
        String strValueOf = String.valueOf(iA03);
        InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("MessengerMaxGroupThreadParticipantsSizeFilterMTVPredicate", 616637139);
        interfaceC09250JqACl.A8c("participantsSize", strValueOf);
        interfaceC09250JqACl.report();
        return iA03 <= ((int) jLongValue);
    }
}
