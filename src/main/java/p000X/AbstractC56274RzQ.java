package p000X;

import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.RzQ */
/* loaded from: classes11.dex */
public abstract class AbstractC56274RzQ {
    public final ConcurrentHashMap activeLoggers = AbstractC50863Ofy.A15();
    public final boolean allowsConcurrentLogger;
    public final boolean enableDebugLogging;

    public AbstractC56274RzQ(boolean z, boolean z2) {
        this.enableDebugLogging = z;
        this.allowsConcurrentLogger = z2;
    }

    private final boolean canStartNonConcurrentLogger(AbstractC57229SjG abstractC57229SjG) {
        if (abstractC57229SjG.A00()) {
            Iterator itA10 = AnonymousClass001.A10(this.activeLoggers);
            EnumC142226l3 markerStatus = null;
            boolean z = false;
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                int iOrdinal = ((FOAMessagingPerformanceLogger) entryA13.getValue()).getMarkerStatus().ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 4) {
                        if (iOrdinal == 2) {
                            continue;
                        } else {
                            if (iOrdinal != 3) {
                                if (iOrdinal != 1) {
                                    throw C18N.A16();
                                }
                            } else if (!((FOAMessagingPerformanceLogger) entryA13.getValue()).isMarkerOn()) {
                            }
                            markerStatus = ((FOAMessagingPerformanceLogger) entryA13.getValue()).getMarkerStatus();
                        }
                    }
                    itA10.remove();
                }
                z = true;
            }
            if (!z) {
                return true;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("This trace cannot start because there are active loggers with blocking marker status: ");
            sbA0k.append(markerStatus);
            logWarning(AnonymousClass001.A0e(". Current marker status prevents new logger initialization.", sbA0k));
        } else if (!abstractC57229SjG.A00() && (this.activeLoggers.isEmpty() || !((FOAMessagingPerformanceLogger) C18P.A0g(AnonymousClass001.A10(this.activeLoggers))).isMarkerOn())) {
            this.activeLoggers.clear();
            return true;
        }
        return false;
    }

    private final void logError(String str) {
        if (this.enableDebugLogging) {
            C18960nH.A0E(getTAG(), str);
        }
    }

    @NeverInline
    private final void logWarning(String str) {
        if (this.enableDebugLogging) {
            C18960nH.A0F(getTAG(), str);
        }
    }

    public final void clear() {
        synchronized (this.activeLoggers) {
            this.activeLoggers.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Map] */
    public final Map getActiveLoggers() {
        TreeMap treeMapA0A;
        synchronized (this.activeLoggers) {
            if (this.allowsConcurrentLogger) {
                treeMapA0A = C05A.A0A(this.activeLoggers);
            } else {
                Map mapA0A = C05A.A0A(this.activeLoggers);
                TreeMap treeMap = new TreeMap(new C56262RzE(10));
                treeMap.putAll(mapA0A);
                treeMapA0A = treeMap;
            }
        }
        return treeMapA0A;
    }

    public final boolean getAllowsConcurrentLogger() {
        return this.allowsConcurrentLogger;
    }

    public final boolean getEnableDebugLogging() {
        return this.enableDebugLogging;
    }

    public FOAMessagingPerformanceLogger getLogger(Integer num) {
        FOAMessagingPerformanceLogger fOAMessagingPerformanceLogger;
        if (num == null) {
            return null;
        }
        synchronized (this.activeLoggers) {
            fOAMessagingPerformanceLogger = (FOAMessagingPerformanceLogger) this.activeLoggers.get(num);
        }
        return fOAMessagingPerformanceLogger;
    }

    public abstract String getTAG();

    public final boolean hasActiveLogger() {
        boolean z;
        synchronized (this.activeLoggers) {
            z = !this.activeLoggers.isEmpty();
        }
        return z;
    }

    public boolean maybeAddNonconcurrentLogger(int i, FOAMessagingPerformanceLogger fOAMessagingPerformanceLogger, AbstractC57229SjG abstractC57229SjG) {
        C24750yX.A0H(fOAMessagingPerformanceLogger, 1, abstractC57229SjG);
        synchronized (this.activeLoggers) {
            if (canStartNonConcurrentLogger(abstractC57229SjG)) {
                AbstractC56224RyX.A1K(fOAMessagingPerformanceLogger, this.activeLoggers, i);
                return true;
            }
            logError("Concurrent logger is not allowed for this type");
            return false;
        }
    }

    public void onLoggerEnded(FOAMessagingPerformanceLogger fOAMessagingPerformanceLogger, Object obj) {
        C142256l6 c142256l6;
        Integer instanceKey;
        C24750yX.A0G(fOAMessagingPerformanceLogger, 0);
        try {
            c142256l6 = new C142256l6(obj);
        } catch (Exception unused) {
            c142256l6 = new C142256l6(null);
        }
        if (c142256l6.A00() || (instanceKey = fOAMessagingPerformanceLogger.getInstanceKey()) == null) {
            return;
        }
        int iIntValue = instanceKey.intValue();
        synchronized (this.activeLoggers) {
            if (this.activeLoggers.remove(instanceKey) == null) {
                logWarning(AbstractC10760Rg.A0V("Logger does not exist for instanceKey: ", iIntValue));
            }
        }
    }

    public boolean onLoggerStarted(FOAMessagingPerformanceLogger fOAMessagingPerformanceLogger, Object obj) {
        C142256l6 c142256l6;
        C24750yX.A0G(fOAMessagingPerformanceLogger, 0);
        Integer instanceKey = fOAMessagingPerformanceLogger.getInstanceKey();
        if (instanceKey != null) {
            int iIntValue = instanceKey.intValue();
            try {
                c142256l6 = new C142256l6(obj);
            } catch (Exception unused) {
                c142256l6 = new C142256l6(null);
            }
            if (!this.allowsConcurrentLogger) {
                return maybeAddNonconcurrentLogger(iIntValue, fOAMessagingPerformanceLogger, c142256l6);
            }
            synchronized (this.activeLoggers) {
                FOAMessagingPerformanceLogger fOAMessagingPerformanceLogger2 = (FOAMessagingPerformanceLogger) this.activeLoggers.get(instanceKey);
                if (fOAMessagingPerformanceLogger2 == null || !fOAMessagingPerformanceLogger2.isMarkerOn()) {
                    this.activeLoggers.put(instanceKey, fOAMessagingPerformanceLogger);
                    return true;
                }
                logWarning(AbstractC10760Rg.A0i("Logger already exists for instanceKey: ", ", ignoring the new logger. Please use the existing logger instead.", iIntValue));
            }
        }
        return false;
    }

    public void onRemoveLogger(int i) {
        synchronized (this.activeLoggers) {
            if (this.activeLoggers.remove(Integer.valueOf(i)) == null) {
                logWarning(AbstractC10760Rg.A0V("Logger does not exist for instanceKey: ", i));
            }
        }
    }
}
