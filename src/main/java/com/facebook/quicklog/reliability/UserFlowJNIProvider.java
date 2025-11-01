package com.facebook.quicklog.reliability;

/* loaded from: classes2.dex */
public class UserFlowJNIProvider {
    public static UserFlowLogger mUserFlowLogger;

    public static UserFlowLogger getUserFlowInstance() {
        return mUserFlowLogger;
    }

    public static synchronized boolean isInitialized() {
        return mUserFlowLogger != null;
    }

    public static synchronized void setUserFlowLogger(UserFlowLogger userFlowLogger) {
        mUserFlowLogger = userFlowLogger;
    }
}
