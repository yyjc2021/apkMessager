package com.facebook.quicklog.reliability;

/* loaded from: classes2.dex */
public final class UserFlowJSIProvider {
    public static final UserFlowJSIProvider INSTANCE = new UserFlowJSIProvider();
    public static UserFlowJSI userFlowInstance;

    public static final UserFlowJSI getUserFlowInstance() {
        return userFlowInstance;
    }
}
