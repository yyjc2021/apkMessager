package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes9.dex */
public abstract class NNj {
    public static void A00(NG9 ng9, C99544kt c99544kt, BTP btp) {
        AbstractC47038MbI.A00(c99544kt, btp);
        NMT.A01(ng9, c99544kt);
        N4a.A00(ng9, c99544kt);
        N4a.A01(c99544kt, btp);
        ng9.A0J.A00(c99544kt.A00());
    }

    public static final void A01(NG9 ng9, BTK btk) {
        Integer num = C0RG.A0N;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num, num, C0RG.A01, num);
        int iOrdinal = ((EnumC99524kr) btk.A01).ordinal();
        C48213Mw2 c48213Mw2 = ng9.A07;
        BTP btp = iOrdinal == 0 ? c48213Mw2.A07.A00 : c48213Mw2.A09.A01;
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC48724NNl.A02(ng9, c99544ktA00);
        AbstractC47039MbJ.A00(c99544ktA00, btk, false, null);
        A00(ng9, c99544ktA00, btp);
    }

    public static final void A02(NG9 ng9, BTK btk) {
        Integer num = C0RG.A0Y;
        Integer num2 = C0RG.A0N;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num, num2, C0RG.A01, num2);
        int iOrdinal = ((EnumC99524kr) btk.A01).ordinal();
        C48213Mw2 c48213Mw2 = ng9.A07;
        BTP btp = iOrdinal == 0 ? c48213Mw2.A07.A00 : c48213Mw2.A09.A01;
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47039MbJ.A00(c99544ktA00, btk, false, null);
        AbstractC48724NNl.A02(ng9, c99544ktA00);
        A00(ng9, c99544ktA00, btp);
    }

    public static final void A03(NG9 ng9, BTP btp) {
        C24750yX.A0I(ng9, btp);
        if (btp.A00 == C0RG.A01 && ng9.A07.A04.A0A.isEmpty()) {
            return;
        }
        Integer num = C0RG.A00;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num, C0RG.A0N, num, num);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
        AbstractC48724NNl.A02(ng9, c99544ktA00);
        A00(ng9, c99544ktA00, btp);
    }

    public static final void A04(NG9 ng9, BTP btp, Integer num) {
        String str;
        C24750yX.A0I(ng9, num);
        if (btp.A00 == C0RG.A01 && ng9.A07.A04.A0A.isEmpty()) {
            return;
        }
        Integer num2 = C0RG.A00;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, C0RG.A0N, num2, C0RG.A0C);
        switch (num.intValue()) {
            case 1:
                str = "suppressed_save";
                break;
            case 2:
                str = "exception";
                break;
            case 3:
                str = "deferred_to_close";
                break;
            case 4:
                str = "nonce_failed";
                break;
            case 5:
                str = "dialog_is_null";
                break;
            case 6:
                str = "showing_save_toast";
                break;
            case 7:
                str = "autofill_disabled_by_meta_checkout";
                break;
            case 8:
                str = "payment_disabled";
                break;
            case 9:
                str = "no_payment_form_detected";
                break;
            case 10:
                str = "existing_card";
                break;
            case 11:
                str = "payment_opt_out";
                break;
            case 12:
                str = "domain_blocked_for_payment";
                break;
            case 13:
                str = "already_declined_payment_save";
                break;
            case 14:
                str = "invalid_card_number";
                break;
            case 15:
                str = "silently_save";
                break;
            case 16:
                str = "silent_binding";
                break;
            case 17:
                str = "accepted_ads_billing_usage";
                break;
            case 18:
                str = "no_required_fields";
                break;
            case 19:
                str = "existing_entry";
                break;
            case 20:
                str = "automatic_update";
                break;
            case 21:
                str = "automatic_overwrite";
                break;
            case 22:
                str = "contact_not_opt_in";
                break;
            case 23:
                str = "prompted_for_hybrid_or_payment";
                break;
            case 24:
                str = "no_contact_data";
                break;
            case 25:
                str = "no_contact_data_post_sanitization";
                break;
            case 26:
                str = "fastlane_autofill_accepted";
                break;
            default:
                str = XplatRemoteAsset.UNKNOWN;
                break;
        }
        c99544ktA00.A02(C18O.A0x("fail_reason", str));
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC48724NNl.A02(ng9, c99544ktA00);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
        A00(ng9, c99544ktA00, btp);
    }
}
