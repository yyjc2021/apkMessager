package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.fbpay.hub.paymentmethods.api.FbPayCreditCard;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O1M implements InterfaceC50570OZf {
    public C46916MWe A00;

    public static InterfaceC12540aG A00(AbstractC09640Lv abstractC09640Lv, O1M o1m, String str, String str2) {
        abstractC09640Lv.A07(str, str2);
        return o1m.A00.A00;
    }

    public static LOK A01(Long l, String str, String str2) {
        LOK lok = new LOK();
        lok.A07("contact_type", str);
        if (l != null) {
            lok.A06("contact_id", l);
        }
        if (str2 != null) {
            lok.A07("target_name", str2);
        }
        return lok;
    }

    public static LOL A02(Long l) {
        LOL lol = new LOL();
        lol.A01(EnumC56833SXv.A02, "credential_type");
        lol.A06("credential_id", l);
        return lol;
    }

    public static LOL A03(Long l) {
        LOL lol = new LOL();
        lol.A01(EnumC56833SXv.A01, "credential_type");
        lol.A06("credential_id", l);
        return lol;
    }

    public static LOL A04(Long l, String str, String str2, String str3) {
        LOL lol = new LOL();
        lol.A01(EnumC56833SXv.valueOf(str.toUpperCase(Locale.US)), "credential_type");
        if (l != null) {
            lol.A06("credential_id", l);
        }
        if (str2 != null) {
            lol.A07("target_name", str2);
        }
        if (str3 != null) {
            AbstractC44810L6p.A1B(lol, str3);
        }
        return lol;
    }

    public static LON A05(Long l) {
        LON lon = new LON();
        lon.A06("credential_id", l);
        return lon;
    }

    public static LOV A06(String str) {
        LOV lov = new LOV();
        Enum enumA00 = AbstractC18040lW.A00(MK9.class, str);
        C06D.A02(enumA00);
        lov.A01((MK9) enumA00, "legal_info_type");
        return lov;
    }

    public static C45100LOr A07(Map map) {
        Object obj = map.get("id");
        C06D.A02(obj);
        C45100LOr c45100LOr = new C45100LOr();
        c45100LOr.A06("shipping_address_id", (Long) obj);
        return c45100LOr;
    }

    public static Long A08(Object obj, Map map) {
        Object obj2 = map.get(obj);
        C06D.A02(obj2);
        return (Long) obj2;
    }

    public static String A09(Object obj, Map map) {
        Object obj2 = map.get(obj);
        C06D.A02(obj2);
        return (String) obj2;
    }

    public static String A0A(String str) {
        String str2;
        switch (str.hashCode()) {
            case -2025722585:
                str2 = "edit_email";
                break;
            case 330394238:
                str2 = "add_email";
                break;
            default:
                return "phone";
        }
        return str.equals(str2) ? "email" : "phone";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0b34  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0c35  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0384  */
    @Override // p000X.InterfaceC50570OZf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Beu(String str, Map map) {
        C46916MWe c46916MWe;
        C45101LOs c45101LOs;
        String str2;
        C46916MWe c46916MWe2;
        AbstractC09640Lv abstractC09640LvA04;
        C46916MWe c46916MWe3;
        C46916MWe c46916MWe4;
        String str3;
        String str4;
        Long lA08;
        C46916MWe c46916MWe5;
        EnumC56833SXv enumC56833SXv;
        InterfaceC12540aG interfaceC12540aGA00;
        String str5;
        AbstractC09640Lv loh;
        InterfaceC12540aG interfaceC12540aGA002;
        String str6;
        C46916MWe c46916MWe6;
        String str7;
        String str8;
        C46916MWe c46916MWe7;
        MKN mkn;
        C62112rg c62112rgA0A;
        Long l;
        String strA09;
        C46916MWe c46916MWe8;
        C46916MWe c46916MWe9;
        LOL lol;
        EnumC56833SXv enumC56833SXv2;
        Long lA082;
        C46916MWe c46916MWe10;
        LOL lol2;
        EnumC56833SXv enumC56833SXv3;
        C62112rg c62112rgA0A2;
        C46916MWe c46916MWe11;
        LOL lolA02;
        String str9;
        C62112rg c62112rgA0A3;
        LOK lokA01;
        C62112rg c62112rgA0A4;
        LOK lokA012;
        C62112rg c62112rgA0A5;
        LOK lok;
        C62112rg c62112rgA0A6;
        C62112rg c62112rgA0A7;
        C62112rg c62112rgA0A8;
        C06D.A02(map);
        String strA092 = A09("session_id", map);
        EnumC56835SXy enumC56835SXy = EnumC56835SXy.A02;
        if (map.containsKey("product")) {
            enumC56835SXy = (EnumC56835SXy) AbstractC44814L6t.A0h(EnumC56835SXy.class, EnumC56835SXy.A0N, A09("product", map));
        }
        N6V.A01(strA092);
        N6V.A00(enumC56835SXy);
        char c = '\uffff';
        switch (str.hashCode()) {
            case -2079260116:
                if (str.equals("fbpay_delete_phone_cancel")) {
                    c = 0;
                    break;
                }
                break;
            case -2059230984:
                if (str.equals("fbpay_add_shipping_address_success")) {
                    c = 1;
                    break;
                }
                break;
            case -1956265552:
                if (str.equals("fbpay_edit_shipping_address_failure")) {
                    c = 2;
                    break;
                }
                break;
            case -1892599704:
                if (str.equals("fbpay_delete_shipping_address_success")) {
                    c = 3;
                    break;
                }
                break;
            case -1729317994:
                if (str.equals("fbpay_delete_phone_click")) {
                    c = 4;
                    break;
                }
                break;
            case -1672780296:
                if (str.equals("set_default_payment_method_display")) {
                    c = 5;
                    break;
                }
                break;
            case -1669344232:
                if (str.equals("fbpay_delete_phone_failure")) {
                    c = 6;
                    break;
                }
                break;
            case -1488661434:
                if (str.equals("fbpay_delete_email_failure")) {
                    c = 7;
                    break;
                }
                break;
            case -1402887998:
                if (str.equals("user_add_credential_enter")) {
                    c = '\b';
                    break;
                }
                break;
            case -1383751873:
                if (str.equals("user_edit_legalinfo_enter")) {
                    c = '\t';
                    break;
                }
                break;
            case -1380694978:
                if (str.equals("fbpay_delete_email_cancel")) {
                    c = '\n';
                    break;
                }
                break;
            case -1349640606:
                if (str.equals("fbpay_remove_paypal_fail")) {
                    c = 11;
                    break;
                }
                break;
            case -1349252927:
                if (str.equals("fbpay_remove_paypal_save")) {
                    c = '\f';
                    break;
                }
                break;
            case -1296878591:
                if (str.equals("fbpay_add_phone_success")) {
                    c = '\r';
                    break;
                }
                break;
            case -1280394198:
                if (str.equals("client_load_recurringpayments_init")) {
                    c = 14;
                    break;
                }
                break;
            case -1278635393:
                if (str.equals("fbpay_add_shipping_address_failure")) {
                    c = 15;
                    break;
                }
                break;
            case -1235105309:
                if (str.equals("fbpay_edit_email_click")) {
                    c = 16;
                    break;
                }
                break;
            case -1223435893:
                if (str.equals("user_edit_currency_enter")) {
                    c = 17;
                    break;
                }
                break;
            case -1222211672:
                if (str.equals("user_click_credential_atomic")) {
                    c = 18;
                    break;
                }
                break;
            case -1202826582:
                if (str.equals("client_edit_legalinfo_success")) {
                    c = 19;
                    break;
                }
                break;
            case -1166300159:
                if (str.equals("fbpay_remove_card_cancel")) {
                    c = 20;
                    break;
                }
                break;
            case -1140898335:
                if (str.equals("client_load_fbpayhub_init")) {
                    c = 21;
                    break;
                }
                break;
            case -1116195793:
                if (str.equals("fbpay_add_email_success")) {
                    c = 22;
                    break;
                }
                break;
            case -1112004113:
                if (str.equals("fbpay_delete_shipping_address_failure")) {
                    c = 23;
                    break;
                }
                break;
            case -1071932498:
                if (str.equals("user_click_target_atomic")) {
                    c = 24;
                    break;
                }
                break;
            case -1017640239:
                if (str.equals("set_p2p_default_method_success")) {
                    c = 25;
                    break;
                }
                break;
            case -1017177312:
                if (str.equals("user_click_paymentactivity_atomic")) {
                    c = 26;
                    break;
                }
                break;
            case -922082262:
                if (str.equals("fbpay_add_card_click")) {
                    c = 27;
                    break;
                }
                break;
            case -921508661:
                if (str.equals("user_click_recurringpayments_atomic")) {
                    c = 28;
                    break;
                }
                break;
            case -904920559:
                if (str.equals("currency_selector_success")) {
                    c = 29;
                    break;
                }
                break;
            case -876529164:
                if (str.equals("user_add_credential_exit")) {
                    c = 30;
                    break;
                }
                break;
            case -865052097:
                if (str.equals("client_load_paymentactivity_init")) {
                    c = 31;
                    break;
                }
                break;
            case -860891980:
                if (str.equals("fbpay_add_email_click")) {
                    c = ' ';
                    break;
                }
                break;
            case -859606767:
                if (str.equals("user_edit_credential_enter")) {
                    c = '!';
                    break;
                }
                break;
            case -733416627:
                if (str.equals("user_add_shippingaddress_enter")) {
                    c = '\"';
                    break;
                }
                break;
            case -687868432:
                if (str.equals("user_edit_defaultcredential_enter")) {
                    c = '#';
                    break;
                }
                break;
            case -657184122:
                if (str.equals("client_load_legalinfo_success")) {
                    c = '$';
                    break;
                }
                break;
            case -580829748:
                if (str.equals("set_b2c_default_method_success")) {
                    c = '%';
                    break;
                }
                break;
            case -573578433:
                if (str.equals("client_remove_credential_fail")) {
                    c = '&';
                    break;
                }
                break;
            case -546547996:
                if (str.equals("fbpay_add_card_display")) {
                    c = '\'';
                    break;
                }
                break;
            case -545346713:
                if (str.equals("user_add_contact_enter")) {
                    c = '(';
                    break;
                }
                break;
            case -516283000:
                if (str.equals("fbpay_add_phone_failure")) {
                    c = ')';
                    break;
                }
                break;
            case -495059705:
                if (str.equals("fbpay_add_paypal_succeed")) {
                    c = '*';
                    break;
                }
                break;
            case -483686284:
                if (str.equals("client_load_paymentactivity_success")) {
                    c = '+';
                    break;
                }
                break;
            case -471261953:
                if (str.equals("user_edit_credential_submit")) {
                    c = ',';
                    break;
                }
                break;
            case -433054293:
                if (str.equals("client_load_paymentsettings_init")) {
                    c = '-';
                    break;
                }
                break;
            case -432653470:
                if (str.equals("client_load_fbpayhubhome_init")) {
                    c = '.';
                    break;
                }
                break;
            case -423810144:
                if (str.equals("client_load_credential_success")) {
                    c = '/';
                    break;
                }
                break;
            case -407827867:
                if (str.equals("fbpay_remove_card_fail")) {
                    c = '0';
                    break;
                }
                break;
            case -407440188:
                if (str.equals("fbpay_remove_card_save")) {
                    c = '1';
                    break;
                }
                break;
            case -375359241:
                if (str.equals("user_click_auth_atomic")) {
                    c = '2';
                    break;
                }
                break;
            case -335600202:
                if (str.equals("fbpay_add_email_failure")) {
                    c = '3';
                    break;
                }
                break;
            case -237044648:
                if (str.equals("set_p2p_default_method_failure")) {
                    c = '4';
                    break;
                }
                break;
            case -158857220:
                if (str.equals("client_edit_credential_success")) {
                    c = '5';
                    break;
                }
                break;
            case -139437399:
                if (str.equals("client_load_recurringpayments_success")) {
                    c = '6';
                    break;
                }
                break;
            case -138634896:
                if (str.equals("fbpay_edit_phone_success")) {
                    c = '7';
                    break;
                }
                break;
            case -133110930:
                if (str.equals("user_add_credential_submit")) {
                    c = '8';
                    break;
                }
                break;
            case -124324968:
                if (str.equals("currency_selector_failure")) {
                    c = '9';
                    break;
                }
                break;
            case -10242882:
                if (str.equals("fbpay_remove_paypal_cancel")) {
                    c = ':';
                    break;
                }
                break;
            case 42047902:
                if (str.equals("fbpay_edit_email_success")) {
                    c = ';';
                    break;
                }
                break;
            case 44000729:
                if (str.equals("fbpay_see_more_orders_click")) {
                    c = '<';
                    break;
                }
                break;
            case 82014619:
                if (str.equals("fbpay_remove_card_succeed")) {
                    c = '=';
                    break;
                }
                break;
            case 127833653:
                if (str.equals("fbpay_edit_phone_click")) {
                    c = '>';
                    break;
                }
                break;
            case 143712189:
                if (str.equals("fbpay_add_shipping_address_click")) {
                    c = '?';
                    break;
                }
                break;
            case 199765843:
                if (str.equals("set_b2c_default_method_failure")) {
                    c = '@';
                    break;
                }
                break;
            case 202346795:
                if (str.equals("fbpay_edit_card_fail")) {
                    c = 'A';
                    break;
                }
                break;
            case 202734474:
                if (str.equals("fbpay_edit_card_save")) {
                    c = 'B';
                    break;
                }
                break;
            case 209484900:
                if (str.equals("fbpay_add_card_succeed")) {
                    c = 'C';
                    break;
                }
                break;
            case 239794977:
                if (str.equals("fbpay_remove_card_click")) {
                    c = 'D';
                    break;
                }
                break;
            case 285575572:
                if (str.equals("fbpay_add_payment_method_click")) {
                    c = 'E';
                    break;
                }
                break;
            case 292863669:
                if (str.equals("user_click_contact_atomic")) {
                    c = 'F';
                    break;
                }
                break;
            case 294723576:
                if (str.equals("fbpay_edit_paypal_display")) {
                    c = 'G';
                    break;
                }
                break;
            case 403826077:
                if (str.equals("user_click_receipt_atomic")) {
                    c = 'H';
                    break;
                }
                break;
            case 460108945:
                if (str.equals("user_edit_legalinfo_submit")) {
                    c = 'I';
                    break;
                }
                break;
            case 472693638:
                if (str.equals("client_load_fbpaybranding_success")) {
                    c = 'J';
                    break;
                }
                break;
            case 491541880:
                if (str.equals("user_edit_contact_enter")) {
                    c = 'K';
                    break;
                }
                break;
            case 496889969:
                if (str.equals("client_load_fbpayhubhome_success")) {
                    c = 'L';
                    break;
                }
                break;
            case 502046982:
                if (str.equals("fbpay_add_phone_click")) {
                    c = 'M';
                    break;
                }
                break;
            case 555771726:
                if (str.equals("user_click_fbpaybranding_atomic")) {
                    c = 'N';
                    break;
                }
                break;
            case 557659136:
                if (str.equals("user_edit_defaultcredential_submit")) {
                    c = 'O';
                    break;
                }
                break;
            case 641960695:
                if (str.equals("fbpay_edit_phone_failure")) {
                    c = 'P';
                    break;
                }
                break;
            case 658879254:
                if (str.equals("currency_selector_click")) {
                    c = 'Q';
                    break;
                }
                break;
            case 682827319:
                if (str.equals("user_click_fbpayhubhome_atomic")) {
                    c = 'R';
                    break;
                }
                break;
            case 737740693:
                if (str.equals("fbpay_edit_card_display")) {
                    c = 'S';
                    break;
                }
                break;
            case 802072808:
                if (str.equals("fbpay_edit_shipping_address_display")) {
                    c = 'T';
                    break;
                }
                break;
            case 822643493:
                if (str.equals("fbpay_edit_email_failure")) {
                    c = 'U';
                    break;
                }
                break;
            case 824493063:
                if (str.equals("fbpay_payment_history_see_all_click")) {
                    c = 'V';
                    break;
                }
                break;
            case 896792218:
                if (str.equals("client_load_currency_success")) {
                    c = 'W';
                    break;
                }
                break;
            case 950441902:
                if (str.equals("client_load_view_success")) {
                    c = 'X';
                    break;
                }
                break;
            case 1011441652:
                if (str.equals("client_add_credential_fail")) {
                    c = 'Y';
                    break;
                }
                break;
            case 1062730846:
                if (str.equals("user_edit_shippingaddress_enter")) {
                    c = 'Z';
                    break;
                }
                break;
            case 1088994128:
                if (str.equals("fbpay_delete_phone_display")) {
                    c = '[';
                    break;
                }
                break;
            case 1108371140:
                if (str.equals("fbpay_remove_paypal_click")) {
                    c = '\\';
                    break;
                }
                break;
            case 1126246190:
                if (str.equals("fbpay_edit_shipping_address_click")) {
                    c = ']';
                    break;
                }
                break;
            case 1202710340:
                if (str.equals("fbpay_delete_email_click")) {
                    c = '^';
                    break;
                }
                break;
            case 1235841421:
                if (str.equals("fbpay_add_paypal_click")) {
                    c = '_';
                    break;
                }
                break;
            case 1238233860:
                if (str.equals("user_click_recurringreceipt_atomic")) {
                    c = '`';
                    break;
                }
                break;
            case 1269676926:
                if (str.equals("fbpay_delete_email_display")) {
                    c = 'a';
                    break;
                }
                break;
            case 1286870649:
                if (str.equals("fbpay_add_paypal_fail")) {
                    c = 'b';
                    break;
                }
                break;
            case 1409624719:
                if (str.equals("user_click_shippingaddress_atomic")) {
                    c = 'c';
                    break;
                }
                break;
            case 1419293762:
                if (str.equals("client_remove_credential_success")) {
                    c = 'd';
                    break;
                }
                break;
            case 1429746583:
                if (str.equals("client_load_receipt_success")) {
                    c = 'e';
                    break;
                }
                break;
            case 1434428437:
                if (str.equals("fbpay_support_and_help_click")) {
                    c = 'f';
                    break;
                }
                break;
            case 1437968452:
                if (str.equals("client_load_recurringreceipt_success")) {
                    c = 'g';
                    break;
                }
                break;
            case 1440873864:
                if (str.equals("client_load_paymentsettings_success")) {
                    c = 'h';
                    break;
                }
                break;
            case 1479702967:
                if (str.equals("fbpay_add_shipping_address_display")) {
                    c = 'i';
                    break;
                }
                break;
            case 1488928148:
                if (str.equals("fbpay_transactions_details_click")) {
                    c = 'j';
                    break;
                }
                break;
            case 1493773589:
                if (str.equals("fbpay_edit_card_succeed")) {
                    c = 'k';
                    break;
                }
                break;
            case 1558106153:
                if (str.equals("fbpay_edit_shipping_address_success")) {
                    c = 'l';
                    break;
                }
                break;
            case 1560051838:
                if (str.equals("fbpay_remove_paypal_succeed")) {
                    c = 'm';
                    break;
                }
                break;
            case 1632902204:
                if (str.equals("fbpay_add_card_fail")) {
                    c = 'n';
                    break;
                }
                break;
            case 1633289883:
                if (str.equals("fbpay_add_card_save")) {
                    c = 'o';
                    break;
                }
                break;
            case 1646334247:
                if (str.equals("fbpay_delete_shipping_address_display")) {
                    c = 'p';
                    break;
                }
                break;
            case 1679496565:
                if (str.equals("fbpay_delete_shipping_address_cancel")) {
                    c = 'q';
                    break;
                }
                break;
            case 1704795607:
                if (str.equals("client_edit_legalinfo_fail")) {
                    c = 'r';
                    break;
                }
                break;
            case 1815851916:
                if (str.equals("user_click_paymentsettings_atomic")) {
                    c = 's';
                    break;
                }
                break;
            case 1833286085:
                if (str.equals("client_edit_credential_fail")) {
                    c = 't';
                    break;
                }
                break;
            case 1845027473:
                if (str.equals("fbpay_delete_phone_success")) {
                    c = 'u';
                    break;
                }
                break;
            case 1882193773:
                if (str.equals("client_add_credential_success")) {
                    c = 'v';
                    break;
                }
                break;
            case 1947910333:
                if (str.equals("user_click_defaultcredential_atomic")) {
                    c = 'w';
                    break;
                }
                break;
            case 1970065401:
                if (str.equals("user_remove_credential_submit")) {
                    c = 'x';
                    break;
                }
                break;
            case 1982946812:
                if (str.equals("fbpay_security_click")) {
                    c = 'y';
                    break;
                }
                break;
            case 1990882326:
                if (str.equals("fbpay_contact_click")) {
                    c = 'z';
                    break;
                }
                break;
            case 2008337727:
                if (str.equals("user_remove_credential_exit")) {
                    c = '{';
                    break;
                }
                break;
            case 2025710271:
                if (str.equals("fbpay_delete_email_success")) {
                    c = '|';
                    break;
                }
                break;
            case 2028877696:
                if (str.equals("client_load_stars_success")) {
                    c = '}';
                    break;
                }
                break;
            case 2114271780:
                if (str.equals("user_click_accountlinking_atomic")) {
                    c = '~';
                    break;
                }
                break;
            case 2128639703:
                if (str.equals("user_remove_credential_enter")) {
                    c = '\u007f';
                    break;
                }
                break;
            case 2132710189:
                if (str.equals("fbpay_delete_shipping_address_click")) {
                    c = '\u0080';
                    break;
                }
                break;
        }
        String str10 = "add_card";
        switch (c) {
            case 0:
                abstractC09640LvA04 = A01(A08("id", map), "phone", "remove_phone_cancel");
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "user_remove_contact_cancel";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                    AbstractC44810L6p.A1A(abstractC09640LvA04, c62112rgA0A);
                    c62112rgA0A.A7f("session_id", AbstractC47526Mjo.A00);
                    c62112rgA0A.A7f("product_type", AbstractC47525Mjn.A00);
                    String str11 = MKL.ANDROID.mValue;
                    C24750yX.A0C(str11);
                    c62112rgA0A.A7f("platform", str11);
                    c62112rgA0A.A6X("actual_event_time", AnonymousClass002.A06());
                    c62112rgA0A.Beo();
                    break;
                }
                break;
            case 1:
                Object obj = map.get("data");
                C06D.A02(obj);
                String id = ((InterfaceC50825Oet) obj).getId();
                C06D.A02(id);
                Long lA0c = C18O.A0c(id);
                abstractC09640LvA04 = new C45100LOr();
                abstractC09640LvA04.A06("shipping_address_id", lA0c);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "client_add_shippingaddress_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 2:
                abstractC09640LvA04 = A07(map);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "client_edit_shippingaddress_fail";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 3:
                abstractC09640LvA04 = A07(map);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "client_remove_shippingaddress_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 4:
                LOK lokA013 = A01(A08("id", map), "phone", "remove_phone_save");
                C62112rg c62112rgA0A9 = C18O.A0A(this.A00.A00, "user_remove_contact_submit");
                if (c62112rgA0A9.isSampled()) {
                    AbstractC47526Mjo.A00(lokA013, c62112rgA0A9);
                    AbstractC93764aE.A0t(c62112rgA0A9);
                    break;
                }
                break;
            case 5:
                Long l2 = (Long) AbstractC104534v3.A00("id", map);
                C46916MWe c46916MWe12 = this.A00;
                loh = A05(l2);
                loh.A07("view_name", "set_default_payment");
                interfaceC12540aGA002 = c46916MWe12.A00;
                str6 = "client_load_defaultcredential_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("session_id", strA092);
                    AbstractC22363AkO.A15(enumC56835SXy, loh, c62112rgA0A);
                    c62112rgA0A.Beo();
                    break;
                }
                break;
            case 6:
                abstractC09640LvA04 = A01(A08("id", map), "phone", null);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "client_remove_contact_fail";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 7:
                abstractC09640LvA04 = A01(A08("id", map), "email", null);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "client_remove_contact_fail";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '\b':
                String strA093 = A09("target_name", map);
                String strA094 = A09("credential_type", map);
                c46916MWe3 = this.A00;
                abstractC09640LvA04 = A04(null, strA094, strA093, null);
                interfaceC12540aGA00 = c46916MWe3.A00;
                str5 = "user_add_credential_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '\t':
                String strA0i = AbstractC44813L6s.A0i("target_name", map);
                String strA0i2 = AbstractC44813L6s.A0i("legal_info_type", map);
                C46916MWe c46916MWe13 = this.A00;
                loh = A06(strA0i2);
                loh.A07("target_name", strA0i);
                interfaceC12540aGA002 = c46916MWe13.A00;
                str6 = "user_edit_legalinfo_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '\n':
                abstractC09640LvA04 = A01(A08("id", map), "email", "remove_email_cancel");
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "user_remove_contact_cancel";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 11:
                lA08 = A08("id", map);
                c46916MWe5 = this.A00;
                abstractC09640LvA04 = new LOL();
                enumC56833SXv = EnumC56833SXv.A02;
                abstractC09640LvA04.A01(enumC56833SXv, "credential_type");
                abstractC09640LvA04.A06("credential_id", lA08);
                interfaceC12540aGA00 = c46916MWe5.A00;
                str5 = "client_remove_credential_fail";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '\f':
                Long lA083 = A08("id", map);
                c46916MWe2 = this.A00;
                abstractC09640LvA04 = A02(lA083);
                str4 = "remove_paypal_save";
                abstractC09640LvA04.A07("target_name", str4);
                interfaceC12540aGA00 = c46916MWe2.A00;
                str5 = "user_remove_credential_submit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '\r':
                Object obj2 = map.get("data");
                C06D.A02(obj2);
                String id2 = ((InterfaceC50810Oee) obj2).getId();
                C06D.A02(id2);
                abstractC09640LvA04 = A01(C18O.A0c(id2), "phone", null);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "client_add_contact_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 14:
                loh = new C45098LOp();
                interfaceC12540aGA002 = A00(loh, this, "view_name", "recurring_payments");
                str6 = "client_load_recurringpayments_init";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 15:
                abstractC09640LvA04 = new C45100LOr();
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "client_add_shippingaddress_fail";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 16:
                lokA01 = A01(A08("id", map), "email", "edit_email_save");
                c62112rgA0A8 = C18O.A0A(this.A00.A00, "user_edit_contact_submit");
                if (!c62112rgA0A8.isSampled()) {
                    AbstractC47526Mjo.A00(lokA01, c62112rgA0A8);
                    AbstractC93764aE.A0t(c62112rgA0A8);
                    break;
                }
                break;
            case 17:
                String strA0i3 = AbstractC44813L6s.A0i("currency_code", map);
                C46916MWe c46916MWe14 = this.A00;
                loh = new LOM();
                loh.A07("currency_code", strA0i3);
                loh.A07("target_name", "edit_currency");
                interfaceC12540aGA002 = c46916MWe14.A00;
                str6 = "user_edit_currency_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 18:
                Long lA084 = A08("id", map);
                String strA095 = A09("target_name", map);
                String strA096 = A09("credential_type", map);
                C46916MWe c46916MWe15 = this.A00;
                abstractC09640LvA04 = A04(lA084, strA096, strA095, null);
                interfaceC12540aGA00 = c46916MWe15.A00;
                str5 = "user_click_credential_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 19:
                String strA0i4 = AbstractC44813L6s.A0i("legal_info_type", map);
                C46916MWe c46916MWe16 = this.A00;
                loh = A06(strA0i4);
                interfaceC12540aGA002 = c46916MWe16.A00;
                str6 = "client_edit_legalinfo_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 20:
                Long lA085 = A08("id", map);
                c46916MWe6 = this.A00;
                abstractC09640LvA04 = A03(lA085);
                str8 = "remove_card_cancel";
                abstractC09640LvA04.A07("target_name", str8);
                interfaceC12540aGA00 = c46916MWe6.A00;
                str5 = "user_remove_credential_exit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 21:
                String strA0t = AbstractC93744aC.A0t("referrer", map);
                MKK mkk = (MKK) AbstractC44814L6t.A0h(MKK.class, MKK.UNKNOWN, strA0t != null ? strA0t : "");
                String strA0t2 = AbstractC93744aC.A0t("view_name", map);
                LOT lot = new LOT();
                lot.A01(mkk, "referrer");
                if (strA0t2 != null) {
                    lot.A07("view_name", strA0t2);
                }
                c62112rgA0A = C18O.A0A(this.A00.A00, "client_load_fbpayhub_init");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("session_id", strA092);
                    AbstractC22363AkO.A15(enumC56835SXy, lot, c62112rgA0A);
                    AbstractC22352AkD.A1E(c62112rgA0A, Collections.singletonMap("raw_referrer", strA0t));
                    c62112rgA0A.Beo();
                    break;
                }
                break;
            case 22:
                Object obj3 = map.get("data");
                C06D.A02(obj3);
                String id3 = ((InterfaceC50809Oed) obj3).getId();
                C06D.A02(id3);
                abstractC09640LvA04 = A01(C18O.A0c(id3), "email", null);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "client_add_contact_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 23:
                abstractC09640LvA04 = A07(map);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "client_remove_shippingaddress_fail";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 24:
                String strA0i5 = AbstractC44813L6s.A0i("target_name", map);
                String strA0t3 = AbstractC93744aC.A0t("target_url", map);
                C45101LOs c45101LOs2 = new C45101LOs();
                c45101LOs2.A07("target_name", strA0i5);
                if (strA0t3 != null) {
                    c45101LOs2.A07("target_url", strA0t3);
                }
                this.A00.A00(enumC56835SXy, c45101LOs2, strA092);
                break;
            case 25:
                Long l3 = (Long) AbstractC104534v3.A00("id", map);
                c46916MWe7 = this.A00;
                loh = A05(l3);
                mkn = MKN.MESSENGER_P2P;
                loh.A01(mkn, "default_credential_type");
                interfaceC12540aGA002 = c46916MWe7.A00;
                str6 = "client_edit_defaultcredential_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 26:
            case 'V':
                loh = new C45094LOl();
                interfaceC12540aGA002 = A00(loh, this, "target_name", "payment_activity_see_all");
                str6 = "user_click_paymentactivity_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 27:
                c46916MWe3 = this.A00;
                abstractC09640LvA04 = new LOL();
                abstractC09640LvA04.A01(EnumC56833SXv.A01, "credential_type");
                abstractC09640LvA04.A07("target_name", str10);
                interfaceC12540aGA00 = c46916MWe3.A00;
                str5 = "user_add_credential_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 28:
                loh = new C45098LOp();
                interfaceC12540aGA002 = A00(loh, this, "target_name", "recurring_payments_see_all");
                str6 = "user_click_recurringpayments_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 29:
                String strA0i6 = AbstractC44813L6s.A0i("currency_code", map);
                C46916MWe c46916MWe17 = this.A00;
                loh = new LOM();
                loh.A07("currency_code", strA0i6);
                interfaceC12540aGA002 = c46916MWe17.A00;
                str6 = "client_edit_currency_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 30:
                String strA097 = A09("target_name", map);
                String strA098 = A09("credential_type", map);
                C46916MWe c46916MWe18 = this.A00;
                abstractC09640LvA04 = A04(null, strA098, strA097, null);
                interfaceC12540aGA00 = c46916MWe18.A00;
                str5 = "user_add_credential_exit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 31:
                loh = new C45094LOl();
                interfaceC12540aGA002 = A00(loh, this, "view_name", "payment_activity");
                str6 = "client_load_paymentactivity_init";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case ' ':
                LOK lokA014 = A01(null, "email", "add_email_save");
                C62112rg c62112rgA0A10 = C18O.A0A(this.A00.A00, "user_add_contact_submit");
                if (c62112rgA0A10.isSampled()) {
                    AbstractC47526Mjo.A00(lokA014, c62112rgA0A10);
                    AbstractC93764aE.A0t(c62112rgA0A10);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Long l4 = (Long) map.get("id");
                String strA099 = A09("target_name", map);
                String strA0910 = A09("credential_type", map);
                C46916MWe c46916MWe19 = this.A00;
                loh = A04(l4, strA0910, strA099, null);
                interfaceC12540aGA002 = c46916MWe19.A00;
                str6 = "user_edit_credential_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '\"':
                abstractC09640LvA04 = new C45100LOr();
                interfaceC12540aGA00 = A00(abstractC09640LvA04, this, "target_name", "add_shipping_address");
                str5 = "user_add_shippingaddress_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                Long l5 = (Long) AbstractC104534v3.A00("id", map);
                C46916MWe c46916MWe20 = this.A00;
                loh = A05(l5);
                loh.A07("target_name", "set_default_payment");
                interfaceC12540aGA002 = c46916MWe20.A00;
                str6 = "user_edit_defaultcredential_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '$':
                String strA0i7 = AbstractC44813L6s.A0i("view_name", map);
                String strA0i8 = AbstractC44813L6s.A0i("legal_info_type", map);
                C46916MWe c46916MWe21 = this.A00;
                loh = A06(strA0i8);
                loh.A07("view_name", strA0i7);
                interfaceC12540aGA002 = c46916MWe21.A00;
                str6 = "client_load_legalinfo_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Long l6 = (Long) AbstractC104534v3.A00("id", map);
                c46916MWe7 = this.A00;
                loh = A05(l6);
                mkn = MKN.CONSUMER;
                loh.A01(mkn, "default_credential_type");
                interfaceC12540aGA002 = c46916MWe7.A00;
                str6 = "client_edit_defaultcredential_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Long l7 = (Long) map.get("id");
                String strA0911 = A09("credential_type", map);
                c46916MWe5 = this.A00;
                abstractC09640LvA04 = A04(l7, strA0911, null, null);
                interfaceC12540aGA00 = c46916MWe5.A00;
                str5 = "client_remove_credential_fail";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c46916MWe4 = this.A00;
                abstractC09640LvA04 = new LOL();
                abstractC09640LvA04.A01(EnumC56833SXv.A01, "credential_type");
                str3 = "add_card";
                abstractC09640LvA04.A07("view_name", str3);
                interfaceC12540aGA00 = c46916MWe4.A00;
                str5 = "client_load_credential_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                String strA0912 = A09("target_name", map);
                abstractC09640LvA04 = A01(null, A0A(strA0912), strA0912);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "user_add_contact_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                lok = new LOK();
                lok.A07("contact_type", "phone");
                c62112rgA0A7 = C18O.A0A(this.A00.A00, "client_add_contact_fail");
                if (!c62112rgA0A7.isSampled()) {
                    AbstractC47526Mjo.A00(lok, c62112rgA0A7);
                    AbstractC93764aE.A0t(c62112rgA0A7);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c46916MWe8 = this.A00;
                l = (Long) map.get("id");
                strA09 = "paypal_ba";
                LOL lolA04 = A04(l, strA09, null, null);
                c62112rgA0A6 = C18O.A0A(c46916MWe8.A00, "client_add_credential_success");
                if (!c62112rgA0A6.isSampled()) {
                    AbstractC47526Mjo.A00(lolA04, c62112rgA0A6);
                    AbstractC93764aE.A0t(c62112rgA0A6);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                loh = new C45094LOl();
                interfaceC12540aGA002 = A00(loh, this, "view_name", "payment_activity");
                str6 = "client_load_paymentactivity_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case ',':
                Long l8 = (Long) map.get("id");
                String strA0913 = A09("target_name", map);
                String strA0914 = A09("credential_type", map);
                C46916MWe c46916MWe22 = this.A00;
                LOL lolA042 = A04(l8, strA0914, strA0913, null);
                C62112rg c62112rgA0A11 = C18O.A0A(c46916MWe22.A00, "user_edit_credential_submit");
                if (c62112rgA0A11.isSampled()) {
                    AbstractC47526Mjo.A00(lolA042, c62112rgA0A11);
                    AbstractC93764aE.A0t(c62112rgA0A11);
                    break;
                }
                break;
            case '-':
                loh = new C45095LOm();
                interfaceC12540aGA002 = A00(loh, this, "view_name", "payment_settings");
                str6 = "client_load_paymentsettings_init";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '.':
                loh = new LOQ();
                interfaceC12540aGA002 = A00(loh, this, "view_name", "fbpay_hub");
                str6 = "client_load_fbpayhubhome_init";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '/':
                Long l9 = (Long) map.get("id");
                String strA0915 = A09("view_name", map);
                String strA0916 = A09("credential_type", map);
                c46916MWe4 = this.A00;
                abstractC09640LvA04 = A04(l9, strA0916, null, strA0915);
                interfaceC12540aGA00 = c46916MWe4.A00;
                str5 = "client_load_credential_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                lA08 = A08("id", map);
                c46916MWe5 = this.A00;
                abstractC09640LvA04 = new LOL();
                enumC56833SXv = EnumC56833SXv.A01;
                abstractC09640LvA04.A01(enumC56833SXv, "credential_type");
                abstractC09640LvA04.A06("credential_id", lA08);
                interfaceC12540aGA00 = c46916MWe5.A00;
                str5 = "client_remove_credential_fail";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '1':
                Long lA086 = A08("id", map);
                c46916MWe2 = this.A00;
                abstractC09640LvA04 = A03(lA086);
                str4 = "remove_card_save";
                abstractC09640LvA04.A07("target_name", str4);
                interfaceC12540aGA00 = c46916MWe2.A00;
                str5 = "user_remove_credential_submit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                EnumC46655MKh enumC46655MKh = (EnumC46655MKh) AbstractC104534v3.A00("target_name", map);
                MKW mkw = (MKW) AbstractC104534v3.A00("auth_factor_type", map);
                C46916MWe c46916MWe23 = this.A00;
                loh = new LOJ();
                loh.A01(mkw, "auth_factor_type");
                loh.A01(enumC46655MKh, "target_name");
                interfaceC12540aGA002 = c46916MWe23.A00;
                str6 = "user_click_auth_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '3':
                lok = new LOK();
                lok.A07("contact_type", "email");
                c62112rgA0A7 = C18O.A0A(this.A00.A00, "client_add_contact_fail");
                if (!c62112rgA0A7.isSampled()) {
                }
                break;
            case '4':
                Long l10 = (Long) AbstractC104534v3.A00("id", map);
                C46916MWe c46916MWe24 = this.A00;
                LON lonA05 = A05(l10);
                lonA05.A01(MKN.MESSENGER_P2P, "default_credential_type");
                C62112rg c62112rgA0A12 = C18O.A0A(c46916MWe24.A00, "client_edit_defaultcredential_fail");
                if (c62112rgA0A12.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A12, strA092);
                    AbstractC22363AkO.A15(enumC56835SXy, lonA05, c62112rgA0A12);
                    c62112rgA0A12.Beo();
                    break;
                }
                break;
            case '5':
                Long l11 = (Long) map.get("id");
                String strA0917 = A09("credential_type", map);
                C46916MWe c46916MWe25 = this.A00;
                LOL lolA043 = A04(l11, strA0917, null, null);
                C62112rg c62112rgA0A13 = C18O.A0A(c46916MWe25.A00, "client_edit_credential_success");
                if (c62112rgA0A13.isSampled()) {
                    AbstractC47526Mjo.A00(lolA043, c62112rgA0A13);
                    AbstractC93764aE.A0t(c62112rgA0A13);
                    break;
                }
                break;
            case '6':
                loh = new C45098LOp();
                interfaceC12540aGA002 = A00(loh, this, "view_name", "recurring_payments");
                str6 = "client_load_recurringpayments_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '7':
                lokA012 = A01(A08("id", map), "phone", null);
                c62112rgA0A5 = C18O.A0A(this.A00.A00, "client_edit_contact_success");
                if (!c62112rgA0A5.isSampled()) {
                    AbstractC47526Mjo.A00(lokA012, c62112rgA0A5);
                    AbstractC93764aE.A0t(c62112rgA0A5);
                    break;
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                String strA0918 = A09("target_name", map);
                String strA0919 = A09("credential_type", map);
                C46916MWe c46916MWe26 = this.A00;
                LOL lolA044 = A04(null, strA0919, strA0918, null);
                C62112rg c62112rgA0A14 = C18O.A0A(c46916MWe26.A00, "user_add_credential_submit");
                if (c62112rgA0A14.isSampled()) {
                    AbstractC47526Mjo.A00(lolA044, c62112rgA0A14);
                    AbstractC93764aE.A0t(c62112rgA0A14);
                    break;
                }
                break;
            case '9':
                String strA0i9 = AbstractC44813L6s.A0i("currency_code", map);
                C46916MWe c46916MWe27 = this.A00;
                loh = new LOM();
                loh.A07("currency_code", strA0i9);
                interfaceC12540aGA002 = c46916MWe27.A00;
                str6 = "client_edit_currency_fail";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case ':':
                Long lA087 = A08("id", map);
                c46916MWe6 = this.A00;
                abstractC09640LvA04 = A02(lA087);
                str8 = "remove_paypal_cancel";
                abstractC09640LvA04.A07("target_name", str8);
                interfaceC12540aGA00 = c46916MWe6.A00;
                str5 = "user_remove_credential_exit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case ';':
                lokA012 = A01(A08("id", map), "email", null);
                c62112rgA0A5 = C18O.A0A(this.A00.A00, "client_edit_contact_success");
                if (!c62112rgA0A5.isSampled()) {
                }
                break;
            case '<':
                c46916MWe = this.A00;
                c45101LOs = new C45101LOs();
                str2 = "orders_see_all";
                c45101LOs.A07("target_name", str2);
                c46916MWe.A00(enumC56835SXy, c45101LOs, strA092);
                break;
            case '=':
                lA082 = A08("id", map);
                c46916MWe10 = this.A00;
                lol2 = new LOL();
                enumC56833SXv3 = EnumC56833SXv.A01;
                lol2.A01(enumC56833SXv3, "credential_type");
                lol2.A06("credential_id", lA082);
                c62112rgA0A4 = C18O.A0A(c46916MWe10.A00, "client_remove_credential_success");
                if (!c62112rgA0A4.isSampled()) {
                    AbstractC47526Mjo.A00(lol2, c62112rgA0A4);
                    AbstractC93764aE.A0t(c62112rgA0A4);
                    break;
                }
                break;
            case '>':
                lokA01 = A01(A08("id", map), "phone", "edit_phone_save");
                c62112rgA0A8 = C18O.A0A(this.A00.A00, "user_edit_contact_submit");
                if (!c62112rgA0A8.isSampled()) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                abstractC09640LvA04 = new C45100LOr();
                interfaceC12540aGA00 = A00(abstractC09640LvA04, this, "target_name", "add_shipping_address_save");
                str5 = "user_add_shippingaddress_submit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '@':
                Long l12 = (Long) AbstractC104534v3.A00("id", map);
                C46916MWe c46916MWe28 = this.A00;
                LON lonA052 = A05(l12);
                lonA052.A01(MKN.CONSUMER, "default_credential_type");
                C62112rg c62112rgA0A15 = C18O.A0A(c46916MWe28.A00, "client_edit_defaultcredential_fail");
                if (c62112rgA0A15.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A15, strA092);
                    AbstractC22363AkO.A15(enumC56835SXy, lonA052, c62112rgA0A15);
                    c62112rgA0A15.Beo();
                    break;
                }
                break;
            case 'A':
                Long lA088 = A08("id", map);
                C46916MWe c46916MWe29 = this.A00;
                LOL lolA03 = A03(lA088);
                C62112rg c62112rgA0A16 = C18O.A0A(c46916MWe29.A00, "client_edit_credential_fail");
                if (c62112rgA0A16.isSampled()) {
                    AbstractC47526Mjo.A00(lolA03, c62112rgA0A16);
                    AbstractC93764aE.A0t(c62112rgA0A16);
                    break;
                }
                break;
            case 'B':
                Long lA089 = A08("id", map);
                C46916MWe c46916MWe30 = this.A00;
                LOL lolA032 = A03(lA089);
                lolA032.A07("target_name", "edit_card_save");
                C62112rg c62112rgA0A17 = C18O.A0A(c46916MWe30.A00, "user_edit_credential_submit");
                if (c62112rgA0A17.isSampled()) {
                    AbstractC47526Mjo.A00(lolA032, c62112rgA0A17);
                    AbstractC93764aE.A0t(c62112rgA0A17);
                    break;
                }
                break;
            case 'C':
                Object obj4 = map.get("data");
                if (obj4 instanceof FbPayCreditCard) {
                    str7 = ((FbPayCreditCard) obj4).A08;
                } else if (obj4 instanceof String) {
                    str7 = (String) obj4;
                }
                Long lA0c2 = C18O.A0c(str7);
                if (lA0c2 != null) {
                    C46916MWe c46916MWe31 = this.A00;
                    LOL lolA033 = A03(lA0c2);
                    C62112rg c62112rgA0A18 = C18O.A0A(c46916MWe31.A00, "client_add_credential_success");
                    if (c62112rgA0A18.isSampled()) {
                        AbstractC47526Mjo.A00(lolA033, c62112rgA0A18);
                        AbstractC93764aE.A0t(c62112rgA0A18);
                        break;
                    }
                }
                break;
            case 'D':
                Long lA0810 = A08("id", map);
                c46916MWe11 = this.A00;
                lolA02 = A03(lA0810);
                str9 = "remove_card";
                lolA02.A07("target_name", str9);
                c62112rgA0A3 = C18O.A0A(c46916MWe11.A00, "user_remove_credential_enter");
                if (!c62112rgA0A3.isSampled()) {
                    AbstractC47526Mjo.A00(lolA02, c62112rgA0A3);
                    AbstractC93764aE.A0t(c62112rgA0A3);
                    break;
                }
                break;
            case 'E':
                c46916MWe = this.A00;
                c45101LOs = new C45101LOs();
                str2 = "add_payment_method";
                c45101LOs.A07("target_name", str2);
                c46916MWe.A00(enumC56835SXy, c45101LOs, strA092);
                break;
            case 'F':
            case 'z':
                String strA0c = AnonymousClass001.A0c("target_name", map);
                if (strA0c == null) {
                    strA0c = "contact_settings";
                }
                abstractC09640LvA04 = new LOK();
                interfaceC12540aGA00 = A00(abstractC09640LvA04, this, "target_name", strA0c);
                str5 = "user_click_contact_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'G':
                Long lA0811 = A08("id", map);
                c46916MWe4 = this.A00;
                abstractC09640LvA04 = A02(lA0811);
                str3 = "edit_paypal";
                abstractC09640LvA04.A07("view_name", str3);
                interfaceC12540aGA00 = c46916MWe4.A00;
                str5 = "client_load_credential_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'H':
            case 'j':
                Long lA0812 = A08("transaction_id", map);
                loh = new C45097LOo();
                loh.A06("receipt_id", lA0812);
                interfaceC12540aGA002 = A00(loh, this, "target_name", "receipt");
                str6 = "user_click_receipt_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'I':
                String strA0i10 = AbstractC44813L6s.A0i("target_name", map);
                String strA0i11 = AbstractC44813L6s.A0i("legal_info_type", map);
                C46916MWe c46916MWe32 = this.A00;
                loh = A06(strA0i11);
                loh.A07("target_name", strA0i10);
                interfaceC12540aGA002 = c46916MWe32.A00;
                str6 = "user_edit_legalinfo_submit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'J':
                C46916MWe c46916MWe33 = this.A00;
                loh = new LOS();
                loh.A07("view_name", "fbpay_branding");
                interfaceC12540aGA002 = c46916MWe33.A00;
                str6 = "client_load_fbpaybranding_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'K':
                Long lA0813 = A08("id", map);
                String strA0920 = A09("target_name", map);
                abstractC09640LvA04 = A01(lA0813, A0A(strA0920), strA0920);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "user_edit_contact_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'L':
                loh = new LOQ();
                interfaceC12540aGA002 = A00(loh, this, "view_name", "fbpay_hub");
                str6 = "client_load_fbpayhubhome_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'M':
                LOK lokA015 = A01(null, "phone", "add_phone_save");
                C62112rg c62112rgA0A19 = C18O.A0A(this.A00.A00, "user_add_contact_submit");
                if (c62112rgA0A19.isSampled()) {
                    AbstractC47526Mjo.A00(lokA015, c62112rgA0A19);
                    AbstractC93764aE.A0t(c62112rgA0A19);
                    break;
                }
                break;
            case 'N':
                String strA0i12 = AbstractC44813L6s.A0i("target_url", map);
                C46916MWe c46916MWe34 = this.A00;
                loh = new LOS();
                loh.A07("target_name", "fbpay_branding_learn_more");
                loh.A07("target_url", strA0i12);
                interfaceC12540aGA002 = c46916MWe34.A00;
                str6 = "user_click_fbpaybranding_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'O':
                Long l13 = (Long) AbstractC104534v3.A00("id", map);
                C46916MWe c46916MWe35 = this.A00;
                loh = A05(l13);
                loh.A07("target_name", "set_default_payment_save");
                interfaceC12540aGA002 = c46916MWe35.A00;
                str6 = "user_edit_defaultcredential_submit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'P':
                LOK lokA016 = A01(A08("id", map), "phone", null);
                C62112rg c62112rgA0A20 = C18O.A0A(this.A00.A00, "client_edit_contact_fail");
                if (c62112rgA0A20.isSampled()) {
                    AbstractC47526Mjo.A00(lokA016, c62112rgA0A20);
                    AbstractC93764aE.A0t(c62112rgA0A20);
                    break;
                }
                break;
            case 'Q':
                String strA0i13 = AbstractC44813L6s.A0i("currency_code", map);
                C46916MWe c46916MWe36 = this.A00;
                loh = new LOM();
                loh.A07("currency_code", strA0i13);
                loh.A07("target_name", "edit_currency_save");
                interfaceC12540aGA002 = c46916MWe36.A00;
                str6 = "user_edit_currency_submit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'R':
                String strA0921 = A09("view_name", map);
                loh = new LOQ();
                interfaceC12540aGA002 = A00(loh, this, "view_name", strA0921);
                str6 = "user_click_fbpayhubhome_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'S':
                Long lA0814 = A08("id", map);
                c46916MWe4 = this.A00;
                abstractC09640LvA04 = A03(lA0814);
                str3 = "edit_card";
                abstractC09640LvA04.A07("view_name", str3);
                interfaceC12540aGA00 = c46916MWe4.A00;
                str5 = "client_load_credential_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'T':
                Long lA0815 = A08("id", map);
                C45100LOr c45100LOr = new C45100LOr();
                c45100LOr.A07("view_name", "edit_shipping_address");
                c45100LOr.A06("shipping_address_id", lA0815);
                C62112rg c62112rgA0A21 = C18O.A0A(this.A00.A00, "client_load_shippingaddress_success");
                if (c62112rgA0A21.isSampled()) {
                    AbstractC47526Mjo.A00(c45100LOr, c62112rgA0A21);
                    AbstractC93764aE.A0t(c62112rgA0A21);
                    break;
                }
                break;
            case 'U':
                LOK lokA017 = A01(A08("id", map), "email", null);
                C62112rg c62112rgA0A22 = C18O.A0A(this.A00.A00, "client_edit_contact_fail");
                if (c62112rgA0A22.isSampled()) {
                    AbstractC47526Mjo.A00(lokA017, c62112rgA0A22);
                    AbstractC93764aE.A0t(c62112rgA0A22);
                    break;
                }
                break;
            case 'W':
                String strA0i14 = AbstractC44813L6s.A0i("currency_code", map);
                C46916MWe c46916MWe37 = this.A00;
                loh = new LOM();
                loh.A07("currency_code", strA0i14);
                loh.A07("view_name", "edit_currency");
                interfaceC12540aGA002 = c46916MWe37.A00;
                str6 = "client_load_currency_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'X':
                String strA0i15 = AbstractC44813L6s.A0i("view_name", map);
                C46916MWe c46916MWe38 = this.A00;
                C45103LOu c45103LOu = new C45103LOu();
                Enum enumA00 = AbstractC18040lW.A00(EnumC46658MKk.class, strA0i15);
                C06D.A02(enumA00);
                c45103LOu.A01((EnumC46658MKk) enumA00, "view_name");
                C62112rg c62112rgA0A23 = C18O.A0A(c46916MWe38.A00, "client_load_view_success");
                if (c62112rgA0A23.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A23, strA092);
                    AbstractC22363AkO.A15(enumC56835SXy, c45103LOu, c62112rgA0A23);
                    c62112rgA0A23.Beo();
                    break;
                }
                break;
            case 'Y':
                Long l14 = (Long) map.get("id");
                String strA0922 = A09("credential_type", map);
                C46916MWe c46916MWe39 = this.A00;
                LOL lolA045 = A04(l14, strA0922, null, null);
                C62112rg c62112rgA0A24 = C18O.A0A(c46916MWe39.A00, "client_add_credential_fail");
                if (c62112rgA0A24.isSampled()) {
                    AbstractC47526Mjo.A00(lolA045, c62112rgA0A24);
                    AbstractC93764aE.A0t(c62112rgA0A24);
                    break;
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                Long lA0816 = A08("id", map);
                abstractC09640LvA04 = new C45100LOr();
                abstractC09640LvA04.A07("target_name", "edit_shipping_address");
                abstractC09640LvA04.A06("shipping_address_id", lA0816);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "user_edit_shippingaddress_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '[':
                LOK lokA018 = A01(A08("id", map), "phone", "remove_phone");
                C62112rg c62112rgA0A25 = C18O.A0A(this.A00.A00, "user_remove_contact_enter");
                if (c62112rgA0A25.isSampled()) {
                    AbstractC47526Mjo.A00(lokA018, c62112rgA0A25);
                    AbstractC93764aE.A0t(c62112rgA0A25);
                    break;
                }
                break;
            case '\\':
                Long lA0817 = A08("id", map);
                c46916MWe11 = this.A00;
                lolA02 = A02(lA0817);
                str9 = "remove_paypal";
                lolA02.A07("target_name", str9);
                c62112rgA0A3 = C18O.A0A(c46916MWe11.A00, "user_remove_credential_enter");
                if (!c62112rgA0A3.isSampled()) {
                }
                break;
            case ']':
                Long lA0818 = A08("id", map);
                abstractC09640LvA04 = new C45100LOr();
                abstractC09640LvA04.A07("target_name", "edit_shipping_address_save");
                abstractC09640LvA04.A06("shipping_address_id", lA0818);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "user_edit_shippingaddress_submit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '^':
                LOK lokA019 = A01(A08("id", map), "email", "remove_email_save");
                C62112rg c62112rgA0A26 = C18O.A0A(this.A00.A00, "user_remove_contact_submit");
                if (c62112rgA0A26.isSampled()) {
                    AbstractC47526Mjo.A00(lokA019, c62112rgA0A26);
                    AbstractC93764aE.A0t(c62112rgA0A26);
                    break;
                }
                break;
            case '_':
                c46916MWe3 = this.A00;
                abstractC09640LvA04 = new LOL();
                abstractC09640LvA04.A01(EnumC56833SXv.A02, "credential_type");
                str10 = "add_paypal";
                abstractC09640LvA04.A07("target_name", str10);
                interfaceC12540aGA00 = c46916MWe3.A00;
                str5 = "user_add_credential_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '`':
                Long lA0819 = A08("id", map);
                loh = new C45099LOq();
                loh.A06("recurring_receipt_id", lA0819);
                interfaceC12540aGA002 = A00(loh, this, "target_name", "recurring_receipt");
                str6 = "user_click_recurringreceipt_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'a':
                LOK lokA0110 = A01(A08("id", map), "email", "remove_email");
                C62112rg c62112rgA0A27 = C18O.A0A(this.A00.A00, "user_remove_contact_enter");
                if (c62112rgA0A27.isSampled()) {
                    AbstractC47526Mjo.A00(lokA0110, c62112rgA0A27);
                    AbstractC93764aE.A0t(c62112rgA0A27);
                    break;
                }
                break;
            case 'b':
                c46916MWe9 = this.A00;
                lol = new LOL();
                enumC56833SXv2 = EnumC56833SXv.A02;
                lol.A01(enumC56833SXv2, "credential_type");
                c62112rgA0A2 = C18O.A0A(c46916MWe9.A00, "client_add_credential_fail");
                if (!c62112rgA0A2.isSampled()) {
                    AbstractC47526Mjo.A00(lol, c62112rgA0A2);
                    AbstractC93764aE.A0t(c62112rgA0A2);
                    break;
                }
                break;
            case 'c':
                abstractC09640LvA04 = new C45100LOr();
                interfaceC12540aGA00 = A00(abstractC09640LvA04, this, "target_name", "shipping_address_settings");
                str5 = "user_click_shippingaddress_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'd':
                Long l15 = (Long) map.get("id");
                String strA0923 = A09("credential_type", map);
                C46916MWe c46916MWe40 = this.A00;
                LOL lolA046 = A04(l15, strA0923, null, null);
                C62112rg c62112rgA0A28 = C18O.A0A(c46916MWe40.A00, "client_remove_credential_success");
                if (c62112rgA0A28.isSampled()) {
                    AbstractC47526Mjo.A00(lolA046, c62112rgA0A28);
                    AbstractC93764aE.A0t(c62112rgA0A28);
                    break;
                }
                break;
            case 'e':
                Long lA0820 = A08("transaction_id", map);
                loh = new C45097LOo();
                loh.A06("receipt_id", lA0820);
                interfaceC12540aGA002 = A00(loh, this, "view_name", "receipt_details");
                str6 = "client_load_receipt_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'f':
                String strA0924 = A09("target_url", map);
                C46916MWe c46916MWe41 = this.A00;
                C45101LOs c45101LOs3 = new C45101LOs();
                c45101LOs3.A07("target_name", "support_and_help");
                c45101LOs3.A07("target_url", strA0924);
                c46916MWe41.A00(enumC56835SXy, c45101LOs3, strA092);
                break;
            case 'g':
                Long lA0821 = A08("id", map);
                loh = new C45099LOq();
                loh.A06("recurring_receipt_id", lA0821);
                interfaceC12540aGA002 = A00(loh, this, "view_name", "recurring_receipt");
                str6 = "client_load_recurringreceipt_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                loh = new C45095LOm();
                interfaceC12540aGA002 = A00(loh, this, "view_name", "payment_settings");
                str6 = "client_load_paymentsettings_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'i':
                C45100LOr c45100LOr2 = new C45100LOr();
                c45100LOr2.A07("view_name", "add_shipping_address");
                C62112rg c62112rgA0A29 = C18O.A0A(this.A00.A00, "client_load_shippingaddress_success");
                if (c62112rgA0A29.isSampled()) {
                    AbstractC47526Mjo.A00(c45100LOr2, c62112rgA0A29);
                    AbstractC93764aE.A0t(c62112rgA0A29);
                    break;
                }
                break;
            case 'k':
                Long lA0822 = A08("id", map);
                C46916MWe c46916MWe42 = this.A00;
                LOL lolA034 = A03(lA0822);
                C62112rg c62112rgA0A30 = C18O.A0A(c46916MWe42.A00, "client_edit_credential_success");
                if (c62112rgA0A30.isSampled()) {
                    AbstractC47526Mjo.A00(lolA034, c62112rgA0A30);
                    AbstractC93764aE.A0t(c62112rgA0A30);
                    break;
                }
                break;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                abstractC09640LvA04 = A07(map);
                interfaceC12540aGA00 = this.A00.A00;
                str5 = "client_edit_shippingaddress_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'm':
                lA082 = A08("id", map);
                c46916MWe10 = this.A00;
                lol2 = new LOL();
                enumC56833SXv3 = EnumC56833SXv.A02;
                lol2.A01(enumC56833SXv3, "credential_type");
                lol2.A06("credential_id", lA082);
                c62112rgA0A4 = C18O.A0A(c46916MWe10.A00, "client_remove_credential_success");
                if (!c62112rgA0A4.isSampled()) {
                }
                break;
            case 'n':
                c46916MWe9 = this.A00;
                lol = new LOL();
                enumC56833SXv2 = EnumC56833SXv.A01;
                lol.A01(enumC56833SXv2, "credential_type");
                c62112rgA0A2 = C18O.A0A(c46916MWe9.A00, "client_add_credential_fail");
                if (!c62112rgA0A2.isSampled()) {
                }
                break;
            case 'o':
                C46916MWe c46916MWe43 = this.A00;
                LOL lol3 = new LOL();
                lol3.A01(EnumC56833SXv.A01, "credential_type");
                lol3.A07("target_name", "add_card_save");
                C62112rg c62112rgA0A31 = C18O.A0A(c46916MWe43.A00, "user_add_credential_submit");
                if (c62112rgA0A31.isSampled()) {
                    AbstractC47526Mjo.A00(lol3, c62112rgA0A31);
                    AbstractC93764aE.A0t(c62112rgA0A31);
                    break;
                }
                break;
            case 'p':
                abstractC09640LvA04 = A07(map);
                interfaceC12540aGA00 = A00(abstractC09640LvA04, this, "target_name", "remove_shipping_address");
                str5 = "user_remove_shippingaddress_enter";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'q':
                abstractC09640LvA04 = A07(map);
                interfaceC12540aGA00 = A00(abstractC09640LvA04, this, "target_name", "remove_shipping_address_cancel");
                str5 = "user_remove_shippingaddress_cancel";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'r':
                String strA0i16 = AbstractC44813L6s.A0i("legal_info_type", map);
                C46916MWe c46916MWe44 = this.A00;
                loh = A06(strA0i16);
                interfaceC12540aGA002 = c46916MWe44.A00;
                str6 = "client_edit_legalinfo_fail";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 's':
                loh = new C45095LOm();
                interfaceC12540aGA002 = A00(loh, this, "target_name", "payment_settings");
                str6 = "user_click_paymentsettings_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 't':
                Long l16 = (Long) map.get("id");
                String strA0925 = A09("credential_type", map);
                C46916MWe c46916MWe45 = this.A00;
                LOL lolA047 = A04(l16, strA0925, null, null);
                C62112rg c62112rgA0A32 = C18O.A0A(c46916MWe45.A00, "client_edit_credential_fail");
                if (c62112rgA0A32.isSampled()) {
                    AbstractC47526Mjo.A00(lolA047, c62112rgA0A32);
                    AbstractC93764aE.A0t(c62112rgA0A32);
                    break;
                }
                break;
            case 'u':
                LOK lokA0111 = A01(A08("id", map), "phone", null);
                C62112rg c62112rgA0A33 = C18O.A0A(this.A00.A00, "client_remove_contact_success");
                if (c62112rgA0A33.isSampled()) {
                    AbstractC47526Mjo.A00(lokA0111, c62112rgA0A33);
                    AbstractC93764aE.A0t(c62112rgA0A33);
                    break;
                }
                break;
            case 'v':
                l = (Long) map.get("id");
                strA09 = A09("credential_type", map);
                c46916MWe8 = this.A00;
                LOL lolA048 = A04(l, strA09, null, null);
                c62112rgA0A6 = C18O.A0A(c46916MWe8.A00, "client_add_credential_success");
                if (!c62112rgA0A6.isSampled()) {
                }
                break;
            case 'w':
                Long l17 = (Long) AbstractC104534v3.A00("id", map);
                String strA0i17 = AbstractC44813L6s.A0i("target_name", map);
                String strA0i18 = AbstractC44813L6s.A0i("default_credential_type", map);
                C46916MWe c46916MWe46 = this.A00;
                loh = A05(l17);
                loh.A07("target_name", strA0i17);
                loh.A01((MKN) AbstractC44814L6t.A0h(MKN.class, MKN.CONSUMER, strA0i18), "default_credential_type");
                interfaceC12540aGA002 = c46916MWe46.A00;
                str6 = "user_click_defaultcredential_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                Long l18 = (Long) map.get("id");
                String strA0926 = A09("target_name", map);
                String strA0927 = A09("credential_type", map);
                c46916MWe2 = this.A00;
                abstractC09640LvA04 = A04(l18, strA0927, strA0926, null);
                interfaceC12540aGA00 = c46916MWe2.A00;
                str5 = "user_remove_credential_submit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case 'y':
                c46916MWe = this.A00;
                c45101LOs = new C45101LOs();
                str2 = "fbpay_security";
                c45101LOs.A07("target_name", str2);
                c46916MWe.A00(enumC56835SXy, c45101LOs, strA092);
                break;
            case '{':
                Long l19 = (Long) map.get("id");
                String strA0928 = A09("target_name", map);
                String strA0929 = A09("credential_type", map);
                c46916MWe6 = this.A00;
                abstractC09640LvA04 = A04(l19, strA0929, strA0928, null);
                interfaceC12540aGA00 = c46916MWe6.A00;
                str5 = "user_remove_credential_exit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case '|':
                LOK lokA0112 = A01(A08("id", map), "email", null);
                C62112rg c62112rgA0A34 = C18O.A0A(this.A00.A00, "client_remove_contact_success");
                if (c62112rgA0A34.isSampled()) {
                    AbstractC47526Mjo.A00(lokA0112, c62112rgA0A34);
                    AbstractC93764aE.A0t(c62112rgA0A34);
                    break;
                }
                break;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                C46916MWe c46916MWe47 = this.A00;
                C45103LOu c45103LOu2 = new C45103LOu();
                c45103LOu2.A01(EnumC46658MKk.A01, "view_name");
                C62112rg c62112rgA0A35 = C18O.A0A(c46916MWe47.A00, "client_load_view_success");
                if (c62112rgA0A35.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A35, strA092);
                    AbstractC22363AkO.A15(enumC56835SXy, c45103LOu2, c62112rgA0A35);
                    c62112rgA0A35.Beo();
                    break;
                }
                break;
            case '~':
                loh = new LOH();
                interfaceC12540aGA002 = A00(loh, this, "target_name", "manage_fbpay_info");
                str6 = "user_click_accountlinking_atomic";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA002, str6);
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                Long l20 = (Long) map.get("id");
                String strA0930 = A09("target_name", map);
                String strA0931 = A09("credential_type", map);
                C46916MWe c46916MWe48 = this.A00;
                LOL lolA049 = A04(l20, strA0931, strA0930, null);
                C62112rg c62112rgA0A36 = C18O.A0A(c46916MWe48.A00, "user_remove_credential_enter");
                if (c62112rgA0A36.isSampled()) {
                    AbstractC47526Mjo.A00(lolA049, c62112rgA0A36);
                    AbstractC93764aE.A0t(c62112rgA0A36);
                    break;
                }
                break;
            case '\u0080':
                abstractC09640LvA04 = A07(map);
                interfaceC12540aGA00 = A00(abstractC09640LvA04, this, "target_name", "remove_shipping_address_save");
                str5 = "user_remove_shippingaddress_submit";
                c62112rgA0A = C18O.A0A(interfaceC12540aGA00, str5);
                if (c62112rgA0A.isSampled()) {
                }
                break;
        }
    }
}
