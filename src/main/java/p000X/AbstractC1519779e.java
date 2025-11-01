package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: X.79e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1519779e {
    public void A01(QuickPromotionDefinition quickPromotionDefinition) {
    }

    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        String strA00;
        InterstitialTriggerContext interstitialTriggerContext2;
        InterstitialTriggerContext interstitialTriggerContext3;
        String str;
        String strA002;
        String str2;
        InterstitialTriggerContext interstitialTriggerContext4;
        String str3;
        if (this instanceof C5k9) {
            C24750yX.A0G(contextualFilter, 1);
            if (interstitialTrigger == null || (interstitialTriggerContext4 = interstitialTrigger.A01) == null || (str3 = contextualFilter._value) == null || str3.length() == 0) {
                return false;
            }
            return Boolean.parseBoolean(interstitialTriggerContext4.A00("thread_is_community_chat"));
        }
        if (this instanceof C5k2) {
            C24750yX.A0G(contextualFilter, 1);
            if (interstitialTrigger == null || (interstitialTriggerContext3 = interstitialTrigger.A01) == null || (str2 = contextualFilter._value) == null || str2.length() == 0) {
                return false;
            }
            strA002 = AbstractC165597oP.A00(200);
        } else {
            if (!(this instanceof C5k3)) {
                if (this instanceof C119425k6) {
                    C24750yX.A0G(contextualFilter, 1);
                    if (interstitialTrigger == null || (interstitialTriggerContext2 = interstitialTrigger.A01) == null) {
                        return false;
                    }
                    return C24750yX.areEqual(contextualFilter._value, interstitialTriggerContext2.A00("thread_type"));
                }
                if (this instanceof C119405k4) {
                    C119405k4 c119405k4 = (C119405k4) this;
                    boolean zA0Q = C24750yX.A0Q(0, quickPromotionDefinition, contextualFilter);
                    if (interstitialTrigger == null || interstitialTrigger.A01 == null || (strA00 = AbstractC47352Mgg.A00(interstitialTrigger, quickPromotionDefinition._promotionId)) == null || strA00.length() == 0 || C273418w.A0B(c119405k4.A00).Atr(AbstractC121185nL.A01(strA00), 0) >= Integer.parseInt(contextualFilter._value)) {
                        return false;
                    }
                    return zA0Q;
                }
                if (!(this instanceof C154897La)) {
                    C24750yX.A0I(quickPromotionDefinition, contextualFilter);
                    return A03(contextualFilter, quickPromotionDefinition);
                }
                C24750yX.A0G(contextualFilter, 1);
                String str4 = contextualFilter._value;
                if (!AbstractC18130li.A0Q(str4) && interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
                    String strA003 = interstitialTriggerContext.A00("post_content");
                    if (!AbstractC18130li.A0Q(strA003)) {
                        try {
                            return Pattern.compile(str4, 2).matcher(strA003).find();
                        } catch (PatternSyntaxException unused) {
                        }
                    }
                }
                return false;
            }
            C24750yX.A0G(contextualFilter, 1);
            if (interstitialTrigger == null || (interstitialTriggerContext3 = interstitialTrigger.A01) == null || (str = contextualFilter._value) == null || str.length() == 0) {
                return false;
            }
            strA002 = "is_viewer_group_creator";
        }
        return Boolean.parseBoolean(interstitialTriggerContext3.A00(strA002)) == Boolean.parseBoolean(contextualFilter._value);
    }

    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        C24310xY c24310xYA00;
        C21070r1 c21070r1;
        boolean zA0V;
        Integer num;
        EnumC124815uB enumC124815uB;
        Integer num2;
        int i;
        int i2;
        if (this instanceof C119435k7) {
            C119435k7 c119435k7 = (C119435k7) this;
            zA0V = true;
            C24750yX.A0G(contextualFilter, 1);
            InterfaceC76673fl interfaceC76673fl = c119435k7.A00.A00.A00;
            FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552));
            C24750yX.A0G(fbUserSessionA08, 1);
            Integer num3 = C1C7.A00;
            C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSessionA08, 98887);
            String str = contextualFilter._value;
            String strA0c = AnonymousClass001.A0c("event_count", contextualFilter.extraData);
            if (strA0c != null) {
                long j = Long.parseLong(strA0c);
                String strA0c2 = AnonymousClass001.A0c("event", contextualFilter.extraData);
                String strA0c3 = AnonymousClass001.A0c("metric", contextualFilter.extraData);
                try {
                    if (strA0c2 == null) {
                        num = C0RG.A0Y;
                    } else {
                        String strA0t = AbstractC93754aD.A0t(strA0c2);
                        if (strA0t.equals("IMPRESSION")) {
                            num = C0RG.A00;
                        } else if (strA0t.equals("PRIMARY_ACTION")) {
                            num = C0RG.A01;
                        } else if (strA0t.equals("SECONDARY_ACTION")) {
                            num = C0RG.A0C;
                        } else if (strA0t.equals("DISMISS_ACTION")) {
                            num = C0RG.A0N;
                        } else {
                            if (!strA0t.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                                throw AnonymousClass001.A0L(strA0t);
                            }
                            num = C0RG.A0Y;
                        }
                    }
                } catch (IllegalArgumentException unused) {
                    num = C0RG.A0Y;
                }
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    enumC124815uB = EnumC124815uB.A04;
                } else if (iIntValue == 1) {
                    enumC124815uB = EnumC124815uB.A05;
                } else if (iIntValue == 2) {
                    enumC124815uB = EnumC124815uB.A06;
                } else if (iIntValue == 3) {
                    enumC124815uB = EnumC124815uB.A03;
                }
                try {
                    if (strA0c3 == null) {
                        num2 = C0RG.A0Y;
                    } else {
                        String strA0t2 = AbstractC93754aD.A0t(strA0c3);
                        if (strA0t2.equals("SECONDS_SINCE_GREATER_THAN")) {
                            num2 = C0RG.A00;
                        } else if (strA0t2.equals("SECONDS_SINCE_LESS_THAN")) {
                            num2 = C0RG.A01;
                        } else if (strA0t2.equals("COUNT_AT_LEAST")) {
                            num2 = C0RG.A0C;
                        } else if (strA0t2.equals("COUNT_AT_MOST")) {
                            num2 = C0RG.A0N;
                        } else {
                            if (!strA0t2.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                                throw AnonymousClass001.A0L(strA0t2);
                            }
                            num2 = C0RG.A0Y;
                        }
                    }
                } catch (IllegalArgumentException unused2) {
                    num2 = C0RG.A0Y;
                }
                int iIntValue2 = num2.intValue();
                if (iIntValue2 != 0) {
                    if (iIntValue2 == 1) {
                        C124835uD c124835uD = (C124835uD) C273418w.A0D(((C124825uC) c29931Lm.get()).A00);
                        i2 = ((C273418w.A00(c119435k7.A01) - C18O.A06(C18N.A0Q(c124835uD.A00), C124835uD.A01(c124835uD, C124825uC.A00(enumC124815uB), str))) > (j * 1000) ? 1 : ((C273418w.A00(c119435k7.A01) - C18O.A06(C18N.A0Q(c124835uD.A00), C124835uD.A01(c124835uD, C124825uC.A00(enumC124815uB), str))) == (j * 1000) ? 0 : -1));
                    } else if (iIntValue2 == 2) {
                        i = (((C124825uC) c29931Lm.get()).A01(enumC124815uB, str) > j ? 1 : (((C124825uC) c29931Lm.get()).A01(enumC124815uB, str) == j ? 0 : -1));
                    } else if (iIntValue2 == 3) {
                        i2 = (((C124825uC) c29931Lm.get()).A01(enumC124815uB, str) > j ? 1 : (((C124825uC) c29931Lm.get()).A01(enumC124815uB, str) == j ? 0 : -1));
                    }
                    if (i2 > 0) {
                        return false;
                    }
                } else {
                    C124835uD c124835uD2 = (C124835uD) C273418w.A0D(((C124825uC) c29931Lm.get()).A00);
                    i = ((C273418w.A00(c119435k7.A01) - C18O.A06(C18N.A0Q(c124835uD2.A00), C124835uD.A01(c124835uD2, C124825uC.A00(enumC124815uB), str))) > (j * 1000) ? 1 : ((C273418w.A00(c119435k7.A01) - C18O.A06(C18N.A0Q(c124835uD2.A00), C124835uD.A01(c124835uD2, C124825uC.A00(enumC124815uB), str))) == (j * 1000) ? 0 : -1));
                }
                return i >= 0;
            }
            return contextualFilter._passIfNotSupported;
        }
        if (!(this instanceof C119275jn)) {
            if (!(this instanceof C7LZ) || (c24310xYA00 = C24310xY.A04.A00()) == null || (c21070r1 = c24310xYA00.A00) == null) {
                return false;
            }
            C0v3 c0v3A05 = c21070r1.A05();
            C20590qA.A00(c0v3A05);
            return C20390pk.A01(c0v3A05, false).A04();
        }
        C119275jn c119275jn = (C119275jn) this;
        zA0V = C24750yX.A0V(quickPromotionDefinition, contextualFilter);
        InterfaceC76673fl interfaceC76673fl2 = c119275jn.A00.A00.A00;
        if (C273418w.A00(c119275jn.A01) < ((C124825uC) AbstractC29061Hl.A05(interfaceC76673fl2, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl2, 65552)), 98887)).A02(quickPromotionDefinition, EnumC124815uB.A04) + (Long.parseLong(contextualFilter._value) * 1000)) {
            return false;
        }
        return zA0V;
    }
}
