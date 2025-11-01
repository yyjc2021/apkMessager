package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.quicklog.reliability.UserFlowJNIProvider;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;

/* renamed from: X.8Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174968Et {
    public static UserFlowLogger A00;

    public static final synchronized void A00() {
        if (!UserFlowJNIProvider.isInitialized()) {
            UserFlowLogger userFlowLoggerImpl = A00;
            if (userFlowLoggerImpl == null) {
                QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                if (qPLInstance == null) {
                    throw AnonymousClass001.A0O();
                }
                userFlowLoggerImpl = new UserFlowLoggerImpl(qPLInstance, true, false);
                A00 = userFlowLoggerImpl;
            }
            UserFlowJNIProvider.setUserFlowLogger(userFlowLoggerImpl);
        }
    }
}
