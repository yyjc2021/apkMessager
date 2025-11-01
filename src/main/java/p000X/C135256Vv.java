package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.6Vv */
/* loaded from: classes4.dex */
public final class C135256Vv {
    public final C273418w A00 = C273518x.A00(16518);

    public static final InterfaceC12540aG A00(C135256Vv c135256Vv) {
        return C273418w.A03(c135256Vv.A00);
    }

    public final void A01(C21j c21j, Long l) {
        C24750yX.A0G(c21j, 1);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "768532487015031");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        String string = c21j == C21j.A0E ? "messenger_thread_view" : c21j.toString();
        if (string == null) {
            string = "";
        }
        AbstractC210449zv.A00(privacyContextNewPrivacyContextNative, string, "marketplace_messenger_scam_education_banner_learn_more", AbstractC93754aD.A0A(l));
    }

    public final void A02(C21j c21j, Long l) {
        C24750yX.A0G(c21j, 1);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "768532487015031");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        C21j c21j2 = C21j.A0E;
        String string = c21j == c21j2 ? "messenger_thread_view" : c21j.toString();
        if (string == null) {
            string = "";
        }
        AbstractC210459zw.A00(privacyContextNewPrivacyContextNative, string, c21j == c21j2 ? "marketplace_messenger_scam_education_banner" : "", AbstractC93754aD.A0A(l));
    }

    public final void A03(Integer num, String str) {
        String str2;
        C24750yX.A0G(num, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "marketplace_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("surface", "messenger_banner");
            switch (num.intValue()) {
                case 2:
                    str2 = "MESSENGER_BANNER_MORE_OPTIONS_BUTTON";
                    break;
                case 3:
                    str2 = "RATE_BUYER_BUTTON";
                    break;
                case 4:
                    str2 = "RATE_SELLER_BUTTON";
                    break;
                case 5:
                    str2 = "MARK_AS_SOLD";
                    break;
                case 6:
                    str2 = "MARK_AS_AVAILABLE";
                    break;
                case 7:
                    str2 = "MARK_AS_PENDING";
                    break;
                case 8:
                    str2 = "MESSENGER_BANNER_MARK_AS_PAID_BUTTON";
                    break;
                case 9:
                    str2 = "MESSENGER_BANNER_MARK_AS_PAID_CONFIRMATION_DIALOG_CONFIRM_BUTTON";
                    break;
                case 10:
                    str2 = "MESSENGER_BANNER_MARK_AS_PAID_CONFIRMATION_DIALOG_CANCEL_BUTTON";
                    break;
                case 11:
                case 18:
                default:
                    str2 = "MESSENGER_BANNER_MARK_AS_PAID_ERROR_DIALOG";
                    break;
                case 12:
                    str2 = "MESSENGER_BANNER_MARK_AS_PAID_FOLLOW_UP_BOTTOM_SHEET";
                    break;
                case 13:
                    str2 = "MESSENGER_BANNER_MARK_AS_PAID_FOLLOW_UP_BOTTOM_SHEET_NOT_NOW_BUTTON";
                    break;
                case 14:
                    str2 = "MESSENGER_BANNER_MARK_AS_PAID_FOLLOW_UP_BOTTOM_SHEET_SHARE_BUTTON";
                    break;
                case 15:
                    str2 = "MESSENGER_BANNER_MARK_AS_SHIPPED_BUTTON";
                    break;
                case 16:
                    str2 = "MESSENGER_BANNER_MARK_AS_SHIPPED_CONFIRMATION_DIALOG_CONFIRM_BUTTON";
                    break;
                case 17:
                    str2 = "MESSENGER_BANNER_MARK_AS_SHIPPED_CONFIRMATION_DIALOG_CANCEL_BUTTON";
                    break;
                case 19:
                    str2 = "MESSENGER_BANNER_MARK_AS_SHIPPED_FOLLOW_UP_BOTTOM_SHEET";
                    break;
                case 20:
                    str2 = "MESSENGER_BANNER_MARK_AS_SHIPPED_FOLLOW_UP_BOTTOM_SHEET_NOT_NOW_BUTTON";
                    break;
                case 21:
                    str2 = "MESSENGER_BANNER_MARK_AS_SHIPPED_FOLLOW_UP_BOTTOM_SHEET_SHARE_BUTTON";
                    break;
                case 22:
                    str2 = "MESSENGER_BANNER_UNIVERSAL_ORDER_TRACKER_BUTTON";
                    break;
                case 23:
                    str2 = "MESSENGER_BANNER_REQUEST_RATING_BUTTON";
                    break;
                case 24:
                    str2 = "MESSENGER_XMA_RATE_SELLER_BUTTON";
                    break;
                case 25:
                    str2 = "CREATE_MEETING_PLAN_BUTTON";
                    break;
                case 26:
                    str2 = "SEE_MEETING_PLAN_BUTTON";
                    break;
                case 27:
                    str2 = "CONTINUE_ON_WHATSAPP_BANNER";
                    break;
                case 28:
                    str2 = "MESSENGER_BANNER_LABEL_CHAT_BUTTON";
                    break;
                case 29:
                    str2 = "MESSENGER_BANNER_LABEL_CHAT_BOTTOM_SHEET";
                    break;
                case 30:
                    str2 = "MESSENGER_BANNER_LABEL_CHAT_BOTTOM_SHEET_CLEAR_BUTTON";
                    break;
                case 31:
                    str2 = "MESSENGER_BANNER_LABEL_CHAT_BOTTOM_SHEET_OK_BUTTON";
                    break;
                case 32:
                    str2 = "MESSENGER_BANNER_LABEL_CHAT_ERROR_DIALOG";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    str2 = "SELLER_ARCHIVE_MESSAGE_DIALOG_OK_BUTTON";
                    break;
                case 34:
                    str2 = "SELLER_ARCHIVE_MESSAGE_DIALOG_ARCHIVE_BUTTON";
                    break;
            }
            c62112rgA0A.A7f("uiComponent", str2);
            if (str != null) {
                c62112rgA0A.A7f("productItemID", str);
            }
            c62112rgA0A.Beo();
        }
    }

    public final void A04(String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "marketplace_impression");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("surface", "messenger_thread_view");
            c62112rgA0A.A7f("uiComponent", str);
            c62112rgA0A.A7f(AbstractC22351AkC.A00(2), AbstractC55752eO.A00);
            c62112rgA0A.Beo();
        }
    }

    public final void A05(String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "marketplace_impression");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("surface", "messenger_banner");
            c62112rgA0A.A7f("uiComponent", str);
            if (str2 != null) {
                c62112rgA0A.A6X("productItemID", C18O.A0c(str2));
            }
            c62112rgA0A.A7f(AbstractC22351AkC.A00(2), AbstractC55752eO.A00);
            c62112rgA0A.Beo();
        }
    }

    public final void A06(String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "marketplace_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("uiComponent", str);
            c62112rgA0A.A7f("referralUIComponent", str2);
            c62112rgA0A.A7f("surface", "messenger_thread_view");
            c62112rgA0A.A7f("productItemID", str3);
            c62112rgA0A.Beo();
        }
    }

    public final void A07(String str, String str2, String str3, String str4) {
        String strA00 = AbstractC165597oP.A00(128);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "marketplace_structured_communication_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(AbstractC50862Ofx.A00(7), "MEETING_PLAN");
            c62112rgA0A.A7f("subfeature_type", strA00);
            Long lA0c = null;
            c62112rgA0A.A6X("listing_id", null);
            c62112rgA0A.A7f("surface", str3);
            c62112rgA0A.A7f(AbstractC165597oP.A00(43), str4);
            c62112rgA0A.A7f("referral_ui_surface", null);
            c62112rgA0A.A7f("referral_ui_component", null);
            if (str2 != null) {
                lA0c = C18O.A0c(str2);
            }
            c62112rgA0A.A6X("message_thread_id", lA0c);
            c62112rgA0A.A6X("other_user_id", str != null ? C18O.A0c(str) : null);
            c62112rgA0A.A7h(null, "offer");
            c62112rgA0A.A7h(null, "meeting_plan");
            c62112rgA0A.A5q(null, "xma_type");
            c62112rgA0A.A6X("ent_id", null);
            c62112rgA0A.Beo();
        }
    }
}
