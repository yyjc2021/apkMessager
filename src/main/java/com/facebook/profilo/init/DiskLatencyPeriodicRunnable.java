package com.facebook.profilo.init;

import android.util.Log;
import com.facebook.jni.HybridData;
import com.facebook.profilo.logger.MultiBufferLogger;
import java.io.File;
import java.io.IOException;
import p000X.C01l;

/* loaded from: classes.dex */
public class DiskLatencyPeriodicRunnable implements Runnable {
    public String LOG_TAG;
    public HybridData mHybridData;
    public String mTestFilePath;

    public static native HybridData initHybrid(MultiBufferLogger multiBufferLogger);

    public native void logDiskLatency(String str);

    @Override // java.lang.Runnable
    public void run() throws IOException {
        try {
            String canonicalPath = this.mTestFilePath;
            if (canonicalPath == null) {
                canonicalPath = new File(C01l.A00().A03.A06, "disk_latency_test.bin").getCanonicalPath();
                this.mTestFilePath = canonicalPath;
            }
            logDiskLatency(canonicalPath);
        } catch (IOException e) {
            Log.e("DiskLatencyPeriodicRunnable", "failed to logDiskLatency", e);
        }
    }
}
