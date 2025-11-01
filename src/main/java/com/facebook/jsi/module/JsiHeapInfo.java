package com.facebook.jsi.module;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public class JsiHeapInfo {
    public static final String[] COMMON_STATS = {"full_gcCPUTime", "full_gcCPUTimeSquares", "full_gcMaxCPUPause", "full_gcTime", "full_gcTimeSquares", "full_maxPause", "full_numCollections", "yg_gcCPUTime", "yg_gcCPUTimeSquares", "yg_gcMaxCPUPause", "yg_gcTime", "yg_gcTimeSquares", "yg_maxPause", "yg_numCollections", "numMarkStackOverflows"};
    public final Map mStats = AnonymousClass001.A0w();

    public void accumulate(String str, String str2, long j) {
        boolean zEquals = str.equals("jsc_mallocBytes");
        if (str.startsWith("hermes_") || str.startsWith("jsc_")) {
            str = str.substring(str.indexOf(95) + 1);
        }
        long stat = getStat(str, str2);
        long jMax = zEquals ? Math.max(stat, j) : j + stat;
        AbstractMap abstractMapA0w = (AbstractMap) this.mStats.get(str);
        if (abstractMapA0w == null) {
            abstractMapA0w = AnonymousClass001.A0w();
            this.mStats.put(str, abstractMapA0w);
        }
        AbstractC93734aB.A1T(str2, abstractMapA0w, jMax);
    }

    public long getStat(String str, String str2) {
        AbstractMap abstractMap = (AbstractMap) this.mStats.get(str);
        long jA07 = 0;
        if (abstractMap == null) {
            return 0L;
        }
        if (str2.equals("*")) {
            Iterator it = abstractMap.values().iterator();
            while (it.hasNext()) {
                jA07 += AnonymousClass001.A07(it.next());
            }
            return jA07;
        }
        Number number = (Number) abstractMap.get(str2);
        if (number != null) {
            return number.longValue();
        }
        return 0L;
    }
}
