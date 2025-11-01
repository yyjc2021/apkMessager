package com.facebook.profilo.provider.device_info;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import p000X.AbstractC064005y;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C063805w;
import p000X.C0KB;
import p000X.C0MU;

/* loaded from: classes.dex */
public final class DeviceInfoProvider extends C0KB {
    public final Context A00;

    public DeviceInfoProvider(Context context) {
        super(null, null);
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null && (context instanceof Application)) {
            this.A00 = context;
        } else {
            this.A00 = applicationContext;
        }
    }

    public static void A00(Buffer buffer, int i, long j) {
        BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, i, 0, j);
    }

    public static void A01(Buffer buffer, String str, String str2, int i) {
        BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, i, 0, 0L), str), str2);
    }

    static {
        ProvidersRegistry.A00.A02("device_info");
    }

    @Override // p000X.C0KB
    public void logOnTraceEnd(TraceContext traceContext, C0MU c0mu) {
        Buffer buffer = traceContext.A09;
        A01(buffer, "os_ver", Build.VERSION.RELEASE, 8126483);
        A01(buffer, "device_type", Build.MODEL, 8126478);
        A01(buffer, "brand", Build.BRAND, 8126479);
        A01(buffer, "manufacturer", Build.MANUFACTURER, 8126480);
        Context context = this.A00;
        A01(buffer, "year_class", Integer.toString(C063805w.A00(context)), 8126481);
        A01(buffer, "os_sdk", Integer.toString(Build.VERSION.SDK_INT), 8126537);
        A00(buffer, 8126503, AbstractC064005y.A00());
        A00(buffer, 8126502, AbstractC064005y.A03(context));
        try {
            A01(buffer, "Kernel version", System.getProperty("os.version", "undefined"), 8126527);
        } catch (SecurityException e) {
            Log.w("Profilo/DeviceInfo", AbstractC10760Rg.A1C("SecurityException: ", e));
        }
        A00(buffer, 8126490, AnonymousClass001.A1V("/proc/sys/kernel/perf_event_paranoid") ? 1L : 0L);
    }
}
