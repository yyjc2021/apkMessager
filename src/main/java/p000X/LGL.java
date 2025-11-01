package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LGL {
    public final QuickPerformanceLogger A00;

    public LGL(QuickPerformanceLogger quickPerformanceLogger) {
        this.A00 = quickPerformanceLogger;
    }

    public final void A00(String str, String str2, int i) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(i);
            quickPerformanceLogger.markerAnnotate(i, "platform", "Android");
            quickPerformanceLogger.markerAnnotate(i, "app_id", 350685531728L);
            if (str == null) {
                str = "";
            }
            quickPerformanceLogger.markerAnnotate(i, "app_source", str);
            quickPerformanceLogger.markerAnnotate(i, "item_type", C0RG.A00.intValue() != 0 ? "DEVICE_ITEM" : "ACCOUNT_ITEM");
            if (str2 == null) {
                str2 = "";
            }
            quickPerformanceLogger.markerAnnotate(i, "credential_source", str2);
            quickPerformanceLogger.markerAnnotate(i, "logging_version", "3.0");
        }
    }

    public final void A01(Map map) {
        String strA0c = AnonymousClass001.A0c("instance_key", map);
        int i = strA0c != null ? Integer.parseInt(strA0c) : -1;
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(857814189, i, (short) 3);
        }
    }
}
