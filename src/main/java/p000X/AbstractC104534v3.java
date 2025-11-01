package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebookpay.logging.FBPayLoggerData;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.4v3 */
/* loaded from: classes4.dex */
public abstract class AbstractC104534v3 {
    public static final Object A00(String str, Map map) {
        C24750yX.A0G(map, 0);
        Object obj = map.get(str);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        return obj;
    }

    public static final String A01() {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s_%s_%s", "upl", strValueOf, string);
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }

    public static final String A02(Map map) {
        C24750yX.A0G(map, 0);
        if (map.containsKey("logger_data")) {
            FBPayLoggerData fBPayLoggerData = (FBPayLoggerData) map.get("logger_data");
            if (fBPayLoggerData == null) {
                throw AnonymousClass001.A0O();
            }
            String str = fBPayLoggerData.A02;
            if (str != null && str.length() != 0) {
                return str;
            }
        }
        return (String) A00("flow_name", map);
    }

    public static final String A03(Map map) {
        C24750yX.A0G(map, 0);
        if (map.containsKey("logger_data")) {
            FBPayLoggerData fBPayLoggerData = (FBPayLoggerData) map.get("logger_data");
            if (fBPayLoggerData == null) {
                throw AnonymousClass001.A0O();
            }
            String strA00 = fBPayLoggerData.A00();
            if (strA00 != null && strA00.length() != 0) {
                return strA00;
            }
        }
        return (String) A00("session_id", map);
    }

    public static final LinkedHashMap A04(FBPayLoggerData fBPayLoggerData) {
        C24750yX.A0G(fBPayLoggerData, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("logger_data", fBPayLoggerData);
        String strA00 = fBPayLoggerData.A00();
        if (strA00 != null && strA00.length() != 0) {
            linkedHashMapA10.put("session_id", strA00);
        }
        return linkedHashMapA10;
    }
}
