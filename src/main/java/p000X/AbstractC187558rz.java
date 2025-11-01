package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8rz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC187558rz {
    public final int instanceKey;
    public final QuickPerformanceLogger qplLogger;
    public EnumC141786kC threadLoggerType;

    public AbstractC187558rz(QuickPerformanceLogger quickPerformanceLogger, int i) {
        C24750yX.A0G(quickPerformanceLogger, 1);
        this.qplLogger = quickPerformanceLogger;
        this.instanceKey = i;
        this.threadLoggerType = EnumC141786kC.A03;
    }

    @NeverInline
    public static void A01(ThreadPRETltvLogger threadPRETltvLogger, String str, String str2, long j) {
        threadPRETltvLogger.addMarkerPoint(AbstractC10760Rg.A0Z(str, str2), j);
        threadPRETltvLogger.unfinishedRequiredComponents.remove(str);
    }

    public final void addMarkerAnnotate(String str, Long l) {
        C24750yX.A0G(str, 0);
        if (l != null) {
            this.qplLogger.markerAnnotate(getQplIdentifier(), this.instanceKey, str, l.longValue());
        }
    }

    public final void addMarkerPoint(String str) {
        C24750yX.A0G(str, 0);
        addMarkerPoint(str, -1L);
    }

    public abstract void addMarkerPoint(String str, long j);

    public final int getInstanceKey() {
        return this.instanceKey;
    }

    public abstract int getQplIdentifier();

    public final QuickPerformanceLogger getQplLogger() {
        return this.qplLogger;
    }

    public final EnumC141786kC getThreadLoggerType() {
        return this.threadLoggerType;
    }

    public final void loggingCancelled() {
        loggingCancelled(-1L);
    }

    public abstract void loggingCancelled(long j);

    public final void loggingEndedWithAction(short s) {
        loggingEndedWithAction(s, -1L);
    }

    public abstract void loggingEndedWithAction(short s, long j);

    public abstract void loggingFailed(long j);

    public final void loggingFailed(String str) {
        loggingFailed(str, -1L);
    }

    public abstract void loggingFailed(String str, long j);

    public final void loggingSucceed() {
        loggingSucceed(-1L);
    }

    public abstract void loggingSucceed(long j);

    public abstract void onAfterLoggingFinished();

    public abstract void onAfterLoggingStarted(long j);

    public abstract void onBeforeLoggingStarted(FbUserSession fbUserSession);

    public final void setThreadLoggerType(EnumC141786kC enumC141786kC) {
        C24750yX.A0G(enumC141786kC, 0);
        this.threadLoggerType = enumC141786kC;
    }

    public final void startLogging(FbUserSession fbUserSession, EnumC141786kC enumC141786kC) {
        C24750yX.A0I(fbUserSession, enumC141786kC);
        startLogging(fbUserSession, enumC141786kC, -1L);
    }

    public abstract void startLogging(FbUserSession fbUserSession, EnumC141786kC enumC141786kC, long j);

    public final void addMarkerAnnotate(String str, boolean z) {
        C24750yX.A0G(str, 0);
        this.qplLogger.markerAnnotate(getQplIdentifier(), this.instanceKey, str, z);
    }

    public final void loggingFailed() {
        loggingFailed(-1L);
    }

    public final void addMarkerAnnotate(String str, Integer num) {
        C24750yX.A0G(str, 0);
        if (num != null) {
            this.qplLogger.markerAnnotate(getQplIdentifier(), this.instanceKey, str, num.intValue());
        }
    }

    public final void addMarkerAnnotate(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (str2 != null) {
            this.qplLogger.markerAnnotate(getQplIdentifier(), this.instanceKey, str, str2);
        }
    }
}
