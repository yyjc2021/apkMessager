package com.facebook.account.recovery.common.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class AccountCandidateModelDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public AccountCandidateModelDeserializer() {
        this.A00 = AccountCandidateModel.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (AccountCandidateModelDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -2094650056:
                        if (str.equals("recovery_assistive_id_flow")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "recoveryAssistiveIdFlow");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2056185864:
                        if (str.equals("enable_auto_conf")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "enableAutoConf");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1754724423:
                        if (str.equals("assistive_login_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "assistiveLoginGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1572114758:
                        if (str.equals("ear_old_password_eligible")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "earOldPasswordEligible");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1534927880:
                        if (str.equals("cpl_sms_retriever_auto_submit_test_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "cplSmsRetrieverAutoSubmitTestGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1503218468:
                        if (str.equals("ar_code_entry_litho_migration")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "arCodeEntryLithoMigration");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1436888738:
                        if (str.equals("smart_auth_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "smartAuthGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1318319553:
                        if (str.equals("show_dbl_cpl_interstitial")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "showDblCplInterstitial");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1189305807:
                        if (str.equals("can_show_profile_pic_and_name")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "canShowProfilePicAndName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1038555169:
                        if (str.equals("cpl_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "inlineCplGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -655540739:
                        if (str.equals("lara_auth_method")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "laraAuthMethod");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -574560365:
                        if (str.equals("should_skip_reset_password_after_ar_bypass")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "shouldSkipResetPasswordAfterArBypass");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -568410268:
                        if (str.equals("fdr_nonce")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "fdrNonce");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -506682751:
                        if (str.equals("shared_phone_nonce_length")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "sharedPhoneNonceLength");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -491733318:
                        if (str.equals("ear_id_upload_eligible")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "earIdUploadEligible");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -228579169:
                        if (str.equals("fb4a_login_in_ar_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "loginInArGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -196291371:
                        if (str.equals("msgr_sso_ar_enable_bypass_other_auth_methods")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "enableMsgrSsoArBypassOtherAuthMethods");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -160985414:
                        if (str.equals("first_name")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "firstName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -53246725:
                        if (str.equals("wa_first")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "whatsAppFirst");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -19795937:
                        if (str.equals("network_info")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "networkName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (str.equals("id")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "id");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "name");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 45143892:
                        if (str.equals("email_above_sms_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "emailAboveSmsGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 263622235:
                        if (str.equals("enable_sso_like_oauth")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "enableSSOLikeOauth");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 500810314:
                        if (str.equals("password_reset_nonce_length")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "passwordResetNonceLength");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 654299785:
                        if (str.equals("smarth_auth_group_new")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "smartAuthGroupNew");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 709328147:
                        if (str.equals("fb4a_ar_skip_reset_password_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "arSkipResetPasswordGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 811025089:
                        if (str.equals("should_show_pn_separate_choices")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "shouldShowPNSeparateChoices");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 982708897:
                        if (str.equals("msgr_sso_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "msgrSsoGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1025143163:
                        if (str.equals("xs_content_variant")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "xsContentVariant");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1137829393:
                        if (str.equals("is_low_pri_for_cpl")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "isLowPriForCpl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1215317393:
                        if (str.equals("lara_ar_enable_strong_rec")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "laraArEnableStrongRec");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1316162772:
                        if (str.equals("shared_phone_number")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "sharedPhoneNumber");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1328094834:
                        if (str.equals("uid_for_oauth")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "uidForOAuth");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1442834691:
                        if (str.equals("contactpoints")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "contactPoints");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1443898637:
                        if (str.equals("flash_call_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "flashCallGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1513626681:
                        if (str.equals("nonce_send_status")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "nonceSendStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1561443246:
                        if (str.equals("button_show_icon")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "buttonShowIcon");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1601959631:
                        if (str.equals("lara_ar_decision")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "laraArDecision");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1630782292:
                        if (str.equals("enable_lara_endpoint")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "shouldCallLaraEndpoint");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1716635083:
                        if (str.equals("skip_initiate_view")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "skipInitiateView");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1782139041:
                        if (str.equals("profile_pic_uri")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "profilePictureUri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1827994223:
                        if (str.equals("lara_ar_update_msgr_sso_ui")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "laraArUpdateMsgrSsoUI");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1873984957:
                        if (str.equals("lara_ar_enable_random_rec")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "laraArEnableRandomRec");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1927792359:
                        if (str.equals("is_password_as_identifier")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "isPasswordAsIdentifier");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1940320611:
                        if (str.equals("lara_ar_update_iv_ui")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "laraArUpdateInitiateViewUI");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2072596217:
                        if (str.equals("initiate_view_litho_migration")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountCandidateModel.class, "initiateViewLithoMigration");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
