package p000X;

import android.util.Log;
import com.facebook.proxygen.TraceFieldType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class Q8G {
    public static final void A00(InterfaceC56076RvQ interfaceC56076RvQ, Exception exc, String str, Map map, long j) {
        AbstractC93754aD.A1K(interfaceC56076RvQ, map);
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            Object value = entryA13.getValue();
            if (value != null) {
                mapA0w.put(key, value);
            }
        }
        if (exc != null) {
            AbstractC93744aC.A1M(exc, "error", mapA0w);
            String stackTraceString = Log.getStackTraceString(exc);
            C24750yX.A0F(stackTraceString);
            mapA0w.put(TraceFieldType.Error, stackTraceString);
        }
        if (j >= 0) {
            String strValueOf = String.valueOf(j);
            mapA0w.put("elapsed_time", strValueOf);
            mapA0w.put("dt", strValueOf);
        }
        interfaceC56076RvQ.logEvent(str, mapA0w);
    }
}
