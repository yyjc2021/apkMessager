package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.BlueServiceLogic;
import com.facebook.inject.FbInjector;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.1NN, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1NN implements InterfaceC12750aj {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(Context context, AnonymousClass473 anonymousClass473, String str, int i) {
        String strA00;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        switch (i) {
            case -2129075320:
                if (str.equals("graph_new_res_expiration_ack")) {
                    return C28231Dh.A01(context, 132043);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2099347849:
                str12 = "fetch_more_threads_v2";
                if (str.equals(str12)) {
                    return C1C7.A04(anonymousClass473, 132340);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2061288023:
                strA00 = AbstractC44809L6o.A00(27);
                if (str.equals(strA00)) {
                    return C28231Dh.A01(context, 101246);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2029544527:
                strA00 = "auth_work_user_switch";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2002237283:
                if (str.equals("get_invoice_config")) {
                    return C1C7.A04(anonymousClass473, 132331);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1995591031:
                if (str.equals("browser_to_native_sso_token_fetch")) {
                    return C28231Dh.A01(context, 100424);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1962304872:
                strA00 = "auth_nonce";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1886664622:
                if (str.equals("first_party_sso_context_fetch")) {
                    return C28231Dh.A01(context, 131600);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1819872793:
                str6 = "post_survey_response";
                if (str.equals(str6)) {
                    return C28231Dh.A01(context, 131566);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1704116102:
                if (str.equals("notify_server_user_acked")) {
                    return C28231Dh.A01(context, 132042);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1648224977:
                strA00 = AbstractC44809L6o.A00(63);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1628872156:
                strA00 = "logged_out_set_nonce";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1597311848:
                strA00 = "auth_work_sso";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1536146346:
                strA00 = "ig_authenticate";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1481926345:
                strA00 = AbstractC44809L6o.A00(5);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1351990217:
                if (str.equals("mark_threads")) {
                    return C1C7.A04(anonymousClass473, 132339);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1346304413:
                if (str.equals("update_saved_state")) {
                    return C28231Dh.A01(context, 100426);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1334122407:
                if (str.equals("facebook_account_info")) {
                    return C28231Dh.A01(context, 131650);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1322072903:
                str10 = "get_email_contact_info";
                if (str.equals(str10)) {
                    return C1C7.A04(anonymousClass473, 132335);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1318534733:
                strA00 = AbstractC44809L6o.A00(10);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1318366738:
                strA00 = "softmatch_auth_password";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1305260455:
                if (str.equals("update_unseen_counts")) {
                    return C1C7.A04(anonymousClass473, 101301);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1249036008:
                str13 = "update_recent_emoji";
                if (str.equals(str13)) {
                    return C1C7.A04(anonymousClass473, 67393);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1220307939:
                if (str.equals("get_payment_methods_Info")) {
                    return C1C7.A04(anonymousClass473, 132332);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1199112751:
                if (str.equals("video_transcode")) {
                    return C1C7.A04(anonymousClass473, 132657);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1138217715:
                if (str.equals("negative_feedback_actions")) {
                    return AbstractC272018e.A05(115381);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1110451516:
                strA00 = "get_sso_user";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1106603636:
                if (str.equals("fetch_thread_v2")) {
                    return C1C7.A04(anonymousClass473, 132338);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1097329270:
                strA00 = "logout";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1071724046:
                strA00 = "aloha_stateless_login";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1032524228:
                str8 = "quickinvite_send_batch_invite";
                if (str.equals(str8)) {
                    return C28231Dh.A01(context, 100400);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1029288837:
                strA00 = "login_data_fetch";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1025698264:
                strA00 = "auth_switch_accounts_cbl";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1025697303:
                strA00 = AbstractC44809L6o.A00(18);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1025682358:
                strA00 = "auth_switch_accounts_sso";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -981443897:
                str13 = "fetch_recent_emoji";
                if (str.equals(str13)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -956448799:
                strA00 = "auth_login_bypass_with_messenger_credentials";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -954336651:
                str9 = "get_dbl_nonce";
                if (str.equals(str9)) {
                    return C28231Dh.A01(context, 131565);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -933614373:
                strA00 = "aloha_stateless_auth_password";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -926104956:
                strA00 = "auth_messenger_ig_account_switch";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -921070789:
                if (str.equals("csh_links_preview")) {
                    return C28231Dh.A01(context, 100390);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -759363583:
                strA00 = "auth_logout";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -700185843:
                strA00 = "auth_messenger_horizon_account_switch";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -596996910:
                strA00 = "auth_reauth";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -594071078:
                if (str.equals("msgr_set_cloud_nonce")) {
                    return C28231Dh.A01(context, 131469);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -470593186:
                if (str.equals("messenger_invites")) {
                    return C28231Dh.A01(context, 131601);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -443926995:
                strA00 = AbstractC44809L6o.A00(6);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -415503534:
                strA00 = "auth_password";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -393799561:
                str12 = "fetch_more_group_threads_v2";
                if (str.equals(str12)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -367855720:
                if (str.equals("video_lite_transcode_upload")) {
                    return C1C7.A04(anonymousClass473, 132660);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -237225126:
                strA00 = "aloha_auth_sso";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -131671786:
                str11 = "check_approved_machine";
                if (str.equals(str11)) {
                    return C28231Dh.A01(context, 131575);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -102836258:
                strA00 = "auth_password_work";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 114191:
                strA00 = "sso";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 3005864:
                strA00 = "auth";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 58410089:
                strA00 = "dbl_work_multi_account_switch";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 59239845:
                strA00 = "auth_check_credential";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 103149417:
                strA00 = "login";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 107070238:
                str7 = "header_prefill_kickoff";
                if (str.equals(str7)) {
                    return C28231Dh.A01(context, 131576);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 153540235:
                str11 = "login_approval_resend_code";
                if (str.equals(str11)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 164351797:
                strA00 = "auth_create_messenger_account";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 190867661:
                if (str.equals("negative_feedback_action_on_reportable_entity")) {
                    return C28231Dh.A01(context, 131574);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 205202943:
                strA00 = "auth_sso_for_auth_token";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 218066254:
                if (str.equals("interstitials_fetch_and_update")) {
                    return C28231Dh.A01(context, 131675);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 240087892:
                strA00 = "auth_temporary_login_nonce";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 428519511:
                strA00 = "parties_auth_password";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 460719028:
                strA00 = "session_based_login";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 466435003:
                if (str.equals("video_segment_transcode_upload")) {
                    return C1C7.A04(anonymousClass473, 132658);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 509830855:
                strA00 = "auth_identify_user";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 539863688:
                if (str.equals("video_lite_transcode")) {
                    return C1C7.A04(anonymousClass473, 132659);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 548196766:
                str2 = "photo_transcode_parallel";
                if (str.equals(str2)) {
                    return C1C7.A04(anonymousClass473, 132655);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 593113143:
                str5 = "load_local_media";
                if (str.equals(str5)) {
                    return AbstractC272018e.A05(100933);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 625511081:
                str10 = "get_phone_number_contact_info";
                if (str.equals(str10)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 685183918:
                if (str.equals("headers_configuration_request_v2")) {
                    return C28231Dh.A01(context, 132413);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 712205674:
                strA00 = "auth_messenger_only_migrate_accounts";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 902102900:
                strA00 = "device_based_login";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 982576706:
                strA00 = "determine_user_type";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1004307446:
                strA00 = "fetch_ig_sso_user_info";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1018221616:
                strA00 = "aloha_auth_password";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1026654462:
                str9 = "expire_dbl_nonce";
                if (str.equals(str9)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1073731089:
                strA00 = "fetch_session";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1079360942:
                if (str.equals("validate_payment_card_bin_number")) {
                    return C1C7.A04(anonymousClass473, 132333);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1082581629:
                if (str.equals("update_account_recovery_id")) {
                    return C28231Dh.A01(context, 100422);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1101856791:
                str8 = "quickinvite_send_invite";
                if (str.equals(str8)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1179042018:
                if (str.equals("messenger_gmail_confirmation")) {
                    return C28231Dh.A01(context, 100046);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1179907391:
                if (str.equals("zero_buy_promo")) {
                    return AbstractC272018e.A05(131567);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1247909985:
                str7 = "contact_point_suggestions";
                if (str.equals(str7)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1282793477:
                if (str.equals("GetBlockedPeople")) {
                    return C28231Dh.A01(context, 100611);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1288811788:
                str3 = "reconfirm_phone_number";
                if (str.equals(str3)) {
                    return AbstractC272018e.A05(99732);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1402926074:
                strA00 = AbstractC44809L6o.A00(17);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1415508031:
                str6 = "post_survey_events";
                if (str.equals(str6)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1422027096:
                str5 = "load_local_folders";
                if (str.equals(str5)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1432598264:
                strA00 = "auth_sso";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1433675812:
                str4 = "post_survey_impressions";
                if (str.equals(str4)) {
                    return C28231Dh.A01(context, 100423);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1449434621:
                strA00 = "auth_browser_to_native_sso";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1460178447:
                str4 = "post_survey_answers";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1469970996:
                if (str.equals("push_trace_confirmation")) {
                    return C272118f.A01(100652);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1499233919:
                str3 = "reactivate_messenger_only_account";
                if (str.equals(str3)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1521093208:
                strA00 = "pwd_key_fetch";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1538140452:
                strA00 = "auth_login_bypass_with_messenger_only_credentials";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1573121473:
                strA00 = "anonymous_room_guest_auth";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1643455187:
                strA00 = "parties_auth_sso";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1659134405:
                strA00 = "internal_only_relogin";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1666616347:
                if (str.equals("media_get_fbid")) {
                    return C1C7.A04(anonymousClass473, 132654);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1708161174:
                strA00 = "msgr_device_sharing_filter";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1728782159:
                if (str.equals("msgr_set_previously_authenticated_nonce")) {
                    return C28231Dh.A01(context, 131651);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1764373372:
                if (str.equals("linkshim_click")) {
                    return AbstractC272018e.A05(132551);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1827389017:
                if (str.equals("confirm_phone_number")) {
                    return AbstractC272018e.A05(100425);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1854844616:
                str2 = "photo_transcode";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1928922519:
                if (str.equals("set_profile_pic")) {
                    return AbstractC272018e.A05(69261);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1932752118:
                if (str.equals("configuration")) {
                    return AbstractC272018e.A05(101340);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1979674962:
                strA00 = "bypass_login";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2088633472:
                strA00 = "auth_sso_auto_login";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2109502053:
                strA00 = "auth_password_for_auth_token";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2114132879:
                strA00 = "openid_login";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2129432193:
                strA00 = "auth_messenger_alternate_persona_account_switch";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2139186519:
                strA00 = "open_id_auth";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            default:
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(FbUserSession fbUserSession, BlueServiceLogic blueServiceLogic, String str) {
        String str2;
        String strA00;
        String str3;
        String str4;
        String strA002;
        String str5;
        String strA003;
        String strA004;
        String strA005;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        blueServiceLogic.A03.get();
        Context contextA00 = FbInjector.A00();
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case -2146680281:
                strA005 = "account_recovery_app_activations";
                if (str.equals(strA005)) {
                    return AbstractC272018e.A05(132350);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2136134010:
                strA003 = "update_sticker_packs_by_id";
                if (str.equals(strA003)) {
                    return C1C7.A04(fbUserSession, 49532);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2119187278:
                str11 = "contacts_upload_messaging";
                if (str.equals(str11)) {
                    return C1C7.A04(fbUserSession, 132560);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2116445881:
                strA005 = "account_recovery_add_new_email";
                if (str.equals(strA005)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2097638252:
                str4 = "platform_delete_temp_files";
                if (str.equals(str4)) {
                    return C28231Dh.A01(contextA00, 131858);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2070252936:
                strA004 = AbstractC44809L6o.A00(28);
                if (str.equals(strA004)) {
                    return C1C7.A04(fbUserSession, 132656);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2026784901:
                strA00 = "add_members";
                if (str.equals(strA00)) {
                    return C1C7.A04(fbUserSession, 131164);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2024140158:
                strA002 = "add_contact";
                if (str.equals(strA002)) {
                    return C1C7.A04(fbUserSession, 66336);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2019346271:
                strA00 = "fetch_messages_context";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2007978814:
                str2 = "fetch_payment_requests";
                if (str.equals(str2)) {
                    return C1C7.A04(fbUserSession, 132334);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -2005536322:
                str2 = "edit_payment_card";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1999236707:
                str17 = "log_to_qe";
                if (str.equals(str17)) {
                    return C28231Dh.A01(contextA00, 131837);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1983731531:
                strA003 = AbstractC93724aA.A00(39);
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1972776954:
                strA003 = "remove_sticker_by_id";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1949765618:
                strA00 = "fetch_more_follow_up_threads";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1918729015:
                strA003 = "remove_expired_pack_recent_stickers";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1917785366:
                strA003 = "sticker_search";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1905744626:
                strA00 = "fetch_follow_up_threads";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1879075155:
                strA00 = "create_thread";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1850614315:
                str2 = "mutate_payment_platform_context";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1832223150:
                str2 = "fetch_themes_and_gift_wraps";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1816971688:
                str6 = "fetch_zero_interstitial_content";
                if (str.equals(str6)) {
                    return C28231Dh.A01(contextA00, 32948);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1816219320:
                str17 = "sync_sessionless_qe";
                if (str.equals(str17)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1812678909:
                str15 = "secured_action_execute_request_operation_type";
                if (str.equals(str15)) {
                    return AbstractC272018e.A05(100966);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1804966928:
                str6 = "fetch_zero_optin_content_request";
                if (str.equals(str6)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1794672912:
                str12 = "handle_media_db";
                if (str.equals(str12)) {
                    return C1C7.A04(fbUserSession, 100385);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1765294633:
                str5 = "fetch_payment_pin";
                if (str.equals(str5)) {
                    return C1C7.A04(fbUserSession, 132329);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1747262019:
                str2 = "decline_payment";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1742500296:
                str17 = "sync_qe";
                if (str.equals(str17)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1718980083:
                str2 = "decline_payment_request";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1715508419:
                str5 = "disable_fingerprint_nonce";
                if (str.equals(str5)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1700420034:
                strA00 = "update_vanishing_mode_paired_timestamp";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1630278002:
                str5 = "verify_fingerprint_nonce";
                if (str.equals(str5)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1600222721:
                str4 = "platform_authorize_app";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1593320096:
                strA00 = "delete_messages";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1577799703:
                str4 = "open_graph_link_preview";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1556196221:
                str2 = "set_primary_payment_card";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1541369345:
                str13 = "force_full_refresh";
                if (str.equals(str13)) {
                    return C1C7.A04(fbUserSession, 100540);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1492927203:
                str12 = "handle_send_result";
                if (str.equals(str12)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1465450566:
                str2 = "fetch_more_transactions";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1458698757:
                str4 = "platform_open_graph_share_upload";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1428817257:
                str4 = "platform_extend_access_token";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1427399503:
                strA00 = "fetch_more_virtual_folder_threads";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1411717141:
                str3 = "multimedia_upload_op";
                if (str.equals(str3)) {
                    return C272118f.A01(131610);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1390084604:
                str4 = "query_permissions_operation_type";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1390024906:
                str16 = "register_push";
                if (str.equals(str16)) {
                    return C28231Dh.A01(contextA00, 131085);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1364540937:
                strA003 = "download_sticker_asset";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1349827360:
                str2 = "cancel_payment_transaction";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1335444549:
                str13 = "deltas";
                if (str.equals(str13)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1332891867:
                strA005 = "account_recovery_flash_call";
                if (str.equals(strA005)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1323098582:
                strA00 = "create_community_channel";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1316619010:
                str4 = "platform_get_app_name";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1311699503:
                str2 = "fetch_payment_request";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1297002120:
                strA00 = AbstractC76793hO.A00(12);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1265250698:
                str4 = "ak_seamless_login";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1223551175:
                strA003 = "fetch_sticker_pack_ids";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1194340248:
                strA00 = "fetch_community_channel";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1192772128:
                str15 = "secured_action_validate_challenge_operation_type";
                if (str.equals(str15)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1172172252:
                strA00 = "fetch_more_threads";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1168248342:
                str11 = "bulk_contacts_delete";
                if (str.equals(str11)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1097333483:
                strA00 = "delete_threads";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1094661411:
                str14 = "messenger_only_confirmation_phone_number";
                if (str.equals(str14)) {
                    return AbstractC272018e.A05(100425);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1084838806:
                str7 = "friending_blacklist_people_you_should_follow";
                if (str.equals(str7)) {
                    return C28231Dh.A01(contextA00, 100960);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1079330993:
                str2 = "fetch_transaction_payment_card";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1061767791:
                str2 = "cancel_payment_request";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -1012594149:
                str3 = "video_upload_op";
                if (str.equals(str3)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -997810495:
                str6 = "zero_optin";
                if (str.equals(str6)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -947438917:
                strA003 = "fetch_stickers";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -933057267:
                str9 = "payments_deltas";
                if (str.equals(str9)) {
                    return C1C7.A04(fbUserSession, 100553);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -923278443:
                str11 = "contacts_upload_friend_finder";
                if (str.equals(str11)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -921239680:
                str16 = "register_push_no_user";
                if (str.equals(str16)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -901606411:
                str8 = "photo_download";
                if (str.equals(str8)) {
                    return C28231Dh.A01(contextA00, 66660);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -876996291:
                str16 = "unregister_push";
                if (str.equals(str16)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -867348174:
                str6 = "zero_optout";
                if (str.equals(str6)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -864285085:
                strA00 = "update_profile_pic_uri_with_file_path";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -827277654:
                strA00 = "fetch_threads_with_page_assigned_admin_id";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -792623345:
                str2 = "fetch_primary_email_address";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -722380111:
                str4 = "platform_get_app_permissions";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -707806463:
                str10 = "pushed_message";
                if (str.equals(str10)) {
                    return C1C7.A04(fbUserSession, 132341);
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -701755719:
                strA003 = "add_sticker_pack";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -698835584:
                strA00 = "create_local_admin_message";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -688497822:
                str4 = "platform_get_canonical_profile_ids";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -670958740:
                strA005 = "account_recovery_send_code";
                if (str.equals(strA005)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -649515729:
                strA00 = "modify_thread";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -621864240:
                str15 = "secured_action_asset_uri_fetch_operation_type";
                if (str.equals(str15)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -562150962:
                str12 = "insert_pending_sent_message";
                if (str.equals(str12)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -554889700:
                strA002 = AbstractC93724aA.A00(99);
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -458792611:
                str6 = "fetch_zero_indicator";
                if (str.equals(str6)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -430599986:
                str13 = "refresh_individual_messages";
                if (str.equals(str13)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -423509184:
                strA003 = "fetch_sticker_tags";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -318802034:
                strA003 = "clear_sticker_cache";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -317012782:
                strA003 = "fetch_closed_download_preview_pack_ids";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -255633002:
                str7 = "friending_blacklist_people_you_may_invite";
                if (str.equals(str7)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -255269351:
                strA00 = AbstractC76793hO.A00(8);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -249020743:
                strA002 = "sync_contacts_partial";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -247580877:
                strA003 = AbstractC93724aA.A00(40);
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -237753568:
                str8 = "local_video_download";
                if (str.equals(str8)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -236808661:
                strA00 = AbstractC76793hO.A00(34);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -168837172:
                str8 = "video_download";
                if (str.equals(str8)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -142025240:
                strA003 = AbstractC93724aA.A00(82);
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -126150588:
                str2 = "fetch_transaction_list";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -92722681:
                str14 = "request_confirmation_code";
                if (str.equals(str14)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -82940438:
                strA00 = "fetch_threads_metadata";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -54228625:
                strA003 = "fetch_download_preview_sticker_packs";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case -45841585:
                strA003 = "download_sticker_suggestions_rule_model";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 3526536:
                str12 = "send";
                if (str.equals(str12)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 44559615:
                strA002 = "update_contacts_coefficient";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 51702565:
                str2 = "fetch_payment_cards";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 72912161:
                strA00 = AbstractC76793hO.A00(46);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 80721956:
                strA00 = "fetch_more_group_threads";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 112503500:
                str2 = "create_group_request";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 119428440:
                strA00 = "save_username";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 125049003:
                strA00 = "create_public_chat";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 147327480:
                strA00 = "update_optimistic_group_thread_state";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 180432380:
                str13 = "ensure_sync";
                if (str.equals(str13)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 224768700:
                strA004 = "media_upload";
                if (str.equals(strA004)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 246428743:
                str6 = "fetch_zero_token";
                if (str.equals(str6)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 255003729:
                str5 = "create_fingerprint_nonce";
                if (str.equals(str5)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 304627372:
                strA00 = AbstractC76793hO.A00(13);
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 354800712:
                strA003 = "fetch_selfie_stickers";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 381645361:
                strA00 = "fetch_more_messages";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 386230105:
                strA00 = "message_ignore_requests";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 412946786:
                strA00 = "update_montage_interactive_feedback_overlays";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 515131818:
                strA00 = "fetch_more_threads_with_page_assigned_admin_id";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 521863018:
                strA00 = "save_display_name";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 535046872:
                str7 = "friending_block_user";
                if (str.equals(str7)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 539770505:
                str12 = "broadcast_message";
                if (str.equals(str12)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 562750198:
                strA003 = "fetch_stickers_by_pack_ids";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 572342557:
                strA003 = "fetch_stickers_by_pack_id";
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 590874557:
                str2 = "delete_payment_card";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 650175507:
                str2 = "create_payment_request";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 711809864:
                str5 = "delete_payment_pin";
                if (str.equals(str5)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 739879216:
                strA00 = "edit_password";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 764682988:
                str2 = "fetch_p2p_send_eligibility";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 780707486:
                strA005 = AbstractC44809L6o.A00(40);
                if (str.equals(strA005)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 802185772:
                str9 = "ensure_payments_sync";
                if (str.equals(str9)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 811820592:
                strA003 = AbstractC93724aA.A00(37);
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 826411574:
                strA005 = "openid_connect_account_recovery";
                if (str.equals(strA005)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 831919239:
                str2 = "add_payment_card";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 856393821:
                str4 = "platform_get_me_user";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 856726007:
                strA003 = AbstractC93724aA.A00(41);
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 881084472:
                strA005 = "account_recovery_lara_endpoint";
                if (str.equals(strA005)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 918756439:
                strA00 = "fetch_unread_messages";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1045207354:
                strA00 = "mark_folder_seen";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1124164431:
                strA002 = "fetch_top_contacts_by_cfphat_coefficient";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1157450377:
                str4 = "platform_resolve_taggable_profile_ids";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1161540277:
                strA00 = "remove_member";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1192129932:
                strA002 = "delete_contact";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1200458558:
                strA00 = "fetch_unread_threads";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1208762698:
                strA00 = "update_ephemeral_media_view_state";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1247931005:
                strA002 = "fetch_payment_eligible_contacts";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1248361528:
                strA002 = "fetch_contacts";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1315532849:
                str11 = "contact_upload_with_remote_setting";
                if (str.equals(str11)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1356138417:
                strA00 = "fetch_virtual_folder_threads";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1358248696:
                strA00 = "add_admins_to_group";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1368546790:
                str7 = "friending_block_multiple_users";
                if (str.equals(str7)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1398721631:
                str10 = "save_draft";
                if (str.equals(str10)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1401444856:
                strA004 = "photo_upload_hires_parallel";
                if (str.equals(strA004)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1417360479:
                strA005 = "account_recovery_short_url_handler";
                if (str.equals(strA005)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1423988287:
                strA003 = AbstractC93724aA.A00(83);
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1465277677:
                str2 = "mc_place_order";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1479443159:
                strA002 = "update_contact_is_messenger_user";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1496445247:
                str10 = "update_folder_counts";
                if (str.equals(str10)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1521686609:
                str9 = "payments_force_full_refresh";
                if (str.equals(str9)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1531543447:
                str3 = "biz_multimedia_upload_op";
                if (str.equals(str3)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1553323378:
                str8 = "save_external_media";
                if (str.equals(str8)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1570223562:
                strA003 = AbstractC93724aA.A00(81);
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1595291980:
                strA002 = "reindex_omnistore_search_rank";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1597996320:
                str2 = "fetch_payment_transaction";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1598043244:
                str7 = "friending_mark_friend_requests_seen";
                if (str.equals(str7)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1608408556:
                str6 = "fetch_zero_interstitial_eligibility";
                if (str.equals(str6)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1620797981:
                strA003 = AbstractC93724aA.A00(49);
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1647870868:
                strA003 = AbstractC93724aA.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1674102282:
                str6 = "fetch_zero_token_not_bootstrap";
                if (str.equals(str6)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1705553838:
                strA00 = "fetch_thread_list";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1706997870:
                strA005 = AbstractC44809L6o.A00(39);
                if (str.equals(strA005)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1728648678:
                strA002 = "mark_full_contact_sync_required";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1795961933:
                str4 = "platform_copy_platform_app_content";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1803122990:
                strA004 = "photo_upload_hires";
                if (str.equals(strA004)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1822923475:
                str4 = "authorize_instant_experience_operation_type";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1850092986:
                str4 = "platform_link_share_upload";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1867337084:
                strA00 = "create_group";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1871827118:
                strA004 = "photo_upload";
                if (str.equals(strA004)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1881202698:
                strA002 = "reindex_omnistore_contacts";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1888614090:
                strA00 = "remove_admins_from_group";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1933958340:
                strA003 = AbstractC93724aA.A00(17);
                if (str.equals(strA003)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1943281498:
                str5 = "fetch_payment_pin_status";
                if (str.equals(str5)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1986535152:
                strA002 = "sync_contacts_delta";
                if (str.equals(strA002)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 1992115932:
                str4 = "platform_upload_staging_resource_photos";
                if (str.equals(str4)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2005655343:
                strA00 = "fetch_thread";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2013863998:
                strA00 = "fetch_more_unread_threads";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2041363218:
                str3 = "photo_upload_op";
                if (str.equals(str3)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2045773604:
                strA00 = "fetch_threads";
                if (str.equals(strA00)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2049406582:
                str2 = "send_campaign_payment_message";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2082265152:
                str2 = "verify_payment";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2089788288:
                str2 = "fetch_payment_account_enabled_status";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            case 2096390460:
                str2 = "money_penny_place_order";
                if (str.equals(str2)) {
                }
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown BlueService operation: ", str));
            default:
                return A00(contextA00, fbUserSession, str, iHashCode);
        }
    }
}
