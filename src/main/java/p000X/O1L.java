package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebookpay.logging.FBPayLoggerData;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class O1L implements InterfaceC50570OZf {
    public static final Set A03;
    public final InterfaceC12540aG A00;
    public final InterfaceC17960lN A01;
    public final Map A02;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A03 = hashSetA0x;
        hashSetA0x.add("payflows_back_click");
        hashSetA0x.add("payflows_cancel");
        hashSetA0x.add("payflows_click");
        hashSetA0x.add("payflows_custom");
        hashSetA0x.add("payflows_done_click");
        hashSetA0x.add("payflows_fail");
        hashSetA0x.add("payflows_field_focus");
        hashSetA0x.add("payflows_init");
        hashSetA0x.add("payflows_display");
        hashSetA0x.add("payflows_api_init");
        hashSetA0x.add("payflows_redirect");
        hashSetA0x.add("payflows_save_click");
        hashSetA0x.add("payflows_success");
        hashSetA0x.add("payflows_terms_click");
        hashSetA0x.add("payflows_timeout");
    }

    public O1L(InterfaceC12540aG interfaceC12540aG) {
        C24750yX.A0G(interfaceC12540aG, 1);
        this.A00 = interfaceC12540aG;
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.A01 = c17980lP;
        this.A02 = AbstractC44812L6r.A1D();
    }

    public static final String A00(String str) {
        return C24750yX.A0W("payflows_", 1, str) ? AbstractC93734aB.A18(str, 9) : str;
    }

    public static final String A01(Map map) {
        if (map.containsKey("logger_data")) {
            FBPayLoggerData fBPayLoggerData = (FBPayLoggerData) map.get("logger_data");
            if (fBPayLoggerData == null) {
                throw AnonymousClass001.A0O();
            }
            String str = fBPayLoggerData.A01;
            if (str != null && str.length() != 0) {
                return str;
            }
        }
        return AbstractC93744aC.A0t("external_session_id", map);
    }

    public static final String A02(Map map) {
        if (map.containsKey("logger_data")) {
            FBPayLoggerData fBPayLoggerData = (FBPayLoggerData) map.get("logger_data");
            if (fBPayLoggerData == null) {
                throw AnonymousClass001.A0O();
            }
            String str = fBPayLoggerData.A07;
            if (str != null && str.length() != 0) {
                return str;
            }
        }
        return AbstractC93744aC.A0t(Property.SYMBOL_Z_ORDER_SOURCE, map);
    }

    public static void A03(C0Ma c0Ma, String str, String str2, Map map) {
        c0Ma.A0C("external_session_id", A01(map));
        c0Ma.A0C("flow_name", str);
        c0Ma.A0C("context_id", str2);
        c0Ma.A0C("flow_step", (String) map.get("flow_step"));
    }

    public static void A04(C0Ma c0Ma, String str, Map map) {
        String str2 = (String) map.get(str);
        if (str2 == null || str2.length() == 0) {
            return;
        }
        c0Ma.A0C(str, str2);
    }

    public static void A05(C0Ma c0Ma, String str, Map map) {
        c0Ma.A0C(str, (String) map.get(str));
    }

    public static void A06(C56332fO c56332fO, O1L o1l, String str, String str2) {
        c56332fO.A0C("event_type", "client");
        c56332fO.A0C(TraceFieldType.AdhocEventName, A00(str));
        c56332fO.A0C("client_time", String.valueOf(o1l.A01.now()));
        c56332fO.A00.A69("logging_service_id", Integer.valueOf(o1l.hashCode()));
        c56332fO.A0C("session_id", str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:232:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC50570OZf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Beu(String str, Map map) {
        String str2;
        C62112rg c62112rgA0A;
        int i;
        C56332fO c56332fOA0I;
        Boolean bool;
        C62112rg c62112rgA0A2;
        int i2;
        Boolean bool2;
        C24750yX.A0G(str, 0);
        if (map == null) {
            throw AnonymousClass001.A0O();
        }
        String strA03 = AbstractC104534v3.A03(map);
        String strA02 = AbstractC104534v3.A02(map);
        Map map2 = this.A02;
        Map mapA1D = (Map) map2.get(strA03);
        if (mapA1D == null) {
            mapA1D = AbstractC44812L6r.A1D();
            C24750yX.A0B(map2);
            map2.put(strA03, mapA1D);
        }
        C24750yX.A0F(mapA1D);
        if (!mapA1D.containsKey(strA02)) {
            AbstractC93734aB.A1S(AbstractC066106z.A00(), strA02, mapA1D);
        }
        if (mapA1D.get(strA02) == null) {
            throw AnonymousClass001.A0O();
        }
        String strA0c = AnonymousClass001.A0c(strA02, mapA1D);
        String str3 = "payment_method_id";
        switch (str.hashCode()) {
            case -2069540782:
                if (str.equals("payflows_back_click")) {
                    c56332fOA0I = ECF.A0I(C18O.A0A(this.A00, "payflows_back_click"), 182);
                    if (C0JZ.A00(c56332fOA0I)) {
                        c56332fOA0I.A0C("pigeon_reserved_keyword_module", "payflows");
                        A06(c56332fOA0I, this, str, strA03);
                        A03(c56332fOA0I, strA02, strA0c, map);
                        A05(c56332fOA0I, "paymod_extra_data", map);
                        A04(c56332fOA0I, "product", map);
                        A04(c56332fOA0I, "other_profile_id", map);
                        bool2 = (Boolean) map.get("is_free");
                        if (bool2 != null) {
                            c56332fOA0I.A0A("is_free", bool2);
                        }
                        A04(c56332fOA0I, "order_id", map);
                        A04(c56332fOA0I, TraceFieldType.RequestID, map);
                        c56332fOA0I.Beo();
                        return;
                    }
                    return;
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case -1750659727:
                if (str.equals("payflows_field_focus")) {
                    c62112rgA0A2 = C18O.A0A(this.A00, "payflows_field_focus");
                    i2 = 188;
                    c56332fOA0I = ECF.A0I(c62112rgA0A2, i2);
                    if (C0JZ.A00(c56332fOA0I)) {
                        return;
                    }
                    c56332fOA0I.A0C("pigeon_reserved_keyword_module", "payflows");
                    A06(c56332fOA0I, this, str, strA03);
                    c56332fOA0I.A0C("external_session_id", A01(map));
                    c56332fOA0I.A0C("flow_name", strA02);
                    c56332fOA0I.A0C("context_id", strA0c);
                    A05(c56332fOA0I, "flow_step", map);
                    A05(c56332fOA0I, "paymod_extra_data", map);
                    A04(c56332fOA0I, "product", map);
                    A04(c56332fOA0I, "other_profile_id", map);
                    bool2 = (Boolean) map.get("is_free");
                    if (bool2 != null) {
                    }
                    A04(c56332fOA0I, "order_id", map);
                    A04(c56332fOA0I, TraceFieldType.RequestID, map);
                    c56332fOA0I.Beo();
                    return;
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case -1707157727:
                if (str.equals("payflows_success")) {
                    c56332fOA0I = ECF.A0I(C18O.A0A(this.A00, "payflows_success"), 192);
                    if (C0JZ.A00(c56332fOA0I)) {
                        c56332fOA0I.A0C("pigeon_reserved_keyword_module", "payflows");
                        A06(c56332fOA0I, this, str, strA03);
                        A03(c56332fOA0I, strA02, strA0c, map);
                        c56332fOA0I.A0C(Property.SYMBOL_Z_ORDER_SOURCE, A02(map));
                        A05(c56332fOA0I, "paymod_extra_data", map);
                        A04(c56332fOA0I, "product", map);
                        A04(c56332fOA0I, "other_profile_id", map);
                        Object obj = map.get("is_free");
                        if (obj != null) {
                            c56332fOA0I.A0C("is_free", obj.toString());
                        }
                        A04(c56332fOA0I, "order_id", map);
                        A04(c56332fOA0I, TraceFieldType.RequestID, map);
                        A04(c56332fOA0I, "button_name", map);
                        A04(c56332fOA0I, "payment_method_type", map);
                        A04(c56332fOA0I, str3, map);
                        c56332fOA0I.Beo();
                        return;
                    }
                    return;
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case -1153899393:
                str2 = "payflows_timeout";
                if (str.equals(str2)) {
                    return;
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case -1036136787:
                if (str.equals("payflows_done_click")) {
                    c56332fOA0I = ECF.A0I(C18O.A0A(this.A00, "payflows_done_click"), 186);
                    if (C0JZ.A00(c56332fOA0I)) {
                        c56332fOA0I.A0C("pigeon_reserved_keyword_module", "payflows");
                        A06(c56332fOA0I, this, str, strA03);
                        c56332fOA0I.A0C("flow_name", strA02);
                        c56332fOA0I.A0C("context_id", strA0c);
                        A05(c56332fOA0I, "flow_step", map);
                        A05(c56332fOA0I, "paymod_extra_data", map);
                        A04(c56332fOA0I, "product", map);
                        A04(c56332fOA0I, "other_profile_id", map);
                        Boolean bool3 = (Boolean) map.get("is_free");
                        if (bool3 != null) {
                            c56332fOA0I.A0A("is_free", bool3);
                        }
                        c56332fOA0I.Beo();
                        return;
                    }
                    return;
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case -248724288:
                if (str.equals("payflows_fail")) {
                    c56332fOA0I = ECF.A0I(C18O.A0A(this.A00, "payflows_fail"), 187);
                    if (C0JZ.A00(c56332fOA0I)) {
                        c56332fOA0I.A0C("pigeon_reserved_keyword_module", "payflows");
                        A06(c56332fOA0I, this, str, strA03);
                        A03(c56332fOA0I, strA02, strA0c, map);
                        c56332fOA0I.A0C(Property.SYMBOL_Z_ORDER_SOURCE, A02(map));
                        A05(c56332fOA0I, "paymod_extra_data", map);
                        A04(c56332fOA0I, "product", map);
                        A04(c56332fOA0I, "other_profile_id", map);
                        Boolean bool4 = (Boolean) map.get("is_free");
                        if (bool4 != null) {
                            c56332fOA0I.A0A("is_free", bool4);
                        }
                        A04(c56332fOA0I, "order_id", map);
                        A04(c56332fOA0I, TraceFieldType.RequestID, map);
                        A04(c56332fOA0I, "button_name", map);
                        A04(c56332fOA0I, "payment_method_type", map);
                        A04(c56332fOA0I, "payment_method_id", map);
                        Integer num = (Integer) map.get(TraceFieldType.ErrorCode);
                        if (num != null) {
                            c56332fOA0I.A00.A69(TraceFieldType.ErrorCode, num);
                        }
                        str3 = "error_stacktrace";
                        String strA0t = AbstractC93744aC.A0t("error_stacktrace", map);
                        if (strA0t != null && strA0t.length() != 0) {
                            c56332fOA0I.A0C("error_message", strA0t);
                        }
                        A04(c56332fOA0I, str3, map);
                        c56332fOA0I.Beo();
                        return;
                    }
                    return;
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case -248622414:
                if (str.equals("payflows_init")) {
                    c62112rgA0A2 = C18O.A0A(this.A00, "payflows_init");
                    i2 = 189;
                    c56332fOA0I = ECF.A0I(c62112rgA0A2, i2);
                    if (C0JZ.A00(c56332fOA0I)) {
                    }
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case -206583570:
                str2 = "payflows_terms_click";
                if (str.equals(str2)) {
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case -110738306:
                if (str.equals("payflows_redirect")) {
                    c62112rgA0A = C18O.A0A(this.A00, "payflows_redirect");
                    i = 190;
                    c56332fOA0I = ECF.A0I(c62112rgA0A, i);
                    if (C0JZ.A00(c56332fOA0I)) {
                        return;
                    }
                    c56332fOA0I.A0C("pigeon_reserved_keyword_module", "payflows");
                    A06(c56332fOA0I, this, str, strA03);
                    c56332fOA0I.A0C("flow_name", strA02);
                    c56332fOA0I.A0C("context_id", strA0c);
                    A05(c56332fOA0I, "flow_step", map);
                    A05(c56332fOA0I, "paymod_extra_data", map);
                    A04(c56332fOA0I, "product", map);
                    A04(c56332fOA0I, "other_profile_id", map);
                    bool2 = (Boolean) map.get("is_free");
                    if (bool2 != null) {
                    }
                    A04(c56332fOA0I, "order_id", map);
                    A04(c56332fOA0I, TraceFieldType.RequestID, map);
                    c56332fOA0I.Beo();
                    return;
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case 877038630:
                if (str.equals("payflows_click")) {
                    c56332fOA0I = ECF.A0I(C18O.A0A(this.A00, "payflows_click"), 184);
                    if (C0JZ.A00(c56332fOA0I)) {
                        c56332fOA0I.A0C("pigeon_reserved_keyword_module", "payflows");
                        A06(c56332fOA0I, this, str, strA03);
                        A03(c56332fOA0I, strA02, strA0c, map);
                        c56332fOA0I.A0C(Property.SYMBOL_Z_ORDER_SOURCE, A02(map));
                        A05(c56332fOA0I, "paymod_extra_data", map);
                        A04(c56332fOA0I, "product", map);
                        A04(c56332fOA0I, "other_profile_id", map);
                        bool = (Boolean) map.get("is_free");
                        if (bool != null) {
                            c56332fOA0I.A0A("is_free", bool);
                        }
                        A04(c56332fOA0I, "order_id", map);
                        A04(c56332fOA0I, TraceFieldType.RequestID, map);
                        A04(c56332fOA0I, "button_name", map);
                        c56332fOA0I.Beo();
                        return;
                    }
                    return;
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case 903267432:
                if (str.equals("payflows_save_click")) {
                    c56332fOA0I = ECF.A0I(C18O.A0A(this.A00, "payflows_save_click"), 191);
                    if (C0JZ.A00(c56332fOA0I)) {
                        c56332fOA0I.A0C("pigeon_reserved_keyword_module", "payflows");
                        A06(c56332fOA0I, this, str, strA03);
                        A03(c56332fOA0I, strA02, strA0c, map);
                        A05(c56332fOA0I, "paymod_extra_data", map);
                        A04(c56332fOA0I, "product", map);
                        A04(c56332fOA0I, "other_profile_id", map);
                        bool = (Boolean) map.get("is_free");
                        if (bool != null) {
                        }
                        A04(c56332fOA0I, "order_id", map);
                        A04(c56332fOA0I, TraceFieldType.RequestID, map);
                        A04(c56332fOA0I, "button_name", map);
                        c56332fOA0I.Beo();
                        return;
                    }
                    return;
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case 1408383900:
                if (str.equals("payflows_cancel")) {
                    c56332fOA0I = ECF.A0I(C18O.A0A(this.A00, "payflows_cancel"), 183);
                    if (C0JZ.A00(c56332fOA0I)) {
                        c56332fOA0I.A0C("pigeon_reserved_keyword_module", "payflows");
                        A06(c56332fOA0I, this, str, strA03);
                        A03(c56332fOA0I, strA02, strA0c, map);
                        c56332fOA0I.A0C(Property.SYMBOL_Z_ORDER_SOURCE, A02(map));
                        A05(c56332fOA0I, "paymod_extra_data", map);
                        A04(c56332fOA0I, "product", map);
                        A04(c56332fOA0I, "other_profile_id", map);
                        bool2 = (Boolean) map.get("is_free");
                        if (bool2 != null) {
                        }
                        A04(c56332fOA0I, "order_id", map);
                        A04(c56332fOA0I, TraceFieldType.RequestID, map);
                        c56332fOA0I.Beo();
                        return;
                    }
                    return;
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case 1427019923:
                if (str.equals("payflows_custom")) {
                    c62112rgA0A = C18O.A0A(this.A00, "payflows_custom");
                    i = 185;
                    c56332fOA0I = ECF.A0I(c62112rgA0A, i);
                    if (C0JZ.A00(c56332fOA0I)) {
                    }
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case 1632514231:
                str2 = "payflows_api_init";
                if (str.equals(str2)) {
                }
                throw AnonymousClass001.A0q("Event name not supported");
            case 1831776224:
                str2 = "payflows_display";
                if (str.equals(str2)) {
                }
                throw AnonymousClass001.A0q("Event name not supported");
            default:
                throw AnonymousClass001.A0q("Event name not supported");
        }
    }
}
