package p000X;

import android.util.ArrayMap;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.AbstractCollection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.6fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139446fu {
    public final C0Js A00;
    public final LightweightQuickPerformanceLogger A01;
    public final Map A02;
    public final Map A03;
    public final ScheduledExecutorService A04;
    public volatile boolean A05;

    public C139446fu(C0Js c0Js, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(lightweightQuickPerformanceLogger, 1);
        C24750yX.A0G(c0Js, 2);
        C24750yX.A0G(scheduledExecutorService, 3);
        this.A01 = lightweightQuickPerformanceLogger;
        this.A00 = c0Js;
        this.A04 = scheduledExecutorService;
        this.A03 = new HashMap();
        this.A02 = new HashMap();
    }

    public static final void A00(C139446fu c139446fu, int i, long j, short s) throws JSONException {
        ArrayMap arrayMap;
        if (!c139446fu.A05 || i == -1) {
            return;
        }
        Map map = c139446fu.A03;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            Map map2 = c139446fu.A02;
            if (map2.get(numValueOf) != null && (arrayMap = (ArrayMap) map2.get(numValueOf)) != null && (!arrayMap.isEmpty())) {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                ArrayMap arrayMap2 = (ArrayMap) map2.get(numValueOf);
                if (arrayMap2 != null) {
                    Iterator it = arrayMap2.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it);
                        try {
                            String strA0j = AnonymousClass001.A0j(entryA13);
                            Object value = entryA13.getValue();
                            C24750yX.A0C(value);
                            jSONObjectA15.put(strA0j, AnonymousClass001.A01(value));
                        } catch (ArrayIndexOutOfBoundsException unused) {
                        }
                    }
                }
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c139446fu.A01;
                ArrayMap arrayMap3 = new ArrayMap();
                arrayMap3.put("PREFETCH_CALL_COUNT", jSONObjectA15.toString());
                AbstractC157597aI.A01(arrayMap3, lightweightQuickPerformanceLogger, i);
            }
            c139446fu.A01.markerEnd(1906462, i, s, j, TimeUnit.MILLISECONDS);
            map.remove(numValueOf);
            ArrayMap arrayMap4 = (ArrayMap) map2.get(numValueOf);
            if (arrayMap4 != null) {
                arrayMap4.clear();
            }
            map2.remove(numValueOf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C139446fu c139446fu, Pf2 pf2, String str, String str2, String str3, long j) {
        int iA00;
        if (!c139446fu.A05 || str == null || (iA00 = AbstractC157597aI.A00(str, str2)) == -1) {
            return;
        }
        Map map = c139446fu.A03;
        Integer numValueOf = Integer.valueOf(iA00);
        if (map.get(numValueOf) != null) {
            AbstractCollection abstractCollection = (AbstractCollection) map.get(numValueOf);
            if (abstractCollection == null || !abstractCollection.contains(pf2)) {
                AbstractCollection abstractCollection2 = (AbstractCollection) map.get(numValueOf);
                if (abstractCollection2 != null) {
                    Pf2 pf22 = Pf2.A08;
                    if (pf22 == pf2) {
                        boolean z = abstractCollection2.contains(pf22);
                        Pf2 pf23 = Pf2.A09;
                        if (pf23 == pf2) {
                            boolean z2 = abstractCollection2.contains(pf23);
                            Pf2 pf24 = Pf2.A0A;
                            if (pf24 == pf2) {
                                boolean z3 = abstractCollection2.contains(pf24);
                                if (z || z2 || z3) {
                                    return;
                                }
                            }
                        }
                    }
                }
                c139446fu.A01.markerPoint(1906462, iA00, pf2.name(), str3, j, TimeUnit.MILLISECONDS);
                AbstractCollection abstractCollection3 = (AbstractCollection) map.get(numValueOf);
                if (abstractCollection3 != null) {
                    abstractCollection3.add(pf2);
                }
            }
        }
    }

    public static final void A02(C139446fu c139446fu, Runnable runnable) {
        if (c139446fu.A05) {
            c139446fu.A04.execute(runnable);
        }
    }
}
