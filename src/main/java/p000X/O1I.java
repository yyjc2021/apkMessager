package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebookpay.logging.LoggingContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O1I implements InterfaceC50570OZf {
    public InterfaceC12540aG A00;

    public static final C45083LOa A00(LoggingContext loggingContext, Map map) {
        List list;
        C45083LOa c45083LOa = new C45083LOa();
        AbstractC44815L6u.A1B(c45083LOa, loggingContext);
        String strA0c = AnonymousClass001.A0c("PARTNER_ID", map);
        if (strA0c == null) {
            strA0c = "";
        }
        c45083LOa.A07("partner_merchant_id", A02(c45083LOa, strA0c, map));
        String strA0c2 = AnonymousClass001.A0c("MERCHANT_REQUEST_ID", map);
        c45083LOa.A07("merchant_request_id", strA0c2 != null ? strA0c2 : "");
        LOD lodA00 = AbstractC47402MhX.A00(loggingContext);
        if (lodA00 == null) {
            throw AnonymousClass001.A0O();
        }
        c45083LOa.A02(lodA00, "logging_policy");
        c45083LOa.A03("cache_available", (Boolean) map.get("CACHE_AVAILABLE"));
        AbstractC44810L6p.A1B(c45083LOa, "ecp_checkout");
        Object obj = map.get("TARGET_NAME");
        if (obj != null && (obj instanceof String)) {
            c45083LOa.A07("target_name", (String) obj);
        }
        Object obj2 = map.get("CACHE_AVAILABLE");
        if (obj2 != null && (obj2 instanceof Boolean)) {
            c45083LOa.A03("cache_available", (Boolean) obj2);
        }
        Object obj3 = map.get("AD_ID");
        if (obj3 != null && (obj3 instanceof String)) {
            c45083LOa.A06("ad_id", AbstractC18180ln.A0g((String) obj3));
        }
        Object obj4 = map.get("INITIATOR");
        if (obj4 != null && (obj4 instanceof String)) {
            c45083LOa.A07("initiator", (String) obj4);
        }
        Object obj5 = map.get("IAB_SESSION_ID");
        if (obj5 != null && (obj5 instanceof String)) {
            c45083LOa.A07("iab_session_id", (String) obj5);
        }
        Object obj6 = map.get("MERCHANT_CONTAINER_TYPES");
        if ((obj6 instanceof List) && (list = (List) obj6) != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj7 : list) {
                AbstractC44810L6p.A1J(obj7);
                arrayListA0t.add(obj7);
            }
            c45083LOa.A08("merchant_container_types", arrayListA0t);
        }
        Object obj8 = map.get("USER_HAS_CARD");
        if (obj8 != null && (obj8 instanceof String)) {
            c45083LOa.A07("user_has_card", (String) obj8);
        }
        Object obj9 = map.get("USER_HAS_TOKENIZED_CARD");
        if (obj9 != null && (obj9 instanceof String)) {
            c45083LOa.A07("user_has_tokenized_card", (String) obj9);
        }
        Object obj10 = map.get("USER_HAS_SHIPPING_ADDRESS");
        if (obj10 != null && (obj10 instanceof String)) {
            c45083LOa.A07("user_has_shipping_address", (String) obj10);
        }
        Object obj11 = map.get("USER_HAS_EMAIL");
        if (obj11 != null && (obj11 instanceof String)) {
            c45083LOa.A07("user_has_email", (String) obj11);
        }
        Object obj12 = map.get("USER_HAS_PHONE");
        if (obj12 != null && (obj12 instanceof String)) {
            c45083LOa.A07("user_has_phone", (String) obj12);
        }
        Object obj13 = map.get("TRACKING_TOKEN");
        if (obj13 != null && (obj13 instanceof String)) {
            c45083LOa.A07("tracking_token", (String) obj13);
        }
        return c45083LOa;
    }

    public static final C45087LOe A01(LoggingContext loggingContext, Map map) {
        Long l;
        C45087LOe c45087LOe = new C45087LOe();
        c45087LOe.A06("product_id", Long.valueOf(loggingContext.A00));
        LOD lodA00 = AbstractC47402MhX.A00(loggingContext);
        if (lodA00 == null) {
            throw AnonymousClass001.A0O();
        }
        c45087LOe.A02(lodA00, "logging_policy");
        String strA0c = AnonymousClass001.A0c("PARTNER_ID", map);
        if (strA0c == null) {
            strA0c = "";
        }
        c45087LOe.A07("partner_merchant_id", A02(c45087LOe, strA0c, map));
        AbstractC44810L6p.A1B(c45087LOe, "ecp_checkout");
        String strA0c2 = AnonymousClass001.A0c("ERROR_CODE", map);
        c45087LOe.A07(TraceFieldType.ErrorCode, strA0c2 != null ? strA0c2 : "");
        Object obj = map.get("CACHE_AVAILABLE");
        if (obj != null && (obj instanceof Boolean)) {
            c45087LOe.A03("cache_available", (Boolean) obj);
        }
        Object obj2 = map.get("PRODUCT_ID");
        if ((obj2 instanceof Long) && (l = (Long) obj2) != null) {
            c45087LOe.A06("product_id", l);
        }
        return c45087LOe;
    }

    public static String A02(AbstractC09640Lv abstractC09640Lv, String str, Map map) {
        abstractC09640Lv.A07("partner_id", str);
        String str2 = (String) map.get("PARTNER_MERCHANT_ID");
        return str2 == null ? "" : str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:102:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC50570OZf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Beu(String str, Map map) {
        InterfaceC12540aG interfaceC12540aG;
        String str2;
        C62112rg c62112rgA0A;
        AbstractC09640Lv abstractC09640LvA00;
        AbstractC09640Lv abstractC09640LvA002;
        InterfaceC12540aG interfaceC12540aG2;
        String str3;
        Long l;
        InterfaceC12540aG interfaceC12540aG3;
        String str4;
        String str5;
        String str6;
        Object obj;
        C24750yX.A0G(str, 0);
        if (map == null) {
            throw AnonymousClass001.A0O();
        }
        LoggingContext loggingContext = (LoggingContext) map.get("logging_context");
        if (loggingContext != null) {
            N6V.A01(loggingContext.A02);
            N6V.A00(EnumC56835SXy.A01);
            int iHashCode = str.hashCode();
            if (iHashCode == -308897551) {
                if (str.equals("CLIENT_LOAD_OFFSITEAVAILABILITY_FAIL")) {
                    interfaceC12540aG = this.A00;
                    str2 = "client_load_offsiteavailability_fail";
                    c62112rgA0A = C18O.A0A(interfaceC12540aG, str2);
                    if (c62112rgA0A.isSampled()) {
                    }
                }
                throw AnonymousClass001.A0P("Event name not supported in Offsite Logger");
            }
            if (iHashCode == -308795677) {
                if (str.equals("CLIENT_LOAD_OFFSITEAVAILABILITY_INIT")) {
                    c62112rgA0A = C18O.A0A(this.A00, "client_load_offsiteavailability_init");
                    if (!c62112rgA0A.isSampled()) {
                        return;
                    }
                    abstractC09640LvA002 = A00(loggingContext, map);
                    AbstractC44810L6p.A1A(abstractC09640LvA002, c62112rgA0A);
                }
                throw AnonymousClass001.A0P("Event name not supported in Offsite Logger");
            }
            if (iHashCode != 967462192) {
                switch (iHashCode) {
                    case -1570152554:
                        if (str.equals("CLIENT_FETCH_OFFSITEMERCHANTJAVASCRIPT_SUCCESS")) {
                            interfaceC12540aG2 = this.A00;
                            str3 = "client_fetch_offsitemerchantjavascript_success";
                            c62112rgA0A = C18O.A0A(interfaceC12540aG2, str3);
                            if (c62112rgA0A.isSampled()) {
                                abstractC09640LvA00 = A01(loggingContext, map);
                                break;
                            } else {
                                return;
                            }
                        }
                        break;
                    case -390122863:
                        if (str.equals("CLIENT_EXECUTE_OFFSITEMERCHANTJAVASCRIPT_SUCCESS")) {
                            interfaceC12540aG2 = this.A00;
                            str3 = "client_execute_offsitemerchantjavascript_success";
                            c62112rgA0A = C18O.A0A(interfaceC12540aG2, str3);
                            if (c62112rgA0A.isSampled()) {
                            }
                        }
                        break;
                    case -69660597:
                        if (str.equals("CLIENT_FETCH_OFFSITEMERCHANTJAVASCRIPT_FAIL")) {
                            interfaceC12540aG2 = this.A00;
                            str3 = "client_fetch_offsitemerchantjavascript_fail";
                            c62112rgA0A = C18O.A0A(interfaceC12540aG2, str3);
                            if (c62112rgA0A.isSampled()) {
                            }
                        }
                        break;
                    case -69558723:
                        if (str.equals("CLIENT_FETCH_OFFSITEMERCHANTJAVASCRIPT_INIT")) {
                            c62112rgA0A = C18O.A0A(this.A00, "client_fetch_offsitemerchantjavascript_init");
                            if (c62112rgA0A.isSampled()) {
                                abstractC09640LvA002 = A01(loggingContext, map);
                                AbstractC44810L6p.A1A(abstractC09640LvA002, c62112rgA0A);
                                break;
                            } else {
                                return;
                            }
                        }
                        break;
                    case 827692848:
                        if (str.equals("CLIENT_EXECUTE_OFFSITEMERCHANTJAVASCRIPT_FAIL")) {
                            interfaceC12540aG2 = this.A00;
                            str3 = "client_execute_offsitemerchantjavascript_fail";
                            c62112rgA0A = C18O.A0A(interfaceC12540aG2, str3);
                            if (c62112rgA0A.isSampled()) {
                            }
                        }
                        break;
                    case 827794722:
                        if (str.equals("CLIENT_EXECUTE_OFFSITEMERCHANTJAVASCRIPT_INIT")) {
                            interfaceC12540aG2 = this.A00;
                            str3 = "client_execute_offsitemerchantjavascript_init";
                            c62112rgA0A = C18O.A0A(interfaceC12540aG2, str3);
                            if (c62112rgA0A.isSampled()) {
                            }
                        }
                        break;
                    default:
                        switch (iHashCode) {
                            case -1732568701:
                                if (str.equals("CLIENT_LOAD_OFFSITEPAYMENTREQUEST_FAIL")) {
                                    c62112rgA0A = C18O.A0A(this.A00, "client_load_offsitepaymentrequest_fail");
                                    if (!c62112rgA0A.isSampled()) {
                                        return;
                                    }
                                    abstractC09640LvA00 = new C45089LOg();
                                    String strA0c = AnonymousClass001.A0c("PARTNER_ID", map);
                                    if (strA0c == null) {
                                        strA0c = "";
                                    }
                                    abstractC09640LvA00.A07("partner_merchant_id", A02(abstractC09640LvA00, strA0c, map));
                                    String strA0c2 = AnonymousClass001.A0c("MERCHANT_REQUEST_ID", map);
                                    if (strA0c2 == null) {
                                        strA0c2 = "";
                                    }
                                    abstractC09640LvA00.A07("merchant_request_id", strA0c2);
                                    LOD lodA00 = AbstractC47402MhX.A00(loggingContext);
                                    if (lodA00 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    abstractC09640LvA00.A02(lodA00, "logging_policy");
                                    AbstractC44810L6p.A1B(abstractC09640LvA00, "ecp_checkout");
                                    abstractC09640LvA00.A03("proactive_checkout", Boolean.valueOf(AbstractC22358AkJ.A1a((Boolean) map.get("PROACTIVE_CHECKOUT"))));
                                    String strA0c3 = AnonymousClass001.A0c("ERROR_CODE", map);
                                    abstractC09640LvA00.A07(TraceFieldType.ErrorCode, strA0c3 != null ? strA0c3 : "");
                                    List listA0y = AbstractC44810L6p.A0y("PAYMENT_OPTIONS", map);
                                    if (listA0y == null) {
                                        listA0y = C17700kr.A00;
                                    }
                                    abstractC09640LvA00.A08("payment_options", listA0y);
                                    Object obj2 = map.get("PRODUCT_ID");
                                    if ((obj2 instanceof Long) && (l = (Long) obj2) != null) {
                                        abstractC09640LvA00.A06("product_id", l);
                                        break;
                                    }
                                }
                                break;
                            case -1620968760:
                                if (str.equals("CLIENT_LOAD_OFFSITEPAYMENTDETAILSCHANGED_INIT")) {
                                    interfaceC12540aG3 = this.A00;
                                    str4 = "client_load_offsitepaymentdetailschanged_init";
                                    c62112rgA0A = C18O.A0A(interfaceC12540aG3, str4);
                                    if (c62112rgA0A.isSampled()) {
                                        return;
                                    }
                                    abstractC09640LvA002 = new C45088LOf();
                                    String strA0c4 = AnonymousClass001.A0c("PARTNER_ID", map);
                                    if (strA0c4 == null) {
                                        strA0c4 = "";
                                    }
                                    abstractC09640LvA002.A07("partner_merchant_id", A02(abstractC09640LvA002, strA0c4, map));
                                    AbstractC44810L6p.A1B(abstractC09640LvA002, "ecp_checkout");
                                    LOD lodA002 = AbstractC47402MhX.A00(loggingContext);
                                    if (lodA002 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    abstractC09640LvA002.A02(lodA002, "logging_policy");
                                    String strA0c5 = AnonymousClass001.A0c("ERROR_CODE", map);
                                    abstractC09640LvA002.A07(TraceFieldType.ErrorCode, strA0c5 != null ? strA0c5 : "");
                                    AbstractC44810L6p.A1A(abstractC09640LvA002, c62112rgA0A);
                                    break;
                                }
                                break;
                            case -1483492565:
                                if (str.equals("CLIENT_LOAD_OFFSITEPAYMENTDETAILSCHANGED_SUCCESS")) {
                                    interfaceC12540aG3 = this.A00;
                                    str4 = "client_load_offsitepaymentdetailschanged_success";
                                    c62112rgA0A = C18O.A0A(interfaceC12540aG3, str4);
                                    if (c62112rgA0A.isSampled()) {
                                    }
                                }
                                break;
                            case -383634785:
                                if (str.equals("CLIENT_RENDER_OFFSITEFOOTER_DISPLAY")) {
                                    c62112rgA0A = C18O.A0A(this.A00, "client_render_offsitefooter_display");
                                    if (c62112rgA0A.isSampled()) {
                                        abstractC09640LvA002 = new C45085LOc();
                                        AbstractC44815L6u.A1B(abstractC09640LvA002, loggingContext);
                                        String strA0c6 = AnonymousClass001.A0c("PARTNER_ID", map);
                                        if (strA0c6 == null) {
                                            strA0c6 = "";
                                        }
                                        abstractC09640LvA002.A07("partner_merchant_id", A02(abstractC09640LvA002, strA0c6, map));
                                        LOD lodA003 = AbstractC47402MhX.A00(loggingContext);
                                        if (lodA003 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        abstractC09640LvA002.A02(lodA003, "logging_policy");
                                        String strA0c7 = AnonymousClass001.A0c("VIEW_NAME", map);
                                        str5 = strA0c7 != null ? strA0c7 : "";
                                        str6 = "view_name";
                                        abstractC09640LvA002.A07(str6, str5);
                                        obj = map.get("AD_ID");
                                        if (obj != null && (obj instanceof String)) {
                                            abstractC09640LvA002.A06("ad_id", AbstractC18180ln.A0g((String) obj));
                                        }
                                        AbstractC44810L6p.A1A(abstractC09640LvA002, c62112rgA0A);
                                        break;
                                    } else {
                                        return;
                                    }
                                }
                                break;
                            case 862803018:
                                if (str.equals("CLIENT_ENABLE_OFFSITEAUTOFILL_ATOMIC")) {
                                    c62112rgA0A = C18O.A0A(this.A00, "client_enable_offsiteautofill_atomic");
                                    if (c62112rgA0A.isSampled()) {
                                        abstractC09640LvA00 = new LOZ();
                                        String strA0c8 = AnonymousClass001.A0c("PARTNER_ID", map);
                                        if (strA0c8 == null) {
                                            strA0c8 = "";
                                        }
                                        abstractC09640LvA00.A07("partner_merchant_id", A02(abstractC09640LvA00, strA0c8, map));
                                        String strA0c9 = AnonymousClass001.A0c("VIEW_NAME", map);
                                        AbstractC44810L6p.A1B(abstractC09640LvA00, strA0c9 != null ? strA0c9 : "");
                                        LOD lodA004 = AbstractC47402MhX.A00(loggingContext);
                                        if (lodA004 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        abstractC09640LvA00.A02(lodA004, "logging_policy");
                                        abstractC09640LvA00.A03("is_enabled", Boolean.valueOf(C18O.A1Y(map.get("IS_ENABLED"), true)));
                                        break;
                                    } else {
                                        return;
                                    }
                                }
                                break;
                            case 1562976795:
                                if (str.equals("CLIENT_LOAD_OFFSITEGENERICEVENT_INIT")) {
                                    c62112rgA0A = C18O.A0A(this.A00, "client_load_offsitegenericevent_init");
                                    if (c62112rgA0A.isSampled()) {
                                        abstractC09640LvA00 = new C45086LOd();
                                        String strA0c10 = AnonymousClass001.A0c("PARTNER_ID", map);
                                        if (strA0c10 == null) {
                                            strA0c10 = "";
                                        }
                                        abstractC09640LvA00.A07("partner_merchant_id", A02(abstractC09640LvA00, strA0c10, map));
                                        LOD lodA005 = AbstractC47402MhX.A00(loggingContext);
                                        if (lodA005 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        abstractC09640LvA00.A02(lodA005, "logging_policy");
                                        String strA0c11 = AnonymousClass001.A0c("VIEW_NAME", map);
                                        AbstractC44810L6p.A1B(abstractC09640LvA00, strA0c11 != null ? strA0c11 : "");
                                        break;
                                    } else {
                                        return;
                                    }
                                }
                                break;
                            case 1829704932:
                                if (str.equals("USER_CLICK_OFFSITEDISCLAIMER_ATOMIC")) {
                                    c62112rgA0A = C18O.A0A(this.A00, "user_click_offsitedisclaimer_atomic");
                                    if (c62112rgA0A.isSampled()) {
                                        abstractC09640LvA002 = new C45084LOb();
                                        AbstractC44815L6u.A1B(abstractC09640LvA002, loggingContext);
                                        String strA0c12 = AnonymousClass001.A0c("PARTNER_ID", map);
                                        if (strA0c12 == null) {
                                            strA0c12 = "";
                                        }
                                        abstractC09640LvA002.A07("partner_merchant_id", A02(abstractC09640LvA002, strA0c12, map));
                                        LOD lodA006 = AbstractC47402MhX.A00(loggingContext);
                                        if (lodA006 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        abstractC09640LvA002.A02(lodA006, "logging_policy");
                                        String strA0c13 = AnonymousClass001.A0c("VIEW_NAME", map);
                                        if (strA0c13 == null) {
                                            strA0c13 = "";
                                        }
                                        AbstractC44810L6p.A1B(abstractC09640LvA002, strA0c13);
                                        String strA0c14 = AnonymousClass001.A0c("TARGET_NAME", map);
                                        str5 = strA0c14 != null ? strA0c14 : "";
                                        str6 = "target_name";
                                        abstractC09640LvA002.A07(str6, str5);
                                        obj = map.get("AD_ID");
                                        if (obj != null) {
                                            abstractC09640LvA002.A06("ad_id", AbstractC18180ln.A0g((String) obj));
                                            break;
                                        }
                                        AbstractC44810L6p.A1A(abstractC09640LvA002, c62112rgA0A);
                                        break;
                                    } else {
                                        return;
                                    }
                                }
                                break;
                        }
                }
            } else if (str.equals("CLIENT_LOAD_OFFSITEAVAILABILITY_SUCCESS")) {
                interfaceC12540aG = this.A00;
                str2 = "client_load_offsiteavailability_success";
                c62112rgA0A = C18O.A0A(interfaceC12540aG, str2);
                if (c62112rgA0A.isSampled()) {
                    return;
                } else {
                    abstractC09640LvA00 = A00(loggingContext, map);
                }
            }
            throw AnonymousClass001.A0P("Event name not supported in Offsite Logger");
            c62112rgA0A.A7f("session_id", AbstractC47526Mjo.A00);
            c62112rgA0A.A7f("product_type", AbstractC47525Mjn.A00);
            AbstractC93764aE.A0t(c62112rgA0A);
            AbstractC44810L6p.A1A(abstractC09640LvA00, c62112rgA0A);
            Object obj3 = map.get("EVENT_EXTRA");
            AbstractC22352AkD.A1E(c62112rgA0A, obj3 != null ? (Map) obj3 : C05A.A0E());
            c62112rgA0A.A7f("session_id", AbstractC47526Mjo.A00);
            c62112rgA0A.A7f("product_type", AbstractC47525Mjn.A00);
            AbstractC93764aE.A0t(c62112rgA0A);
        }
    }
}
