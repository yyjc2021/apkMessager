package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Lzm */
/* loaded from: classes9.dex */
public final class C46417Lzm extends AbstractC1519779e {
    public static final void A00(Map map) {
        InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("MessengerMinGroupThreadParticipantsSizeFilterPredicate", 616637139);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            interfaceC09250JqACl.A8c(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        interfaceC09250JqACl.report();
    }

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String strA00;
        String str;
        C03R c03rA17;
        InterstitialTriggerContext interstitialTriggerContext;
        String str2;
        boolean zA0Q = C24750yX.A0Q(0, quickPromotionDefinition, contextualFilter);
        if (interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
            str = contextualFilter._value;
            strA00 = AbstractC165597oP.A00(538);
            if (str != null && str.length() != 0) {
                try {
                    if (Long.parseLong(str) > 0) {
                        String strA002 = interstitialTriggerContext.A00("target_user_ids");
                        if (strA002.length() == 0) {
                            c03rA17 = C18N.A17("participant_ids", LigerHttpResponseHandler.DEFAULT_REASON);
                        } else {
                            for (String str3 : AbstractC93764aE.A1M(strA002, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) {
                                if (AbstractC29281Ij.A09(str3)) {
                                    str2 = "participant_id";
                                } else {
                                    int iA03 = AbstractC44810L6p.A03(str3, zA0Q ? 1 : 0);
                                    int i = 0;
                                    boolean z = false;
                                    while (i <= iA03) {
                                        int i2 = iA03;
                                        if (!z) {
                                            i2 = i;
                                        }
                                        boolean zA1K = AbstractC93764aE.A1K(str3, i2);
                                        if (z) {
                                            if (!zA1K) {
                                                break;
                                            }
                                            iA03--;
                                        } else if (zA1K) {
                                            i++;
                                        } else {
                                            z = true;
                                        }
                                    }
                                    if (Long.parseLong(AbstractC93754aD.A0o(iA03, i, str3)) <= 0) {
                                        str2 = "participant_id_trimmed";
                                    }
                                }
                                c03rA17 = C18N.A17(str2, "blank");
                            }
                            int length = AbstractC93744aC.A0x(strA002, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0).toArray(new String[0]).length;
                            A00(AbstractC93754aD.A0y(strA00, contextualFilter._value, C18N.A17("participant_size", String.valueOf(length))));
                            if (length >= Integer.parseInt(contextualFilter._value)) {
                                return zA0Q;
                            }
                        }
                    }
                } catch (NullPointerException | NumberFormatException unused) {
                }
                A00(C03S.A01(c03rA17));
                break;
            }
            return false;
        }
        strA00 = "trigger_context";
        str = StrictModeDI.empty;
        c03rA17 = C18N.A17(strA00, str);
        A00(C03S.A01(c03rA17));
        return false;
    }
}
