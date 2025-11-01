package p000X;

import android.util.Pair;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Platform;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class N0T {
    public C48032MsR A00;
    public boolean A04;
    public Map A03 = AnonymousClass001.A0w();
    public Map A01 = AnonymousClass001.A0w();
    public Map A02 = AnonymousClass001.A0w();

    public N0T(String str, JSONObject jSONObject) throws JSONException {
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
            String str3 = strArrSplit[0];
            String strSubstring = strArrSplit[1];
            boolean zStartsWith = strSubstring.startsWith("!");
            this.A04 = zStartsWith;
            strSubstring = zStartsWith ? strSubstring.substring(1) : strSubstring;
            if (strSubstring.indexOf(124) != -1) {
                this.A01.put(str3, strSubstring.split("\\|"));
            } else if (strSubstring.indexOf(91) != -1) {
                String[] strArrSplit2 = strSubstring.substring(1, AbstractC44810L6p.A03(strSubstring, 1)).split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                if (strArrSplit2.length != 2) {
                    throw new JSONException("failed to parse range");
                }
                this.A02.put(str3, AbstractC36435HSq.A0e(Integer.valueOf(AbstractC93734aB.A01(0, strArrSplit2)), Integer.valueOf(AbstractC93734aB.A01(1, strArrSplit2))));
            } else {
                this.A03.put(str3, strSubstring);
            }
        }
        this.A00 = new C48032MsR(this, jSONObject.has("max_dim") ? jSONObject.getInt("max_dim") : 0, jSONObject.has("compression_quality") ? jSONObject.getInt("compression_quality") : 0);
    }

    public boolean A00(Map map) throws NumberFormatException {
        int i;
        Map map2 = this.A03;
        Iterator itA0v = C18O.A0v(map2);
        while (true) {
            if (!itA0v.hasNext()) {
                Map map3 = this.A01;
                Iterator itA0v2 = C18O.A0v(map3);
                loop1: while (true) {
                    if (itA0v2.hasNext()) {
                        Object next = itA0v2.next();
                        if (!map.containsKey(next)) {
                            break;
                        }
                        String strA0c = AnonymousClass001.A0c(next, map);
                        String[] strArr = (String[]) map3.get(next);
                        if (!Platform.stringIsNullOrEmpty(strA0c)) {
                            int length = strArr.length;
                            while (i < length) {
                                i = strA0c.equals(strArr[i]) ? 0 : i + 1;
                            }
                            break loop1;
                        }
                        break;
                    }
                    Map map4 = this.A02;
                    Iterator itA0v3 = C18O.A0v(map4);
                    while (itA0v3.hasNext()) {
                        Object next2 = itA0v3.next();
                        if (map.containsKey(next2)) {
                            int i2 = Integer.parseInt(AnonymousClass001.A0c(next2, map));
                            Pair pair = (Pair) map4.get(next2);
                            if (i2 < AnonymousClass001.A01(pair.first) || i2 > AnonymousClass001.A01(pair.second)) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
            }
            Object next3 = itA0v.next();
            if (!map.containsKey(next3) || !AnonymousClass001.A0c(next3, map).equals(map2.get(next3))) {
                break;
            }
        }
        return false;
    }
}
