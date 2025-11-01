package com.facebook.msys.mci;

import java.util.Map;
import p000X.C1US;

/* loaded from: classes2.dex */
public class TimeToOnlineExpectationsTrackerJNI {
    static {
        C1US.A00();
    }

    public static native void addColdStartNotifAnnotations(String str, String str2, Integer num, String str3);

    public static native void addTimeToOnlineCheckpointAndAnnotations(String str, Map map);

    public static native String getProcessId();

    public static native void passMailboxConfigCallSite(String str);
}
