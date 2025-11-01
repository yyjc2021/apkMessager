package com.facebook.papaya.client.platform;

import com.facebook.common.stringformat.StringFormatUtil;
import p000X.AnonymousClass001;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public final class PlatformLog {
    public static PlatformLogHandlerImpl A00;

    static {
        C20050pB.loadLibrary("papaya");
    }

    public static synchronized void A00() {
        if (A00 == null) {
            A00 = new PlatformLogHandlerImpl();
        }
    }

    public static void A01(Class cls, String str, Object... objArr) {
        A00();
        PlatformLogHandlerImpl.nativeLog(3, cls.getSimpleName(), AnonymousClass001.A0n(StringFormatUtil.formatStrLocaleSafe(str, objArr)).toString());
    }

    public static void A02(Class cls, String str, Object... objArr) {
        A00();
        PlatformLogHandlerImpl.nativeLog(1, cls.getSimpleName(), AnonymousClass001.A0n(StringFormatUtil.formatStrLocaleSafe(str, objArr)).toString());
    }
}
