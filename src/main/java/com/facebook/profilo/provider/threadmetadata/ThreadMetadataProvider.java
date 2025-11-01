package com.facebook.profilo.provider.threadmetadata;

import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.mmapbuf.core.Buffer;
import p000X.C0KB;
import p000X.C0MU;

/* loaded from: classes.dex */
public final class ThreadMetadataProvider extends C0KB {
    public static native void nativeLogThreadMetadata(Buffer buffer);

    public ThreadMetadataProvider() {
        super("profilo_threadmetadata", new Runnable() { // from class: X.00j
            public static final String __redex_internal_original_name = "ThreadMetadataProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C20050pB.loadLibrary("profilo_threadmetadata");
            }
        });
    }

    @Override // p000X.C0KB
    public void logOnTraceEnd(TraceContext traceContext, C0MU c0mu) {
        nativeLogThreadMetadata(traceContext.A09);
    }
}
