package com.facebook.mantle.logger;

import com.facebook.xanalytics.XAnalyticsHolder;
import dalvik.annotation.optimization.NeverInline;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.EnumC39883IwS;

/* loaded from: classes4.dex */
public final class MantleLogger {
    public static final MantleLogger INSTANCE = new MantleLogger();

    static {
        C20050pB.loadLibrary("mantle-logger");
    }

    public static final void log(EnumC39883IwS enumC39883IwS, String str) {
        C24750yX.A0I(enumC39883IwS, str);
        nativeLog(enumC39883IwS.value, str);
    }

    public static final native void nativeLog(int i, String str);

    public static final native void nativeSetLogger(XAnalyticsHolder xAnalyticsHolder);

    @NeverInline
    public static final void setLogger(XAnalyticsHolder xAnalyticsHolder) {
        C24750yX.A0G(xAnalyticsHolder, 0);
        nativeSetLogger(xAnalyticsHolder);
    }
}
