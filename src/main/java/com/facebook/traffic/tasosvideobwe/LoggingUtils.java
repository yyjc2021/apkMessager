package com.facebook.traffic.tasosvideobwe;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C03S;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class LoggingUtils {
    public static final LoggingUtils INSTANCE = new LoggingUtils();
    public static final List methodsToExcludeTraces = C17700kr.A00;

    public static /* synthetic */ void logTasosBweEvent$default(LoggingUtils loggingUtils, Map map, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        C24750yX.A0I(map, str);
    }

    public final Map createStackTrace(String str) {
        C24750yX.A0G(str, 0);
        Map mapA01 = null;
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            List list = methodsToExcludeTraces;
            if (!list.isEmpty()) {
                C24750yX.A0F(stackTrace);
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (list.contains(stackTraceElement.getMethodName())) {
                        return null;
                    }
                }
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int iMin = Math.min(stackTrace.length, 10);
            for (int i = 4; i < iMin; i++) {
                StackTraceElement stackTraceElement2 = stackTrace[i];
                arrayListA0t.add(AbstractC10760Rg.A0b(stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), '.'));
            }
            mapA01 = C03S.A01(C18N.A17(str, C18O.A0j("<-", arrayListA0t, null)));
            return mapA01;
        } catch (Exception unused) {
            return mapA01;
        }
    }

    public final void logTasosBweEvent(Map map, String str) {
        C24750yX.A0I(map, str);
    }
}
