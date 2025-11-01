package p000X;

import android.util.Log;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.QZc */
/* loaded from: classes10.dex */
public final class C53721QZc {
    public long A00;
    public Long A01;
    public final InterfaceC56076RvQ A02;
    public final C53446QHs A03;
    public final Map A04;

    public C53721QZc(InterfaceC56076RvQ interfaceC56076RvQ, C53446QHs c53446QHs, Map map) {
        C24750yX.A0G(interfaceC56076RvQ, 2);
        this.A03 = c53446QHs;
        this.A04 = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            this.A04.put(entryA13.getKey(), entryA13.getValue());
        }
        this.A02 = interfaceC56076RvQ;
    }

    public static final void A00(C53721QZc c53721QZc, Exception exc, String str, Map map, long j) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(c53721QZc.A04);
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
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                Object value = entryA13.getValue();
                if (value != null) {
                    mapA0w.put(key, value);
                }
            }
        }
        Object obj = mapA0w.get("orig_video_codec");
        if (obj != null) {
            mapA0w.put("source_video_codec", obj);
        }
        c53721QZc.A02.logEvent(str, mapA0w);
    }

    public final void A01() {
        this.A00 = this.A02.now();
        A00(this, null, C18M.A00(1561), null, -1L);
        C53446QHs c53446QHs = this.A03;
        if (c53446QHs != null) {
            UserFlowLogger userFlowLogger = c53446QHs.A01;
            long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(c53446QHs.A00);
            this.A01 = Long.valueOf(jGenerateNewFlowId);
            Map map = this.A04;
            String strA0c = AnonymousClass001.A0c("source_type", map);
            if (strA0c == null) {
                strA0c = "";
            }
            String strA0c2 = AnonymousClass001.A0c("waterfall_id", map);
            if (strA0c2 == null) {
                strA0c2 = "";
            }
            String strA0c3 = AnonymousClass001.A0c("asset_id", map);
            String str = strA0c3 != null ? strA0c3 : "";
            userFlowLogger.flowStart(jGenerateNewFlowId, strA0c, false);
            userFlowLogger.flowAnnotateWithCrucialData(jGenerateNewFlowId, "waterfall_id", strA0c2);
            userFlowLogger.flowAnnotate(jGenerateNewFlowId, "asset_id", str);
        }
    }

    public final void A02(Exception exc) {
        A00(this, exc, C18M.A00(1548), null, this.A02.now() - this.A00);
        Long l = this.A01;
        if (l != null) {
            long jLongValue = l.longValue();
            C53446QHs c53446QHs = this.A03;
            if (c53446QHs != null) {
                String stackTraceString = Log.getStackTraceString(exc);
                C24750yX.A0F(stackTraceString);
                C24750yX.A0G(stackTraceString, 2);
                UserFlowLogger userFlowLogger = c53446QHs.A01;
                userFlowLogger.flowAnnotate(jLongValue, TraceFieldType.Error, stackTraceString);
                String strValueOf = String.valueOf(exc);
                C24750yX.A0G(strValueOf, 1);
                userFlowLogger.flowEndFail(jLongValue, strValueOf, null);
            }
        }
    }
}
