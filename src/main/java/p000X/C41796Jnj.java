package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.Jnj */
/* loaded from: classes8.dex */
public final class C41796Jnj {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final C273418w A00 = C18N.A0L();
    public final L86 A02 = new L86();

    public static final void A00(C41796Jnj c41796Jnj, Integer num, Integer num2, Integer num3, Integer num4, Map map) {
        String str;
        String str2;
        String str3;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41796Jnj.A01), "caa_aymh_client_events_fb");
        if (c62112rgA0A.isSampled()) {
            Integer numA00 = c41796Jnj.A02.A00(C0RG.A00, "CaaAymhMsgrNativeLogger");
            C37704HvH c37704HvH = new C37704HvH();
            switch (num.intValue()) {
                case 0:
                    str = "aymh_profile_load_failed";
                    break;
                case 1:
                    str = "aymh_profile_load_succeeded";
                    break;
                case 2:
                    str = "aymh_profile_load_attempted";
                    break;
                case 3:
                    str = "aymh_pac_nonce_creation_success";
                    break;
                case 4:
                    str = "aymh_pac_nonce_creation_failed";
                    break;
                case 5:
                    str = "aymh_pac_block_store_not_available";
                    break;
                case 6:
                    str = "aymh_pac_local_save_account";
                    break;
                case 7:
                    str = "aymh_pac_block_store_save_account_success";
                    break;
                case 8:
                    str = "aymh_pac_block_store_save_account_failed";
                    break;
                case 9:
                    str = "aymh_pac_block_store_insufficient_storage";
                    break;
                case 10:
                    str = "aymh_pac_block_store_save_update_existing_credential";
                    break;
                case 11:
                    str = "aymh_pac_block_store_save_add_new_credential";
                    break;
                case 12:
                    str = "aymh_pac_block_store_remove_account_failed";
                    break;
                case 13:
                    str = "aymh_pac_block_store_remove_account_success";
                    break;
                case 14:
                    str = "aymh_pac_local_remove_account";
                    break;
                case 15:
                    str = "aymh_pac_block_store_not_available_for_removal";
                    break;
                case 16:
                    str = "aymh_pac_block_store_remove_key";
                    break;
                case 17:
                    str = "aymh_pac_block_store_remove_account_not_available_in_list";
                    break;
                default:
                    str = "aymh_pac_block_store_remove_account_found_in_list";
                    break;
            }
            c37704HvH.A07("event", str);
            c37704HvH.A07("event_flow", num2.intValue() != 0 ? "refresh" : "aymh");
            switch (num3.intValue()) {
                case 0:
                    str2 = "home_page";
                    break;
                case 1:
                    str2 = "settings_page";
                    break;
                default:
                    str2 = "feed";
                    break;
            }
            c37704HvH.A07("event_step", str2);
            switch (num4.intValue()) {
                case 0:
                    str3 = "prefill_login_signal";
                    break;
                case 1:
                    str3 = "privacy";
                    break;
                default:
                    str3 = "save";
                    break;
            }
            c37704HvH.A07("event_category", str3);
            c37704HvH.A07("access_flow_version", HTX.A00(numA00));
            String strBGH = C273418w.A0B(c41796Jnj.A00).BGH(L87.A00);
            if (strBGH == null) {
                strBGH = "";
            }
            c37704HvH.A07("waterfall_id", strBGH);
            c37704HvH.A09("extra_client_data", map);
            c62112rgA0A.A7h(c37704HvH, "core");
            c62112rgA0A.A7h(new C37703HvG(), "aymh_params");
            c62112rgA0A.Beo();
        }
    }

    public final void A01(Integer num) {
        C24750yX.A0G(num, 0);
        Integer num2 = C0RG.A00;
        Integer num3 = C0RG.A01;
        A00(this, num, num2, num3, num3, null);
    }

    public final void A02(Integer num) {
        C24750yX.A0G(num, 0);
        Integer num2 = C0RG.A01;
        Integer num3 = C0RG.A0C;
        A00(this, num, num2, num3, num3, null);
    }

    public final void A03(Integer num, HashMap map) {
        C24750yX.A0I(num, map);
        Integer num2 = C0RG.A00;
        Integer num3 = C0RG.A01;
        A00(this, num, num2, num3, num3, map);
    }

    public final void A04(String str) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Integer num = C0RG.A00;
        mapA0w.put(JDX.A00(num), str);
        A00(this, C0RG.A0C, num, num, num, mapA0w);
    }

    public final void A05(String str) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Integer num = C0RG.A00;
        mapA0w.put(JDX.A00(num), str);
        A00(this, C0RG.A01, num, num, num, mapA0w);
    }

    public final void A06(String str, String str2) {
        C1NF.A00((C1NF) C273418w.A03(this.A01), C1OD.A02, "caa_aymh_client_events_fb");
        HashMap mapA0w = AnonymousClass001.A0w();
        Integer num = C0RG.A00;
        mapA0w.put(JDX.A00(num), str);
        mapA0w.put(JDX.A00(C0RG.A01), str2);
        A00(this, num, num, num, num, mapA0w);
    }
}
