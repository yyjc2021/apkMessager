package com.facebook.profilo.mmapbuf.core;

import com.facebook.jni.HybridData;
import java.io.File;
import java.util.UUID;
import p000X.AbstractC10760Rg;
import p000X.C055301o;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class MmapBufferManager {
    public static final MmapBufferManager $redex_init_class = null;
    public final C055301o mFileHelper;
    public final HybridData mHybridData = initHybrid();

    public static native HybridData initHybrid();

    private native Buffer nativeAllocateBuffer(int i);

    private native Buffer nativeAllocateBuffer(int i, String str);

    private native boolean nativeDeallocateBuffer(Buffer buffer);

    public synchronized boolean deallocateBuffer(Buffer buffer) {
        return nativeDeallocateBuffer(buffer);
    }

    static {
        C20050pB.loadLibrary("profilo_mmapbuf");
    }

    public Buffer allocateBuffer(int i, boolean z) {
        if (!z) {
            return nativeAllocateBuffer(i);
        }
        String strA01 = this.mFileHelper.A01(AbstractC10760Rg.A0Z(C055301o.A00(UUID.randomUUID().toString()), ".buff"));
        if (strA01 == null) {
            return null;
        }
        return nativeAllocateBuffer(i, strA01);
    }

    public MmapBufferManager(File file) {
        this.mFileHelper = new C055301o(file);
    }
}
