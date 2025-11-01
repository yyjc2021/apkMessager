package org.webrtc;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.Level;
import java.util.logging.Logger;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C8PN;

/* loaded from: classes5.dex */
public class Logging {
    public static final Logger fallbackLogger = createFallbackLogger();
    public static Loggable loggable;
    public static C8PN loggableSeverity;
    public static volatile boolean loggingEnabled;

    public static Logger createFallbackLogger() throws SecurityException {
        Logger logger = Logger.getLogger("org.webrtc.Logging");
        logger.setLevel(Level.ALL);
        return logger;
    }

    /* renamed from: d */
    public static void m493d(String str, String str2) {
        log(C8PN.A01, str, str2);
    }

    public static void deleteInjectedLoggable() {
        loggable = null;
    }

    /* renamed from: e */
    public static void m495e(String str, String str2, Throwable th) {
        C8PN c8pn = C8PN.A00;
        log(c8pn, str, str2);
        log(c8pn, str, th.toString());
        log(c8pn, str, getStackTraceString(th));
    }

    public static void enableLogThreads() {
        nativeEnableLogThreads();
    }

    public static void enableLogTimeStamps() {
        nativeEnableLogTimeStamps();
    }

    public static synchronized void enableLogToDebugOutput(C8PN c8pn) {
        if (loggable != null) {
            throw AnonymousClass001.A0P("Logging to native debug output not supported while Loggable is injected. Delete the Loggable before calling this method.");
        }
        nativeEnableLogToDebugOutput(c8pn.ordinal());
        loggingEnabled = true;
    }

    public static String getStackTraceString(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static void injectLoggable(Loggable loggable2, C8PN c8pn) {
        if (loggable2 != null) {
            loggable = loggable2;
            loggableSeverity = c8pn;
        }
    }

    public static void log(C8PN c8pn, String str, String str2) {
        if (str == null || str2 == null) {
            throw AnonymousClass001.A0L("Logging tag or message may not be null.");
        }
        Loggable loggable2 = loggable;
        if (loggable2 != null) {
            if (c8pn.ordinal() >= loggableSeverity.ordinal()) {
                loggable2.onLogMessage(str2, c8pn, str);
            }
        } else {
            boolean z = loggingEnabled;
            int iOrdinal = c8pn.ordinal();
            if (z) {
                nativeLog(iOrdinal, str, str2);
            } else {
                fallbackLogger.log(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? Level.FINE : Level.SEVERE : Level.WARNING : Level.INFO, AbstractC10760Rg.A0k(str, ": ", str2));
            }
        }
    }

    public static native void nativeEnableLogThreads();

    public static native void nativeEnableLogTimeStamps();

    public static native void nativeEnableLogToDebugOutput(int i);

    public static native void nativeLog(int i, String str, String str2);

    /* renamed from: v */
    public static void m496v(String str, String str2) {
        log(C8PN.A02, str, str2);
    }

    /* renamed from: w */
    public static void m498w(String str, String str2, Throwable th) {
        C8PN c8pn = C8PN.A03;
        log(c8pn, str, str2);
        log(c8pn, str, th.toString());
        log(c8pn, str, getStackTraceString(th));
    }

    /* renamed from: e */
    public static void m494e(String str, String str2) {
        log(C8PN.A00, str, str2);
    }

    /* renamed from: w */
    public static void m497w(String str, String str2) {
        log(C8PN.A03, str, str2);
    }
}
