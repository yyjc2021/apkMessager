package com.mapbox.mapboxsdk.log;

import android.util.Log;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public final class Logger {
    public static final LoggerDefinition DEFAULT;
    public static volatile LoggerDefinition logger;

    static {
        LoggerDefinition loggerDefinition = new LoggerDefinition() { // from class: com.mapbox.mapboxsdk.log.Logger.1
            @Override // com.mapbox.mapboxsdk.log.LoggerDefinition
            /* renamed from: d */
            public void mo11d(String str, String str2) {
            }

            @Override // com.mapbox.mapboxsdk.log.LoggerDefinition
            /* renamed from: e */
            public void mo13e(String str, String str2) {
                Log.e(str, str2);
            }

            @Override // com.mapbox.mapboxsdk.log.LoggerDefinition
            /* renamed from: i */
            public void mo15i(String str, String str2) {
            }

            @Override // com.mapbox.mapboxsdk.log.LoggerDefinition
            /* renamed from: v */
            public void mo17v(String str, String str2) {
            }

            @Override // com.mapbox.mapboxsdk.log.LoggerDefinition
            /* renamed from: w */
            public void mo19w(String str, String str2) {
                Log.w(str, str2);
            }

            @Override // com.mapbox.mapboxsdk.log.LoggerDefinition
            /* renamed from: e */
            public void mo14e(String str, String str2, Throwable th) {
                Log.e(str, str2, th);
            }

            @Override // com.mapbox.mapboxsdk.log.LoggerDefinition
            /* renamed from: w */
            public void mo20w(String str, String str2, Throwable th) {
                Log.w(str, str2, th);
            }

            @Override // com.mapbox.mapboxsdk.log.LoggerDefinition
            /* renamed from: d */
            public void mo12d(String str, String str2, Throwable th) {
            }

            @Override // com.mapbox.mapboxsdk.log.LoggerDefinition
            /* renamed from: i */
            public void mo16i(String str, String str2, Throwable th) {
            }

            @Override // com.mapbox.mapboxsdk.log.LoggerDefinition
            /* renamed from: v */
            public void mo18v(String str, String str2, Throwable th) {
            }
        };
        DEFAULT = loggerDefinition;
        logger = loggerDefinition;
    }

    /* renamed from: d */
    public static void m429d(String str, String str2) {
        logger.mo11d(str, str2);
    }

    /* renamed from: e */
    public static void m431e(String str, String str2) {
        logger.mo13e(str, str2);
    }

    /* renamed from: i */
    public static void m433i(String str, String str2) {
        logger.mo15i(str, str2);
    }

    public static void log(int i, String str, String str2) {
        if (i == 2) {
            m435v(str, str2);
            return;
        }
        if (i == 3) {
            m429d(str, str2);
            return;
        }
        if (i == 4) {
            m433i(str, str2);
        } else if (i == 5) {
            m437w(str, str2);
        } else {
            if (i != 6) {
                throw AnonymousClass001.A0p();
            }
            m431e(str, str2);
        }
    }

    public static void setLoggerDefinition(LoggerDefinition loggerDefinition) {
        logger = loggerDefinition;
    }

    /* renamed from: v */
    public static void m435v(String str, String str2) {
        logger.mo17v(str, str2);
    }

    /* renamed from: w */
    public static void m437w(String str, String str2) {
        logger.mo19w(str, str2);
    }

    /* renamed from: d */
    public static void m430d(String str, String str2, Throwable th) {
        logger.mo12d(str, str2, th);
    }

    /* renamed from: e */
    public static void m432e(String str, String str2, Throwable th) {
        logger.mo14e(str, str2, th);
    }

    /* renamed from: i */
    public static void m434i(String str, String str2, Throwable th) {
        logger.mo16i(str, str2, th);
    }

    /* renamed from: v */
    public static void m436v(String str, String str2, Throwable th) {
        logger.mo18v(str, str2, th);
    }

    /* renamed from: w */
    public static void m438w(String str, String str2, Throwable th) {
        logger.mo20w(str, str2, th);
    }
}
