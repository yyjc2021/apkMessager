package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.proxygen.TraceFieldType;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O1J implements InterfaceC50570OZf {
    public O1L A00;

    public static final EnumC56835SXy A00(String str) {
        C24750yX.A0G(str, 0);
        EnumC56835SXy enumC56835SXy = EnumC56835SXy.A0N;
        try {
            Locale locale = Locale.US;
            C24750yX.A0D(locale);
            return EnumC56835SXy.valueOf(AbstractC44810L6p.A0u(locale, str));
        } catch (Exception unused) {
            return enumC56835SXy;
        }
    }

    public static void A01(C0Ma c0Ma, AwakeTimeSinceBootClock awakeTimeSinceBootClock, String str, String str2) {
        c0Ma.A08(A00(str), "product_type");
        c0Ma.A08(MKL.ANDROID, "platform");
        c0Ma.A0B("actual_event_time", Long.valueOf(awakeTimeSinceBootClock.now()));
        C45093LOk c45093LOk = new C45093LOk();
        c45093LOk.A07("sec_type", str2);
        c45093LOk.A01(EnumC46663MKp.A0A, "view_name");
        c0Ma.A09(c45093LOk, "event_payload");
    }

    public static void A02(Object obj, AbstractMap abstractMap, Map map) {
        if (map.get(obj) != null) {
            abstractMap.put(obj, String.valueOf(map.get(obj)));
        }
    }

    public static void A03(AbstractMap abstractMap, Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getValue() instanceof String) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.String");
            abstractMap.put(key, value);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0193  */
    @Override // p000X.InterfaceC50570OZf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Beu(String str, Map map) {
        C62112rg c62112rgA0A;
        int i;
        C56332fO c56332fOA0I;
        C56332fO c56332fOA0I2;
        HashMap mapA0w;
        String str2;
        String str3;
        String str4;
        C24750yX.A0G(str, 0);
        if (map != null) {
            AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
            C24750yX.A0C(awakeTimeSinceBootClock);
            O1L o1l = this.A00;
            InterfaceC12540aG interfaceC12540aG = o1l.A00;
            String strA03 = AbstractC104534v3.A03(map);
            String strA02 = AbstractC104534v3.A02(map);
            N6V.A01(strA03);
            N6V.A00(A00(strA02));
            String str5 = "get_encryption_key";
            String str6 = null;
            switch (str.hashCode()) {
                case -1535674460:
                    if (str.equals("fbpay_auth_ticket_query_fail")) {
                        str4 = "payflows_fail";
                        HashMap map2 = new HashMap(map);
                        map2.put("flow_step", "auth_ticket_query");
                        Map mapUnmodifiableMap = Collections.unmodifiableMap(map2);
                        C24750yX.A0C(mapUnmodifiableMap);
                        o1l.Beu(str4, mapUnmodifiableMap);
                        AbstractC47526Mjo.A00 = "";
                        AbstractC47525Mjn.A00 = EnumC56835SXy.A0N.mValue;
                        return;
                    }
                    throw C18O.A0S("Event name ", str, " is not supported!");
                case -1234456102:
                    if (str.equals("client_create_platformtrusttoken_fail")) {
                        c62112rgA0A = C18O.A0A(interfaceC12540aG, "client_create_platformtrusttoken_fail");
                        i = 26;
                        c56332fOA0I = ECF.A0I(c62112rgA0A, i);
                        if (C0JZ.A00(c56332fOA0I)) {
                            C45096LOn c45096LOn = new C45096LOn();
                            if (map.get("ptt_operation") != null) {
                                c45096LOn.A07("ptt_operation", C18O.A0m("ptt_operation", map));
                            }
                            if (map.get("ptt_auth_ticket_type") != null) {
                                c45096LOn.A07("ptt_auth_ticket_type", C18O.A0m("ptt_auth_ticket_type", map));
                            }
                            c45096LOn.A07("ptt_generation_type", map.get("ptt_generation_type") != null ? C18O.A0m("ptt_generation_type", map) : "legacy");
                            if (map.get("ptt_capabilities") != null) {
                                Object obj = map.get("ptt_capabilities");
                                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                c45096LOn.A08("ptt_capabilities", (List) obj);
                            }
                            c45096LOn.A07("target_name", "ptt_generation");
                            c56332fOA0I.A09(c45096LOn, "event_payload");
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            A02("is_encryption_required", mapA0w2, map);
                            A02("has_encryption_section", mapA0w2, map);
                            A02("has_secret", mapA0w2, map);
                            A02(C18M.A00(249), mapA0w2, map);
                            A02("error_message", mapA0w2, map);
                            A02("is_trusted_device_signal_enabled", mapA0w2, map);
                            c56332fOA0I.A0G(mapA0w2);
                            c56332fOA0I.Beo();
                        }
                        AbstractC47526Mjo.A00 = "";
                        AbstractC47525Mjn.A00 = EnumC56835SXy.A0N.mValue;
                        return;
                    }
                    throw C18O.A0S("Event name ", str, " is not supported!");
                case -1234354228:
                    if (str.equals("client_create_platformtrusttoken_init")) {
                        c62112rgA0A = C18O.A0A(interfaceC12540aG, "client_create_platformtrusttoken_init");
                        i = 27;
                        c56332fOA0I = ECF.A0I(c62112rgA0A, i);
                        if (C0JZ.A00(c56332fOA0I)) {
                        }
                        AbstractC47526Mjo.A00 = "";
                        AbstractC47525Mjn.A00 = EnumC56835SXy.A0N.mValue;
                        return;
                    }
                    throw C18O.A0S("Event name ", str, " is not supported!");
                case -66680387:
                    if (str.equals("fbpay_auth_ticket_query_success")) {
                        str4 = "payflows_success";
                        HashMap map22 = new HashMap(map);
                        map22.put("flow_step", "auth_ticket_query");
                        Map mapUnmodifiableMap2 = Collections.unmodifiableMap(map22);
                        C24750yX.A0C(mapUnmodifiableMap2);
                        o1l.Beu(str4, mapUnmodifiableMap2);
                        AbstractC47526Mjo.A00 = "";
                        AbstractC47525Mjn.A00 = EnumC56835SXy.A0N.mValue;
                        return;
                    }
                    throw C18O.A0S("Event name ", str, " is not supported!");
                case 434863887:
                    if (str.equals("client_load_paysec_fail")) {
                        c56332fOA0I2 = ECF.A0I(C18O.A0A(interfaceC12540aG, "client_load_paysec_fail"), 35);
                        c56332fOA0I = c56332fOA0I2;
                        Object obj2 = map.get("sec_type");
                        if (obj2 != null && (obj2 instanceof String) && (str3 = (String) obj2) != null) {
                            str5 = str3;
                        }
                        mapA0w = AnonymousClass001.A0w();
                        Iterator itA12 = AnonymousClass001.A12(map);
                        while (itA12.hasNext()) {
                            A03(mapA0w, itA12);
                        }
                        if (C0JZ.A00(c56332fOA0I2)) {
                            c56332fOA0I2.A0C("session_id", strA03);
                            A01(c56332fOA0I2, awakeTimeSinceBootClock, strA02, str5);
                            c56332fOA0I2.A0C("error_message", C18O.A0m("error_message", map));
                            c56332fOA0I2.A0C(TraceFieldType.ErrorCode, C18O.A0m(TraceFieldType.ErrorCode, map));
                            c56332fOA0I2.A0C("error_stacktrace", C18O.A0m("error_stacktrace", map));
                            if (mapA0w.size() > 0) {
                                c56332fOA0I2.A0G(mapA0w);
                            }
                            c56332fOA0I.Beo();
                        }
                        AbstractC47526Mjo.A00 = "";
                        AbstractC47525Mjn.A00 = EnumC56835SXy.A0N.mValue;
                        return;
                    }
                    throw C18O.A0S("Event name ", str, " is not supported!");
                case 434965761:
                    if (str.equals("client_load_paysec_init")) {
                        c56332fOA0I2 = ECF.A0I(C18O.A0A(interfaceC12540aG, "client_load_paysec_init"), 36);
                        c56332fOA0I = c56332fOA0I2;
                        Object obj3 = map.get("sec_type");
                        if (obj3 != null && (obj3 instanceof String) && (str2 = (String) obj3) != null) {
                            str5 = str2;
                        }
                        mapA0w = AnonymousClass001.A0w();
                        Iterator itA122 = AnonymousClass001.A12(map);
                        while (itA122.hasNext()) {
                            A03(mapA0w, itA122);
                        }
                        if (C0JZ.A00(c56332fOA0I2)) {
                            c56332fOA0I2.A0C("session_id", strA03);
                            A01(c56332fOA0I2, awakeTimeSinceBootClock, strA02, str5);
                            if (mapA0w.size() > 0) {
                            }
                            c56332fOA0I.Beo();
                        }
                        AbstractC47526Mjo.A00 = "";
                        AbstractC47525Mjn.A00 = EnumC56835SXy.A0N.mValue;
                        return;
                    }
                    throw C18O.A0S("Event name ", str, " is not supported!");
                case 628213362:
                    if (str.equals("client_load_paysec_success")) {
                        c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aG, "client_load_paysec_success"), 37);
                        Object obj4 = map.get("sec_type");
                        if (obj4 != null && (obj4 instanceof String)) {
                            str6 = (String) obj4;
                        }
                        HashMap mapA0w3 = AnonymousClass001.A0w();
                        if (str6 != null) {
                            Iterator itA123 = AnonymousClass001.A12(map);
                            while (itA123.hasNext()) {
                                A03(mapA0w3, itA123);
                            }
                            str5 = str6;
                        }
                        if (C0JZ.A00(c56332fOA0I)) {
                            c56332fOA0I.A0C("session_id", strA03);
                            A01(c56332fOA0I, awakeTimeSinceBootClock, strA02, str5);
                            if (mapA0w3.size() > 0) {
                                c56332fOA0I.A0G(mapA0w3);
                            }
                            c56332fOA0I.Beo();
                        }
                        AbstractC47526Mjo.A00 = "";
                        AbstractC47525Mjn.A00 = EnumC56835SXy.A0N.mValue;
                        return;
                    }
                    throw C18O.A0S("Event name ", str, " is not supported!");
                case 1342741447:
                    if (str.equals("client_create_platformtrusttoken_success")) {
                        c62112rgA0A = C18O.A0A(interfaceC12540aG, "client_create_platformtrusttoken_success");
                        i = 28;
                        c56332fOA0I = ECF.A0I(c62112rgA0A, i);
                        if (C0JZ.A00(c56332fOA0I)) {
                        }
                        AbstractC47526Mjo.A00 = "";
                        AbstractC47525Mjn.A00 = EnumC56835SXy.A0N.mValue;
                        return;
                    }
                    throw C18O.A0S("Event name ", str, " is not supported!");
                default:
                    throw C18O.A0S("Event name ", str, " is not supported!");
            }
        }
    }
}
