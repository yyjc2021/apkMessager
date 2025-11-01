package p000X;

import com.facebookpay.logging.LoggingContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O1K implements InterfaceC50570OZf {
    public InterfaceC12540aG A00;
    public InterfaceC50570OZf A01;

    public static LOJ A00() {
        LOJ loj = new LOJ();
        loj.A01(MKW.PIN, "auth_factor_type");
        return loj;
    }

    public static LOJ A01(Map map) {
        C06D.A02(map.get("FBPAY_AUTH_CREDENTIAL_ID"));
        return new LOJ();
    }

    public static LOO A02(Map map) {
        C06D.A02(map);
        ArrayList arrayListA03 = A03(map);
        LOO loo = new LOO();
        loo.A01(EnumC46663MKp.A01, "view_name");
        loo.A08("dynamicauth_auth_factors", arrayListA03);
        loo.A07("dynamicauth_auth_count", String.valueOf(arrayListA03.size()));
        return loo;
    }

    public static ArrayList A03(Map map) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C06D.A02(map);
        C24750yX.A0G(map, 0);
        List list = (List) map.get("DYNAMIC_AUTH_AUTH_TYPES");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Enum enumA00 = AbstractC18040lW.A00(MKW.class, AnonymousClass001.A0h(it));
                if (enumA00 != null) {
                    arrayListA0t.add(enumA00);
                }
            }
        }
        return arrayListA0t;
    }

    public static Map A04(String str, Map map) {
        HashMap map2 = new HashMap(map);
        map2.put("flow_step", str);
        return Collections.unmodifiableMap(map2);
    }

    public static void A05(AbstractC09640Lv abstractC09640Lv, Map map) {
        C06D.A02(map);
        abstractC09640Lv.A07("dynamicauth_operation", (String) AbstractC104534v3.A00("DYNAMIC_AUTH_OPERATION_NAME", map));
    }

    public static void A06(LOJ loj, Map map) {
        if (map == null || !map.containsKey("logging_context")) {
            return;
        }
        LoggingContext loggingContext = (LoggingContext) map.get("logging_context");
        AbstractC44815L6u.A1B(loj, loggingContext);
        LOD lodA00 = AbstractC47402MhX.A00(loggingContext);
        if (lodA00 != null) {
            loj.A02(lodA00, "logging_policy");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC50570OZf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Beu(String str, Map map) {
        String strA03;
        String strA02;
        InterfaceC50570OZf interfaceC50570OZf;
        InterfaceC12540aG interfaceC12540aG;
        EnumC46663MKp enumC46663MKp;
        EnumC46663MKp enumC46663MKp2;
        InterfaceC12540aG interfaceC12540aG2;
        LOJ lojA00;
        EnumC46663MKp enumC46663MKp3;
        InterfaceC12540aG interfaceC12540aG3;
        String str2;
        Map mapA04;
        EnumC46663MKp enumC46663MKp4;
        EnumC46663MKp enumC46663MKp5;
        InterfaceC12540aG interfaceC12540aG4;
        String str3;
        EnumC46663MKp enumC46663MKp6;
        Map mapA042;
        Map mapA043;
        Map mapA044;
        LOJ loj;
        String strA00;
        C62112rg c62112rgA0A;
        Map mapEmptyMap;
        LOJ loj2;
        AbstractC09640Lv abstractC09640Lv;
        C62112rg c62112rgA0A2;
        String strA0i;
        String str4;
        AbstractC09640Lv abstractC09640Lv2;
        LOJ loj3;
        int i;
        LOJ loj4;
        AbstractC09640Lv abstractC09640Lv3;
        Map mapEmptyMap2;
        LOJ loj5;
        LOJ loj6;
        LOJ loj7;
        C06D.A02(map);
        strA03 = AbstractC104534v3.A03(map);
        C06D.A02(map);
        strA02 = AbstractC104534v3.A02(map);
        interfaceC50570OZf = this.A01;
        switch (str) {
            case "sso_access_token_generation_success":
            case "create_biometric":
            case "fbpay_change_pin_click":
            case "fbpay_use_faceid_click":
            case "fbpay_remove_biometric":
            case "fbpay_security_page_display":
            case "fbpay_always_ask_for_pin_click":
                return;
            case "fbpay_verify_paypal_success":
                interfaceC12540aG = this.A00;
                LOJ lojA01 = A01(map);
                lojA01.A01(MKW.PAYPAL_ACCESS_TOKEN, "auth_factor_type");
                enumC46663MKp6 = EnumC46663MKp.A08;
                loj7 = lojA01;
                loj7.A01(enumC46663MKp6, "view_name");
                i = 1122;
                loj6 = loj7;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                    return;
                }
                AbstractC93734aB.A1L(c62112rgA0A2, strA03);
                AbstractC44813L6s.A0x((EnumC56835SXy) AbstractC44814L6t.A0h(EnumC56835SXy.class, EnumC56835SXy.A0N, strA02), c62112rgA0A2);
                A06(loj5, map);
                abstractC09640Lv3 = loj5;
                AbstractC44810L6p.A1A(abstractC09640Lv3, c62112rgA0A2);
                if (map == null && map.containsKey("AUTH_LOGGING_EXTRA_KEY")) {
                    Object obj = map.get("AUTH_LOGGING_EXTRA_KEY");
                    C06D.A02(obj);
                    mapEmptyMap2 = (Map) obj;
                } else {
                    mapEmptyMap2 = Collections.emptyMap();
                }
                AbstractC44811L6q.A0y(c62112rgA0A2, mapEmptyMap2);
                return;
            case "display_biometric_dialog":
                interfaceC12540aG = this.A00;
                LOJ loj8 = new LOJ();
                loj8.A01(MKW.BIO, "auth_factor_type");
                enumC46663MKp2 = EnumC46663MKp.A06;
                loj4 = loj8;
                loj4.A01(enumC46663MKp2, "view_name");
                i = 1107;
                loj6 = loj4;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fbpay_verify_pin_fail":
                interfaceC12540aG = this.A00;
                LOJ lojA002 = A00();
                enumC46663MKp4 = EnumC46663MKp.A09;
                loj3 = lojA002;
                loj3.A01(enumC46663MKp4, "view_name");
                i = 1121;
                loj6 = loj3;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "client_render_threeds_display":
                interfaceC12540aG3 = this.A00;
                str2 = "client_render_threeds_display";
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG3, str2);
                if (c62112rgA0A2.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A2, strA03);
                    AbstractC44813L6s.A0x((EnumC56835SXy) AbstractC44814L6t.A0h(EnumC56835SXy.class, EnumC56835SXy.A0N, strA02), c62112rgA0A2);
                    AbstractC09640Lv c45102LOt = new C45102LOt();
                    strA0i = AbstractC44813L6s.A0i("auth_view_name_key", map);
                    str4 = "view_name";
                    abstractC09640Lv2 = c45102LOt;
                    abstractC09640Lv2.A07(str4, strA0i);
                    abstractC09640Lv3 = abstractC09640Lv2;
                    if (map != null) {
                        abstractC09640Lv3 = abstractC09640Lv2;
                        if (map.containsKey("logging_context")) {
                            AbstractC44815L6u.A1B(abstractC09640Lv2, (LoggingContext) map.get("logging_context"));
                            abstractC09640Lv3 = abstractC09640Lv2;
                        }
                    }
                    AbstractC44810L6p.A1A(abstractC09640Lv3, c62112rgA0A2);
                    if (map == null) {
                        mapEmptyMap2 = Collections.emptyMap();
                        break;
                    }
                    AbstractC44811L6q.A0y(c62112rgA0A2, mapEmptyMap2);
                    return;
                }
                return;
            case "user_click_threeds_exit":
                c62112rgA0A2 = C18O.A0A(this.A00, "user_click_threeds_exit");
                if (c62112rgA0A2.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A2, strA03);
                    AbstractC44813L6s.A0x((EnumC56835SXy) AbstractC44814L6t.A0h(EnumC56835SXy.class, EnumC56835SXy.A0N, strA02), c62112rgA0A2);
                    AbstractC09640Lv c45102LOt2 = new C45102LOt();
                    strA0i = AbstractC44813L6s.A0i("auth_target_name_key", map);
                    str4 = "target_name";
                    abstractC09640Lv2 = c45102LOt2;
                    abstractC09640Lv2.A07(str4, strA0i);
                    abstractC09640Lv3 = abstractC09640Lv2;
                    if (map != null) {
                    }
                    AbstractC44810L6p.A1A(abstractC09640Lv3, c62112rgA0A2);
                    if (map == null) {
                    }
                    AbstractC44811L6q.A0y(c62112rgA0A2, mapEmptyMap2);
                    return;
                }
                return;
            case "client_verify_dynamic_auth_display":
                interfaceC12540aG4 = this.A00;
                C06D.A02(map);
                ArrayList arrayListA03 = A03(map);
                AbstractC09640Lv loo = new LOO();
                loo.A01(EnumC46663MKp.A01, "view_name");
                loo.A08("dynamicauth_auth_factors", arrayListA03);
                loo.A01((MKW) arrayListA03.get(0), "dynamicauth_auth_factor_type");
                loo.A07("dynamicauth_auth_count", String.valueOf(arrayListA03.size()));
                A05(loo, map);
                str3 = "client_verify_dynamicauth_display";
                abstractC09640Lv = loo;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG4, str3);
                if (c62112rgA0A2.isSampled()) {
                    return;
                }
                AbstractC93734aB.A1L(c62112rgA0A2, strA03);
                AbstractC44813L6s.A0x((EnumC56835SXy) AbstractC44814L6t.A0h(EnumC56835SXy.class, EnumC56835SXy.A0N, strA02), c62112rgA0A2);
                abstractC09640Lv3 = abstractC09640Lv;
                if (map != null) {
                    abstractC09640Lv3 = abstractC09640Lv;
                    if (map.containsKey("logging_context")) {
                        LoggingContext loggingContext = (LoggingContext) map.get("logging_context");
                        AbstractC44815L6u.A1B(abstractC09640Lv, loggingContext);
                        AbstractC09640Lv abstractC09640LvA00 = AbstractC47402MhX.A00(loggingContext);
                        abstractC09640Lv3 = abstractC09640Lv;
                        if (abstractC09640LvA00 != null) {
                            abstractC09640Lv.A02(abstractC09640LvA00, "logging_policy");
                            abstractC09640Lv3 = abstractC09640Lv;
                        }
                    }
                }
                AbstractC44810L6p.A1A(abstractC09640Lv3, c62112rgA0A2);
                if (map == null) {
                }
                AbstractC44811L6q.A0y(c62112rgA0A2, mapEmptyMap2);
                return;
            case "fbpay_verify_pin_success":
                interfaceC12540aG = this.A00;
                LOJ lojA003 = A00();
                enumC46663MKp6 = EnumC46663MKp.A09;
                loj7 = lojA003;
                loj7.A01(enumC46663MKp6, "view_name");
                i = 1122;
                loj6 = loj7;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "verify_biometric_fail":
                interfaceC12540aG = this.A00;
                LOJ loj9 = new LOJ();
                loj9.A01(MKW.BIO, "auth_factor_type");
                enumC46663MKp4 = EnumC46663MKp.A06;
                loj3 = loj9;
                loj3.A01(enumC46663MKp4, "view_name");
                i = 1121;
                loj6 = loj3;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fbpay_verify_cvv_confirm":
                interfaceC12540aG = this.A00;
                LOJ lojA012 = A01(map);
                lojA012.A01(MKW.CSC, "auth_factor_type");
                lojA012.A01(EnumC46655MKh.VERIFY_CVV_CONFIRM, "target_name");
                enumC46663MKp5 = EnumC46663MKp.A07;
                loj2 = lojA012;
                loj2.A01(enumC46663MKp5, "view_name");
                strA00 = "user_click_auth_submit";
                loj5 = loj2;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "forget_fb_password_click":
                interfaceC12540aG2 = this.A00;
                lojA00 = A00();
                lojA00.A01(EnumC46655MKh.FORGET_PASSWORD_LINK, "target_name");
                enumC46663MKp3 = EnumC46663MKp.A05;
                lojA00.A01(enumC46663MKp3, "view_name");
                c62112rgA0A = C18O.A0A(interfaceC12540aG2, "user_click_auth_atomic");
                if (c62112rgA0A.isSampled()) {
                    return;
                }
                AbstractC93734aB.A1L(c62112rgA0A, strA03);
                AbstractC44813L6s.A0x((EnumC56835SXy) AbstractC44814L6t.A0h(EnumC56835SXy.class, EnumC56835SXy.A0N, strA02), c62112rgA0A);
                A06(lojA00, map);
                AbstractC44810L6p.A1A(lojA00, c62112rgA0A);
                if (map == null || !map.containsKey("AUTH_LOGGING_EXTRA_KEY")) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    Object obj2 = map.get("AUTH_LOGGING_EXTRA_KEY");
                    C06D.A02(obj2);
                    mapEmptyMap = (Map) obj2;
                }
                AbstractC44811L6q.A0y(c62112rgA0A, mapEmptyMap);
                return;
            case "fbpay_verify_pin_cancel":
                interfaceC12540aG = this.A00;
                LOJ lojA004 = A00();
                lojA004.A01(EnumC46655MKh.VERIFY_PIN_CANCEL, "target_name");
                enumC46663MKp = EnumC46663MKp.A09;
                loj = lojA004;
                loj.A01(enumC46663MKp, "view_name");
                strA00 = "user_click_auth_exit";
                loj5 = loj;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "client_load_threeds_fail":
                interfaceC12540aG3 = this.A00;
                str2 = "client_load_threeds_fail";
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG3, str2);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "forget_pin_display":
                interfaceC12540aG = this.A00;
                LOJ lojA005 = A00();
                enumC46663MKp2 = EnumC46663MKp.A04;
                loj4 = lojA005;
                loj4.A01(enumC46663MKp2, "view_name");
                i = 1107;
                loj6 = loj4;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "auth_flows_local_content_display":
                mapA044 = A04("auth_flows_local_content_display", map);
                interfaceC50570OZf.Beu("payflows_display", mapA044);
                return;
            case "verify_biometric":
                interfaceC12540aG = this.A00;
                LOJ loj10 = new LOJ();
                loj10.A01(MKW.BIO, "auth_factor_type");
                enumC46663MKp6 = EnumC46663MKp.A06;
                loj7 = loj10;
                loj7.A01(enumC46663MKp6, "view_name");
                i = 1122;
                loj6 = loj7;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fbpay_verify_cvv_display":
                interfaceC12540aG = this.A00;
                LOJ lojA013 = A01(map);
                lojA013.A01(MKW.CSC, "auth_factor_type");
                enumC46663MKp2 = EnumC46663MKp.A07;
                loj4 = lojA013;
                loj4.A01(enumC46663MKp2, "view_name");
                i = 1107;
                loj6 = loj4;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "client_load_dynamic_auth_success":
                interfaceC12540aG4 = this.A00;
                AbstractC09640Lv abstractC09640LvA02 = A02(map);
                A05(abstractC09640LvA02, map);
                str3 = "client_load_dynamicauth_success";
                abstractC09640Lv = abstractC09640LvA02;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG4, str3);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fbpay_verify_cvv_fail":
                interfaceC12540aG = this.A00;
                LOJ lojA014 = A01(map);
                lojA014.A01(MKW.CSC, "auth_factor_type");
                enumC46663MKp4 = EnumC46663MKp.A07;
                loj3 = lojA014;
                loj3.A01(enumC46663MKp4, "view_name");
                i = 1121;
                loj6 = loj3;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fetch_auth_flows_cached_content_fail":
                mapA043 = A04("fetch_auth_flows_cache_content", map);
                interfaceC50570OZf.Beu("payflows_fail", mapA043);
                return;
            case "fetch_auth_flows_cached_content_init":
                mapA042 = A04("fetch_auth_flows_cache_content", map);
                interfaceC50570OZf.Beu("payflows_init", mapA042);
                return;
            case "auth_flows_dynamic_content_display":
                mapA044 = A04("auth_flows_dynamic_content_display", map);
                interfaceC50570OZf.Beu("payflows_display", mapA044);
                return;
            case "confirm_pin_display":
                interfaceC12540aG = this.A00;
                LOJ lojA006 = A00();
                enumC46663MKp2 = EnumC46663MKp.A02;
                loj4 = lojA006;
                loj4.A01(enumC46663MKp2, "view_name");
                i = 1107;
                loj6 = loj4;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fetch_auth_flows_content_success":
                mapA04 = A04("fetch_auth_flows_content", map);
                interfaceC50570OZf.Beu("payflows_success", mapA04);
                return;
            case "fetch_auth_flows_content_fail":
                mapA043 = A04("fetch_auth_flows_content", map);
                interfaceC50570OZf.Beu("payflows_fail", mapA043);
                return;
            case "fetch_auth_flows_content_init":
                mapA042 = A04("fetch_auth_flows_content", map);
                interfaceC50570OZf.Beu("payflows_init", mapA042);
                return;
            case "fbpay_verify_cvv_success":
                interfaceC12540aG = this.A00;
                LOJ lojA015 = A01(map);
                lojA015.A01(MKW.CSC, "auth_factor_type");
                enumC46663MKp6 = EnumC46663MKp.A07;
                loj7 = lojA015;
                loj7.A01(enumC46663MKp6, "view_name");
                i = 1122;
                loj6 = loj7;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "client_load_dynamic_auth_fail":
                interfaceC12540aG4 = this.A00;
                AbstractC09640Lv abstractC09640LvA022 = A02(map);
                abstractC09640LvA022.A07("dynamicauth_error_code", AbstractC104534v3.A00("DYNAMIC_AUTH_ERROR_CODE", map).toString());
                abstractC09640LvA022.A07("dynamicauth_error_message", AbstractC44813L6s.A0i("DYNAMIC_AUTH_ERROR_MESSAGE", map));
                A05(abstractC09640LvA022, map);
                str3 = "client_load_dynamicauth_fail";
                abstractC09640Lv = abstractC09640LvA022;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG4, str3);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "client_load_dynamic_auth_init":
                interfaceC12540aG4 = this.A00;
                AbstractC09640Lv loo2 = new LOO();
                loo2.A01(EnumC46663MKp.A01, "view_name");
                A05(loo2, map);
                str3 = "client_load_dynamicauth_init";
                abstractC09640Lv = loo2;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG4, str3);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fbpay_verify_paypal_confirm":
                interfaceC12540aG = this.A00;
                LOJ lojA016 = A01(map);
                lojA016.A01(MKW.PAYPAL_ACCESS_TOKEN, "auth_factor_type");
                lojA016.A01(EnumC46655MKh.VERIFY_PAYPAL_CONFIRM, "target_name");
                enumC46663MKp5 = EnumC46663MKp.A08;
                loj2 = lojA016;
                loj2.A01(enumC46663MKp5, "view_name");
                strA00 = "user_click_auth_submit";
                loj5 = loj2;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fbpay_verify_paypa_fail":
                interfaceC12540aG = this.A00;
                LOJ lojA017 = A01(map);
                lojA017.A01(MKW.PAYPAL_ACCESS_TOKEN, "auth_factor_type");
                enumC46663MKp4 = EnumC46663MKp.A08;
                loj3 = lojA017;
                loj3.A01(enumC46663MKp4, "view_name");
                i = 1121;
                loj6 = loj3;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fbpay_verify_cvv_cancel":
                interfaceC12540aG = this.A00;
                LOJ lojA018 = A01(map);
                lojA018.A01(MKW.CSC, "auth_factor_type");
                lojA018.A01(EnumC46655MKh.VERIFY_CVV_CANCEL, "target_name");
                enumC46663MKp = EnumC46663MKp.A07;
                loj = lojA018;
                loj.A01(enumC46663MKp, "view_name");
                strA00 = "user_click_auth_exit";
                loj5 = loj;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "create_pin_display":
                interfaceC12540aG = this.A00;
                LOJ lojA007 = A00();
                enumC46663MKp2 = EnumC46663MKp.A03;
                loj4 = lojA007;
                loj4.A01(enumC46663MKp2, "view_name");
                i = 1107;
                loj6 = loj4;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fetch_auth_flows_cached_content_success":
                mapA04 = A04("fetch_auth_flows_cache_content", map);
                interfaceC50570OZf.Beu("payflows_success", mapA04);
                return;
            case "client_load_threeds_success":
                interfaceC12540aG3 = this.A00;
                str2 = "client_load_threeds_success";
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG3, str2);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "verify_pin_display":
                interfaceC12540aG = this.A00;
                LOJ lojA008 = A00();
                enumC46663MKp2 = EnumC46663MKp.A09;
                loj4 = lojA008;
                loj4.A01(enumC46663MKp2, "view_name");
                i = 1107;
                loj6 = loj4;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fbpay_verify_paypal_display":
                interfaceC12540aG = this.A00;
                LOJ lojA019 = A01(map);
                lojA019.A01(MKW.PAYPAL_ACCESS_TOKEN, "auth_factor_type");
                enumC46663MKp2 = EnumC46663MKp.A08;
                loj4 = lojA019;
                loj4.A01(enumC46663MKp2, "view_name");
                i = 1107;
                loj6 = loj4;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "forget_pin_click":
                interfaceC12540aG2 = this.A00;
                lojA00 = A00();
                lojA00.A01(EnumC46655MKh.FORGET_PIN_LINK, "target_name");
                enumC46663MKp3 = EnumC46663MKp.A09;
                lojA00.A01(enumC46663MKp3, "view_name");
                c62112rgA0A = C18O.A0A(interfaceC12540aG2, "user_click_auth_atomic");
                if (c62112rgA0A.isSampled()) {
                }
                break;
            case "reset_pin_screen_display":
                interfaceC12540aG = this.A00;
                LOJ lojA009 = A00();
                enumC46663MKp2 = EnumC46663MKp.A05;
                loj4 = lojA009;
                loj4.A01(enumC46663MKp2, "view_name");
                i = 1107;
                loj6 = loj4;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "reset_pin_confirm_display":
                interfaceC12540aG = this.A00;
                LOJ lojA0010 = A00();
                enumC46663MKp2 = EnumC46663MKp.A0B;
                loj4 = lojA0010;
                loj4.A01(enumC46663MKp2, "view_name");
                i = 1107;
                loj6 = loj4;
                strA00 = C18M.A00(i);
                loj5 = loj6;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            case "fbpay_verify_paypal_cancel":
                interfaceC12540aG = this.A00;
                LOJ lojA0110 = A01(map);
                lojA0110.A01(MKW.PAYPAL_ACCESS_TOKEN, "auth_factor_type");
                lojA0110.A01(EnumC46655MKh.VERIFY_PAYPAL_CANCEL, "target_name");
                enumC46663MKp = EnumC46663MKp.A08;
                loj = lojA0110;
                loj.A01(enumC46663MKp, "view_name");
                strA00 = "user_click_auth_exit";
                loj5 = loj;
                c62112rgA0A2 = C18O.A0A(interfaceC12540aG, strA00);
                if (c62112rgA0A2.isSampled()) {
                }
                break;
            default:
                throw C18O.A0S("Event name ", str, " is not supported!");
        }
    }
}
