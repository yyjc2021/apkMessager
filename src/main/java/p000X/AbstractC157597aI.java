package p000X;

import android.util.ArrayMap;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.7aI */
/* loaded from: classes4.dex */
public abstract class AbstractC157597aI {
    public static final int A00(String str, String str2) {
        C24750yX.A0G(str2, 1);
        if (str != null) {
            return AbstractC93734aB.A05(str2, (str.hashCode() + 527) * 31);
        }
        return -1;
    }

    public static final void A01(ArrayMap arrayMap, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, int i) {
        String string;
        double dDoubleValue;
        C24750yX.A0G(arrayMap, 2);
        Iterator it = arrayMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) C18N.A0o(it);
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                if (value instanceof String) {
                    string = (String) value;
                } else if (value instanceof Boolean) {
                    lightweightQuickPerformanceLogger.markerAnnotate(1906462, i, str, AnonymousClass001.A1U(value));
                } else if (value instanceof Integer) {
                    lightweightQuickPerformanceLogger.markerAnnotate(1906462, i, str, AnonymousClass001.A01(value));
                } else if (value instanceof Long) {
                    lightweightQuickPerformanceLogger.markerAnnotate(1906462, i, str, AnonymousClass001.A07(value));
                } else {
                    if (value instanceof Double) {
                        dDoubleValue = ((Number) value).doubleValue();
                    } else if (value instanceof Float) {
                        dDoubleValue = C18N.A00(value);
                    } else {
                        if (!(value instanceof Object[])) {
                            if (value instanceof int[]) {
                                lightweightQuickPerformanceLogger.markerAnnotate(1906462, i, str, (int[]) value);
                            } else if (value instanceof double[]) {
                                lightweightQuickPerformanceLogger.markerAnnotate(1906462, i, str, (double[]) value);
                            } else if (value instanceof long[]) {
                                lightweightQuickPerformanceLogger.markerAnnotate(1906462, i, str, (long[]) value);
                            } else if (value instanceof boolean[]) {
                                lightweightQuickPerformanceLogger.markerAnnotate(1906462, i, str, (boolean[]) value);
                            }
                        }
                        string = value.toString();
                    }
                    lightweightQuickPerformanceLogger.markerAnnotate(1906462, i, str, dDoubleValue);
                }
                lightweightQuickPerformanceLogger.markerAnnotate(1906462, i, str, string);
            }
        }
    }
}
