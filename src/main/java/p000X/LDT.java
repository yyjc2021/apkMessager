package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LDT {
    @NeverInline
    public static String A00(Object obj) {
        return obj instanceof Number ? obj.toString() : String.valueOf(obj);
    }

    @Deprecated
    public static String A01(Map map) {
        StringBuilder sbA0o = AnonymousClass001.A0o("{");
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            sbA0o.append((String) entry.getKey());
            sbA0o.append(":");
            sbA0o.append((String) entry.getValue());
            sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        }
        return C18O.A0n(sbA0o);
    }

    public static HashMap A02(Map map) {
        if (map == null) {
            return null;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            Object value = entry.getValue();
            Object key = entry.getKey();
            if (value == null) {
                mapA0w.put(A00(key), null);
            } else {
                mapA0w.put(A00(key), A00(entry.getValue()));
            }
        }
        return mapA0w;
    }

    public static void A03(C066006y c066006y, Object obj) {
        if (!(obj instanceof String) && !(obj instanceof Boolean)) {
            if (!(obj instanceof Number)) {
                if (obj instanceof List) {
                    A04(c066006y.A0C(), (List) obj);
                    return;
                } else if (!(obj instanceof Map)) {
                    A03(c066006y, obj);
                    return;
                } else {
                    A05(c066006y.A0D(), (Map) obj);
                    return;
                }
            }
            obj = obj.toString();
        }
        C066006y.A00(c066006y, obj);
    }

    public static void A04(C066006y c066006y, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A03(c066006y, it.next());
        }
    }

    public static void A05(C06T c06t, Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            String strA00 = A00(entry.getKey());
            Object value = entry.getValue();
            if (value == null) {
                value = null;
            } else if (value instanceof Map) {
                A05(c06t.A0D(strA00), (Map) value);
            } else if ((value instanceof String) || (value instanceof Number)) {
                value = value.toString();
            } else if (!(value instanceof Boolean)) {
                if (value instanceof List) {
                    A04(c06t.A0C(strA00), (List) value);
                } else {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    AnonymousClass001.A1D(value, "Couldn't handle", sbA0k);
                    C18960nH.A02(LDT.class, sbA0k.toString());
                }
            }
            C06T.A00(c06t, value, strA00);
        }
    }
}
