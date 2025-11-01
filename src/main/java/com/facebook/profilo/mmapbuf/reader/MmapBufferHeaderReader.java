package com.facebook.profilo.mmapbuf.reader;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class MmapBufferHeaderReader {
    public final HybridData mHybridData = initHybrid();

    public static native HybridData initHybrid();

    public native long readLongContext(String str);

    public native long readTraceId(String str);

    static {
        C20050pB.loadLibrary("profilo_mmapbuf_rdr");
    }
}
