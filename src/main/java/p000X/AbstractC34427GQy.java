package p000X;

import com.facebook.messaging.business.common.calltoaction.model.CTAInformationIdentify;
import com.facebook.messaging.business.common.calltoaction.model.CTAUserConfirmation;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToActionSimpleTarget;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.messaging.business.informationidentify.model.PIISinglePage;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.GQy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34427GQy {
    public static final CallToAction A00(AbstractC38141kx abstractC38141kx) {
        CTAInformationIdentify cTAInformationIdentify;
        PlatformRefParams platformRefParams;
        C3jX c3jXA00;
        C24750yX.A0G(abstractC38141kx, 0);
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("action_open_type"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "id", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "action_title", null);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "action_url", null);
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "native_url", null);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("action_object");
        CallToActionSimpleTarget callToActionSimpleTarget = (abstractC38141kxA0G == null || abstractC38141kxA0G.A0a()) ? null : new CallToActionSimpleTarget(AbstractC93744aC.A0q(abstractC38141kxA0G, "id", null));
        boolean zA1T = AbstractC93744aC.A1T(abstractC38141kx, "is_mutable_by_server", false);
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("user_confirmation");
        CTAUserConfirmation cTAUserConfirmation = abstractC38141kxA0G2 == null ? null : new CTAUserConfirmation(AbstractC93744aC.A0q(abstractC38141kxA0G2, "cancel_button_label", null), AbstractC93744aC.A0q(abstractC38141kxA0G2, "confirmation_message", null), AbstractC93744aC.A0q(abstractC38141kxA0G2, "confirmation_title", null), AbstractC93744aC.A0q(abstractC38141kxA0G2, "continue_button_label", null));
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G("cta_data");
        if (abstractC38141kxA0G3 == null) {
            cTAInformationIdentify = null;
        } else {
            PIISinglePage pIISinglePage = null;
            String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0G3, "form_url", null);
            String strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA0G3, "form_id", null);
            String strA0q7 = AbstractC93744aC.A0q(abstractC38141kxA0G3, "form_color_theme", null);
            String strA0q8 = AbstractC93744aC.A0q(abstractC38141kxA0G3, "form_num_screens", null);
            String strA0q9 = AbstractC93744aC.A0q(abstractC38141kxA0G3, "form_current_screen_index", null);
            if (abstractC38141kxA0G3.A0G("form_first_screen") != null) {
                AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0G3.A0G("form_first_screen");
                ImmutableList immutableListA01 = null;
                String strA0q10 = null;
                if (abstractC38141kxA0G4 != null && (strA0q10 = AbstractC93744aC.A0q(abstractC38141kxA0G4, "screen_title", null)) == null) {
                    strA0q10 = "";
                }
                if (abstractC38141kxA0G4 != null && abstractC38141kxA0G4.A0G("questions") != null) {
                    C77173i9 c77173i9A09 = C0FA.A09(abstractC38141kxA0G4, "questions");
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    Iterator it = c77173i9A09.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) it.next();
                        String strA0q11 = AbstractC93744aC.A0q(abstractC38141kx2, "id", null);
                        if (strA0q11 == null) {
                            strA0q11 = "";
                        }
                        Integer numA00 = JDT.A00(AbstractC93744aC.A0q(abstractC38141kx2, "type", null));
                        String strA0q12 = AbstractC93744aC.A0q(abstractC38141kx2, "title", null);
                        if (strA0q12 == null) {
                            strA0q12 = "";
                        }
                        builderA0x.add((Object) new PIIQuestion(AbstractC57498Sob.A00(AbstractC93744aC.A0q(abstractC38141kx2, "format", null)), numA00, strA0q11, AbstractC93744aC.A0q(abstractC38141kx2, "length", null), AbstractC93744aC.A0q(abstractC38141kx2, "mask", null), AbstractC93744aC.A0q(abstractC38141kx2, "placeholder", null), AbstractC93744aC.A0q(abstractC38141kx2, "subtitle", null), strA0q12));
                    }
                    immutableListA01 = C1C4.A01(builderA0x);
                }
                pIISinglePage = new PIISinglePage(immutableListA01, strA0q10);
            }
            cTAInformationIdentify = new CTAInformationIdentify(pIISinglePage, strA0q7, strA0q9, strA0q6, strA0q8, strA0q5);
        }
        AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kx.A0G("platform_webview_param");
        MessengerWebViewParams messengerWebViewParams = abstractC38141kxA0G5 == null ? null : new MessengerWebViewParams(null, null, C0FA.A00(abstractC38141kxA0G5.A0G("height_ratio")), false, false, false, false, false, false, AbstractC93744aC.A1T(abstractC38141kxA0G5, "hide_share_button", false));
        AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kx.A0G("postback_ref");
        if (abstractC38141kxA0G6 == null) {
            platformRefParams = null;
        } else {
            C0FA.A0J(abstractC38141kxA0G6.A0G("postback_ref_code"), null);
            platformRefParams = new PlatformRefParams(AbstractC93744aC.A0q(abstractC38141kxA0G6, "postback_ref_code_source", null), null);
        }
        String strA0q13 = AbstractC93744aC.A0q(abstractC38141kx, "logging_token", null);
        boolean zA1T2 = AbstractC93744aC.A1T(abstractC38141kx, "is_disabled", false);
        boolean zA1T3 = AbstractC93744aC.A1T(abstractC38141kx, "is_post_handling_enabled", false);
        String strA0q14 = AbstractC93744aC.A0q(abstractC38141kx, "cta_render_style", null);
        if (strA0q == null || strA0q2 == null || (c3jXA00 = AbstractC77843jV.A00(strA0J)) == null) {
            return null;
        }
        EnumC77883jb enumC77883jbA00 = AbstractC121925oa.A00(strA0q14);
        C77873ja c77873ja = new C77873ja();
        c77873ja.A0E = strA0q;
        c77873ja.A0I = strA0q2;
        c77873ja.A00(strA0q3);
        c77873ja.A01(strA0q4);
        c77873ja.A07 = c3jXA00;
        c77873ja.A08 = callToActionSimpleTarget;
        c77873ja.A0L = zA1T;
        c77873ja.A05 = cTAUserConfirmation;
        c77873ja.A0A = messengerWebViewParams;
        c77873ja.A03 = cTAInformationIdentify;
        c77873ja.A09 = platformRefParams;
        c77873ja.A0J = zA1T2;
        c77873ja.A0K = zA1T3;
        c77873ja.A0F = strA0q13;
        c77873ja.A06 = enumC77883jbA00;
        return new CallToAction(c77873ja);
    }

    public static final C2L6 A01(CallToAction callToAction) {
        C2L6 c2l6A0w;
        C2L6 c2l6A0w2;
        C2L6 c2l6A0w3;
        C2L6 c2l6A0w4;
        C24750yX.A0G(callToAction, 0);
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w5.A0r("id", callToAction.A0E);
        c2l6A0w5.A0r("action_title", callToAction.A0I);
        c2l6A0w5.A0r("action_url", ECH.A10(null, callToAction.A00));
        c2l6A0w5.A0r("native_url", ECH.A10(null, callToAction.A01));
        C3jX c3jX = callToAction.A07;
        c2l6A0w5.A0r("action_open_type", c3jX != null ? c3jX.name() : null);
        CallToActionSimpleTarget callToActionSimpleTarget = callToAction.A08;
        if (callToActionSimpleTarget != null) {
            c2l6A0w = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w.A0r("id", callToActionSimpleTarget.A00);
        } else {
            c2l6A0w = null;
        }
        c2l6A0w5.A0i(c2l6A0w, "action_object");
        c2l6A0w5.A0s("is_mutable_by_server", callToAction.A0K);
        c2l6A0w5.A0s("is_disabled", callToAction.A0J);
        c2l6A0w5.A0s("is_post_handling_enabled", callToAction.A0L);
        CTAUserConfirmation cTAUserConfirmation = callToAction.A05;
        if (cTAUserConfirmation == null) {
            c2l6A0w2 = null;
        } else {
            c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w2.A0r("confirmation_title", cTAUserConfirmation.A02);
            c2l6A0w2.A0r("confirmation_message", cTAUserConfirmation.A01);
            c2l6A0w2.A0r("continue_button_label", cTAUserConfirmation.A03);
            c2l6A0w2.A0r("cancel_button_label", cTAUserConfirmation.A00);
        }
        c2l6A0w5.A0i(c2l6A0w2, "user_confirmation");
        CTAInformationIdentify cTAInformationIdentify = callToAction.A03;
        C2L6 c2l6A0w6 = null;
        if (cTAInformationIdentify != null) {
            c2l6A0w6 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w6.A0r("form_url", cTAInformationIdentify.A05);
            c2l6A0w6.A0r("form_id", cTAInformationIdentify.A03);
            c2l6A0w6.A0r("form_color_theme", cTAInformationIdentify.A01);
            c2l6A0w6.A0r("form_num_screens", cTAInformationIdentify.A04);
            c2l6A0w6.A0r("form_current_screen_index", cTAInformationIdentify.A02);
            PIISinglePage pIISinglePage = cTAInformationIdentify.A00;
            if (pIISinglePage != null) {
                C2L6 c2l6A0w7 = AbstractC93734aB.A0w(c38941mF);
                c2l6A0w7.A0r("screen_title", pIISinglePage.A01);
                ImmutableList immutableList = pIISinglePage.A00;
                if (immutableList != null) {
                    C77173i9 c77173i9 = new C77173i9(c38941mF);
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        PIIQuestion pIIQuestion = (PIIQuestion) c4ggA0e.next();
                        C2L6 c2l6A0w8 = AbstractC93734aB.A0w(c38941mF);
                        c2l6A0w8.A0r("id", pIIQuestion.A02);
                        Integer num = pIIQuestion.A01;
                        if (num != null) {
                            c2l6A0w8.A0r("type", JDU.A00(num));
                        }
                        c2l6A0w8.A0r("title", pIIQuestion.A07);
                        c2l6A0w8.A0r("placeholder", pIIQuestion.A05);
                        c2l6A0w8.A0r("subtitle", pIIQuestion.A06);
                        c2l6A0w8.A0r("length", pIIQuestion.A03);
                        Integer num2 = pIIQuestion.A00;
                        if (num2 != null) {
                            c2l6A0w8.A0r("format", TI3.A01(num2));
                        }
                        c2l6A0w8.A0r("mask", pIIQuestion.A04);
                        c77173i9.A0h(c2l6A0w8);
                    }
                    c2l6A0w7.A0i(c77173i9, "questions");
                }
            }
        }
        c2l6A0w5.A0i(c2l6A0w6, "cta_data");
        MessengerWebViewParams messengerWebViewParams = callToAction.A0A;
        if (messengerWebViewParams == null) {
            c2l6A0w3 = null;
        } else {
            c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w3.A0l("height_ratio", messengerWebViewParams.A00);
            c2l6A0w3.A0s("hide_share_button", messengerWebViewParams.A09);
        }
        c2l6A0w5.A0i(c2l6A0w3, "platform_webview_param");
        PlatformRefParams platformRefParams = callToAction.A09;
        if (platformRefParams == null) {
            c2l6A0w4 = null;
        } else {
            c2l6A0w4 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w4.A0r("postback_ref_code", platformRefParams.A00);
            c2l6A0w4.A0r("postback_ref_code_source", platformRefParams.A01);
        }
        c2l6A0w5.A0i(c2l6A0w4, "postback_ref");
        c2l6A0w5.A0r("logging_token", callToAction.A0F);
        EnumC77883jb enumC77883jb = callToAction.A06;
        c2l6A0w5.A0r("cta_render_style", enumC77883jb != null ? enumC77883jb.name() : null);
        return c2l6A0w5;
    }

    public static final ImmutableList A02(String str) {
        if (str == null || str.length() == 0) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        try {
            Iterator it = ECH.A0m(str).iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it.next();
                C24750yX.A0F(abstractC38141kx);
                CallToAction callToActionA00 = A00(abstractC38141kx);
                if (callToActionA00 != null) {
                    builder.add((Object) callToActionA00);
                }
            }
            return builder.build();
        } catch (Exception unused) {
            return null;
        }
    }

    public static final String A03(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        C77173i9 c77173i9A0i = ECG.A0i();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c77173i9A0i.A0h(A01((CallToAction) it.next()));
        }
        return c77173i9A0i.toString();
    }
}
