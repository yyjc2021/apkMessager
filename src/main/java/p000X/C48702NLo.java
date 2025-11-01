package p000X;

import java.util.HashMap;

/* renamed from: X.NLo */
/* loaded from: classes9.dex */
public final class C48702NLo {
    public final C0M4 A00 = AbstractC36436HSr.A0Y();

    public static final C48702NLo A00() {
        return new C48702NLo();
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "auto_identification_pre_permission_dialog_without_permission_shown";
            case 1:
                return "auto_identification_system_permission_request_accepted";
            case 2:
                return "auto_identification_system_permission_request_declined";
            case 3:
                return "auto_identification_pre_permission_dialog_with_permission_shown";
            case 4:
                return "auto_identification_pre_permission_dialog_with_permission_accepted";
            case 5:
                return "auto_identification_account_selection_dialog_shown";
            case 6:
                return "auto_identification_oauth_login_from_selection_dialog";
            case 7:
                return "auto_identification_account_selection_go_to_continue_as_page";
            case 8:
                return "auto_identification_prefill_cp";
            case 9:
                return "auto_identification_login_success_with_cp_prefilled";
            case 10:
                return "auto_identification_continue_as_page_shown";
            case 11:
                return "auto_identification_continue_as_page_login";
            case 12:
            case 13:
            case 14:
            default:
                return "auto_identification_found_account";
            case 15:
                return "smart_lock_single_account_dialog_declined";
            case 16:
                return "smart_lock_single_account_dialog_accepted";
            case 17:
                return "smart_lock_multiple_accounts_dialog_account_selected";
            case 18:
                return "smart_lock_start_retrieval";
            case 19:
                return "smart_lock_try_fetch";
        }
    }

    public void A02(Integer num) {
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A04, AbstractC93734aB.A0J(this.A00), "msgr_account_login_flow");
        if (c62112rgA0K.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA0K, A01(num));
        }
    }

    public void A03(Integer num) {
        String str;
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A04, AbstractC93734aB.A0J(this.A00), "msgr_account_login_flow");
        if (c62112rgA0K.isSampled()) {
            HashMap mapA0w = AnonymousClass001.A0w();
            switch (num.intValue()) {
                case 0:
                    str = "found_no_account";
                    break;
                case 1:
                    str = "found_more_than_one_account";
                    break;
                case 2:
                    str = "found_one_gmail_account";
                    break;
                default:
                    str = "found_one_non_gmail_account";
                    break;
            }
            mapA0w.put("auto_identification_found_accounts_type", str);
            AbstractC44813L6s.A0z(c62112rgA0K, A01(C0RG.A04), mapA0w);
        }
    }

    public void A04(Integer num, String str) {
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A04, AbstractC93734aB.A0J(this.A00), "msgr_account_login_flow");
        if (c62112rgA0K.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA0K, AbstractC10760Rg.A0k(str, "_", A01(num)));
        }
    }
}
