package com.facebook.profilo.provider.memory;

import android.os.Build;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.provider.memory.MemoryAllocationProvider;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.File;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import p000X.AbstractC19630oQ;
import p000X.AbstractC20710qO;
import p000X.AbstractC24870yj;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0MU;
import p000X.C0zD;
import p000X.C16930jM;
import p000X.C18960nH;
import p000X.C19510oB;
import p000X.C20800qY;
import p000X.C23960wf;
import p000X.C23990wi;
import p000X.C24010wk;
import p000X.EnumC20320pd;
import p000X.InterfaceC09400Kn;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class MemoryAllocationProvider extends AbstractC24870yj implements InterfaceC09400Kn {
    public static final int PROVIDER_MEMORY = ProvidersRegistry.A00.A02("memory_allocation");
    public C24010wk mDeallocationMonitor;
    public String mErrorMessage;
    public boolean mIsFileBackedBuffer;
    public C0zD mProviderTriggerMonitor;
    public boolean mRunning;
    public boolean mStarted;

    public static native void nativeAddPhantomReferenceLoop();

    public static native int nativeInitialize(Object obj, Object obj2, MultiBufferLogger multiBufferLogger, int i, int i2, int i3, int i4, int i5, boolean z, String str, int i6, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i7, int i8, boolean z7, boolean z8, int i9, String str2, boolean z9, int i10, String str3, boolean z10);

    public static native boolean nativeIsTracingEnabled();

    public static native void nativeRegisterDeallocation(long[] jArr, int i);

    public static native void nativeResetFrameworkNamesSet();

    public static native void nativeStartProfiling();

    public static native void nativeStopAddPhantomThread();

    public static native void nativeStopProfiling();

    private void startProfiling() throws IOException {
        File file;
        synchronized (this) {
            if (this.mStarted) {
                return;
            }
            this.mStarted = true;
            C24010wk c24010wk = this.mDeallocationMonitor;
            if (c24010wk != null) {
                ReferenceQueue referenceQueue = new ReferenceQueue();
                c24010wk.A04 = referenceQueue;
                C23990wi c23990wi = new C23990wi(c24010wk, referenceQueue, C24010wk.A09.getAndIncrement());
                c24010wk.A01 = c23990wi;
                c23990wi.start();
                C23960wf c23960wf = new Thread() { // from class: X.0wf
                    public static final String __redex_internal_original_name = "DeallocationMonitor$AddObjRefToPhantomThread";

                    public C23960wf() {
                        super("AddObjRefPhantomThread");
                    }

                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        MemoryAllocationProvider.nativeAddPhantomReferenceLoop();
                    }
                };
                c24010wk.A00 = c23960wf;
                c23960wf.start();
            }
            nativeStartProfiling();
            if (!this.mIsFileBackedBuffer || C19510oB.A04 == null || (file = C19510oB.A04.A0C) == null) {
                return;
            }
            try {
                AnonymousClass001.A0F(file, "javamp").createNewFile();
            } catch (IOException unused) {
            }
        }
    }

    private synchronized void stopTraceIfRunning() {
        if (this.mRunning) {
            nativeStopProfiling();
            C24010wk c24010wk = this.mDeallocationMonitor;
            if (c24010wk != null) {
                C23990wi c23990wi = c24010wk.A01;
                if (c23990wi != null) {
                    c23990wi.A01 = false;
                    c24010wk.A01 = null;
                }
                if (c24010wk.A00 != null) {
                    nativeStopAddPhantomThread();
                    c24010wk.A00 = null;
                }
                this.mDeallocationMonitor = null;
            }
            this.mRunning = false;
            this.mStarted = false;
        }
        C0zD c0zD = this.mProviderTriggerMonitor;
        if (c0zD != null) {
            c0zD.A01();
            this.mProviderTriggerMonitor = null;
        }
        synchronized (C16930jM.class) {
            C16930jM.A00 = false;
            C16930jM.A00();
        }
    }

    public MemoryAllocationProvider() {
        super("profilo_memory", new Runnable() { // from class: X.00y
            public static final String __redex_internal_original_name = "MemoryAllocationProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = MemoryAllocationProvider.PROVIDER_MEMORY;
                C20050pB.loadLibrary("profilo_memory");
            }
        });
        this.mRunning = false;
        this.mStarted = false;
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDER_MEMORY;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int iA03 = C0DX.A03(-526372287);
        stopTraceIfRunning();
        C0DX.A09(502832503, iA03);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0038 A[PHI: r11
      0x0038: PHI (r11v2 int) = (r11v1 int), (r11v7 int) binds: [B:271:0x0023, B:273:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0051 A[PHI: r9
      0x0051: PHI (r9v1 int) = (r9v0 int), (r9v18 int) binds: [B:276:0x003b, B:278:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0055 A[PHI: r9 r33
      0x0055: PHI (r9v17 int) = (r9v1 int), (r9v18 int) binds: [B:280:0x0053, B:278:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r33v16 int) = (r33v0 int), (r33v17 int) binds: [B:280:0x0053, B:278:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0061 A[PHI: r9 r33
      0x0061: PHI (r9v16 int) = (r9v1 int), (r9v17 int) binds: [B:280:0x0053, B:282:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0061: PHI (r33v15 int) = (r33v0 int), (r33v16 int) binds: [B:280:0x0053, B:282:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0065 A[PHI: r9 r32 r33
      0x0065: PHI (r9v2 int) = (r9v16 int), (r9v17 int) binds: [B:284:0x0063, B:282:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r32v0 int) = (r32v14 int), (r32v15 int) binds: [B:284:0x0063, B:282:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r33v1 int) = (r33v15 int), (r33v16 int) binds: [B:284:0x0063, B:282:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0071 A[PHI: r9 r32 r33
      0x0071: PHI (r9v15 int) = (r9v2 int), (r9v16 int) binds: [B:286:0x006f, B:284:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r32v13 int) = (r32v0 int), (r32v14 int) binds: [B:286:0x006f, B:284:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r33v14 int) = (r33v1 int), (r33v15 int) binds: [B:286:0x006f, B:284:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0075 A[PHI: r9 r31 r32 r33
      0x0075: PHI (r9v14 int) = (r9v2 int), (r9v15 int) binds: [B:286:0x006f, B:288:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r31v12 int) = (r31v0 int), (r31v13 int) binds: [B:286:0x006f, B:288:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r32v12 int) = (r32v0 int), (r32v13 int) binds: [B:286:0x006f, B:288:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r33v13 int) = (r33v1 int), (r33v14 int) binds: [B:286:0x006f, B:288:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0081 A[PHI: r9 r31 r32 r33
      0x0081: PHI (r9v3 int) = (r9v14 int), (r9v15 int) binds: [B:290:0x007f, B:288:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r31v1 int) = (r31v12 int), (r31v13 int) binds: [B:290:0x007f, B:288:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r32v1 int) = (r32v12 int), (r32v13 int) binds: [B:290:0x007f, B:288:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r33v2 int) = (r33v13 int), (r33v14 int) binds: [B:290:0x007f, B:288:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0085 A[PHI: r9 r30 r31 r32 r33
      0x0085: PHI (r9v13 int) = (r9v3 int), (r9v14 int) binds: [B:292:0x0083, B:290:0x007f] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r30v10 int) = (r30v0 int), (r30v11 int) binds: [B:292:0x0083, B:290:0x007f] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r31v11 int) = (r31v1 int), (r31v12 int) binds: [B:292:0x0083, B:290:0x007f] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r32v11 int) = (r32v1 int), (r32v12 int) binds: [B:292:0x0083, B:290:0x007f] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r33v12 int) = (r33v2 int), (r33v13 int) binds: [B:292:0x0083, B:290:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0090 A[PHI: r9 r30 r31 r32 r33
      0x0090: PHI (r9v12 int) = (r9v3 int), (r9v13 int) binds: [B:292:0x0083, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r30v9 int) = (r30v0 int), (r30v10 int) binds: [B:292:0x0083, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r31v10 int) = (r31v1 int), (r31v11 int) binds: [B:292:0x0083, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r32v10 int) = (r32v1 int), (r32v11 int) binds: [B:292:0x0083, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r33v11 int) = (r33v2 int), (r33v12 int) binds: [B:292:0x0083, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0093 A[PHI: r8 r9 r30 r31 r32 r33
      0x0093: PHI (r8v0 boolean) = (r8v8 boolean), (r8v9 boolean) binds: [B:296:0x0091, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r9v4 int) = (r9v12 int), (r9v13 int) binds: [B:296:0x0091, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r30v1 int) = (r30v9 int), (r30v10 int) binds: [B:296:0x0091, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r31v2 int) = (r31v10 int), (r31v11 int) binds: [B:296:0x0091, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r32v2 int) = (r32v10 int), (r32v11 int) binds: [B:296:0x0091, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r33v3 int) = (r33v11 int), (r33v12 int) binds: [B:296:0x0091, B:294:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x009f A[PHI: r8 r9 r30 r31 r32 r33
      0x009f: PHI (r8v7 boolean) = (r8v0 boolean), (r8v8 boolean) binds: [B:298:0x009d, B:296:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r9v11 int) = (r9v4 int), (r9v12 int) binds: [B:298:0x009d, B:296:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r30v8 int) = (r30v1 int), (r30v9 int) binds: [B:298:0x009d, B:296:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r31v9 int) = (r31v2 int), (r31v10 int) binds: [B:298:0x009d, B:296:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r32v9 int) = (r32v2 int), (r32v10 int) binds: [B:298:0x009d, B:296:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r33v10 int) = (r33v3 int), (r33v11 int) binds: [B:298:0x009d, B:296:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x00ab A[PHI: r8 r9 r18 r19 r28 r29 r30 r31 r32 r33
      0x00ab: PHI (r8v5 boolean) = (r8v1 boolean), (r8v6 boolean) binds: [B:339:0x0155, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r9v9 int) = (r9v5 int), (r9v10 int) binds: [B:339:0x0155, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r18v4 int) = (r18v0 int), (r18v5 int) binds: [B:339:0x0155, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r19v4 int) = (r19v0 int), (r19v5 int) binds: [B:339:0x0155, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r28v4 int) = (r28v0 int), (r28v5 int) binds: [B:339:0x0155, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r29v5 int) = (r29v1 int), (r29v6 int) binds: [B:339:0x0155, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r30v6 int) = (r30v2 int), (r30v7 int) binds: [B:339:0x0155, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r31v7 int) = (r31v3 int), (r31v8 int) binds: [B:339:0x0155, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r32v7 int) = (r32v3 int), (r32v8 int) binds: [B:339:0x0155, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r33v8 int) = (r33v4 int), (r33v9 int) binds: [B:339:0x0155, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x00b7 A[PHI: r8 r9 r18 r19 r28 r29 r30 r31 r32 r33
      0x00b7: PHI (r8v2 boolean) = (r8v5 boolean), (r8v6 boolean) binds: [B:305:0x00b5, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r9v6 int) = (r9v9 int), (r9v10 int) binds: [B:305:0x00b5, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r18v1 int) = (r18v4 int), (r18v5 int) binds: [B:305:0x00b5, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r19v1 int) = (r19v4 int), (r19v5 int) binds: [B:305:0x00b5, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r28v1 int) = (r28v4 int), (r28v5 int) binds: [B:305:0x00b5, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r29v2 int) = (r29v5 int), (r29v6 int) binds: [B:305:0x00b5, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r30v3 int) = (r30v6 int), (r30v7 int) binds: [B:305:0x00b5, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r31v4 int) = (r31v7 int), (r31v8 int) binds: [B:305:0x00b5, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r32v4 int) = (r32v7 int), (r32v8 int) binds: [B:305:0x00b5, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r33v5 int) = (r33v8 int), (r33v9 int) binds: [B:305:0x00b5, B:303:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0132 A[PHI: r8 r9 r18 r19 r27 r28 r29 r30 r31 r32 r33
      0x0132: PHI (r8v4 boolean) = (r8v2 boolean), (r8v5 boolean) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r9v8 int) = (r9v6 int), (r9v9 int) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r18v3 int) = (r18v1 int), (r18v4 int) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r19v3 int) = (r19v1 int), (r19v4 int) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r27v2 int) = (r27v0 int), (r27v3 int) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r28v3 int) = (r28v1 int), (r28v4 int) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r29v4 int) = (r29v2 int), (r29v5 int) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r30v5 int) = (r30v3 int), (r30v6 int) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r31v6 int) = (r31v4 int), (r31v7 int) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r32v6 int) = (r32v4 int), (r32v7 int) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r33v7 int) = (r33v5 int), (r33v8 int) binds: [B:307:0x00b9, B:305:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x013b A[PHI: r8 r9 r29 r30 r31 r32 r33
      0x013b: PHI (r8v1 boolean) = (r8v0 boolean), (r8v7 boolean) binds: [B:298:0x009d, B:300:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x013b: PHI (r9v5 int) = (r9v4 int), (r9v11 int) binds: [B:298:0x009d, B:300:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x013b: PHI (r29v1 int) = (r29v0 int), (r29v7 int) binds: [B:298:0x009d, B:300:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x013b: PHI (r30v2 int) = (r30v1 int), (r30v8 int) binds: [B:298:0x009d, B:300:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x013b: PHI (r31v3 int) = (r31v2 int), (r31v9 int) binds: [B:298:0x009d, B:300:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x013b: PHI (r32v3 int) = (r32v2 int), (r32v9 int) binds: [B:298:0x009d, B:300:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x013b: PHI (r33v4 int) = (r33v3 int), (r33v10 int) binds: [B:298:0x009d, B:300:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void enable() {
        int iA00;
        int iA002;
        int i;
        int iA003;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int iA004;
        int iA005;
        int i8;
        int i9;
        int iA006;
        String strA01;
        int i10;
        int iA007;
        int iA008;
        int i11;
        String strGenerateLocalSymbolsFilePath;
        int iA03 = C0DX.A03(-22906218);
        TraceContext traceContext = this.mEnablingContext;
        int iA009 = traceContext == null ? 2 : traceContext.A08.A00("provider.memory_allocation.sampling_strategy", 2);
        int iA0010 = traceContext == null ? 0 : traceContext.A08.A00("provider.memory_allocation.small_allocation_sample_rate", 500);
        if (traceContext == null) {
            iA00 = 0;
            iA002 = 65536;
        } else {
            iA00 = traceContext.A08.A00("provider.memory_allocation.big_allocation_sample_rate", 1);
            iA002 = traceContext.A08.A00("provider.memory_allocation.big_allocation_threshold", 65536);
            i = 0;
            if (traceContext.A08.A02("provider.memory_allocation.unwind_stacks", true)) {
            }
            iA003 = Build.VERSION.SDK_INT >= 29 ? 3 : 1;
            if (traceContext == null) {
                iA003 = traceContext.A08.A00("provider.memory_allocation.unwinder_type", iA003);
                i2 = traceContext.A08.A02("provider.memory_allocation.track_deallocation", true) ? 1 : 0;
            }
            int iA0011 = 512;
            if (traceContext == null) {
                iA0011 = traceContext.A08.A00("provider.memory_allocation.async_unwinder_queue_size", 512);
                i3 = 1;
                if (!traceContext.A08.A02("provider.memory_allocation.share_async_unwinder_thread", false)) {
                    i3 = 0;
                    if (traceContext != null) {
                        i4 = 0;
                        if (traceContext.A08.A02("provider.memory_allocation.use_lock_free_queue_async_unwinder", true)) {
                            i4 = 1;
                            if (traceContext != null) {
                                i5 = 1;
                                if (!traceContext.A08.A02("provider.memory_allocation.skip_intercepted_refs_step", false)) {
                                    i5 = 0;
                                    if (traceContext != null) {
                                        i6 = 1;
                                        if (!traceContext.A08.A02("provider.memory_allocation.log_async_unwider_queue_stats", false)) {
                                            i6 = 0;
                                            if (traceContext != null) {
                                                z = true;
                                                if (!traceContext.A08.A02("provider.memory_allocation.use_weak_ref_to_track_deallocation", false)) {
                                                    z = false;
                                                    if (traceContext != null) {
                                                        i7 = 1;
                                                        if (!traceContext.A08.A02("provider.memory_allocation.use_global_weak_ref", false)) {
                                                            i7 = 0;
                                                            if (traceContext == null) {
                                                                iA004 = 0;
                                                                iA005 = 0;
                                                            } else {
                                                                iA004 = traceContext.A08.A00("provider.memory_allocation.async_unwinder_thread_priority", 0);
                                                                iA005 = traceContext.A08.A00("provider.memory_allocation.time_auto_process_refs", 0);
                                                                i8 = 1;
                                                                if (traceContext.A08.A02("provider.memory_allocation.log_mapping_status_per_frame", false)) {
                                                                    i9 = 0;
                                                                    if (traceContext.A08.A02("provider.memory_allocation.unwind_jit_frames", true)) {
                                                                        i9 = 1;
                                                                        iA006 = traceContext == null ? 0 : traceContext.A08.A00("provider.memory_allocation.elements_to_discard_on_unwinder_overflow", 0);
                                                                    }
                                                                }
                                                            }
                                                            i8 = 0;
                                                            if (traceContext != null) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            String strGenerateMemoryMappingFilePath = null;
            if (traceContext == null) {
                strA01 = traceContext.A08.A01("provider.memory_allocation.dynamic_sampling_config", null);
                i10 = 1;
                if (!traceContext.A08.A02("provider.memory_allocation.log_async_unwinder_failure", false)) {
                }
                if (traceContext == null) {
                    iA007 = 256;
                    iA008 = 0;
                } else {
                    iA007 = traceContext.A08.A00("provider.memory_allocation.max_unwind_depth", 256);
                    iA008 = traceContext.A08.A00("provider.memory_allocation.when_to_start", 0);
                    i11 = 1;
                    if (!traceContext.A08.A02("provider.memory_allocation.log_allocation_failures", false)) {
                    }
                    this.mIsFileBackedBuffer = false;
                    boolean zA1S = false;
                    if (traceContext != null) {
                        zA1S = AnonymousClass001.A1S(traceContext.A09.getFilePath());
                        this.mIsFileBackedBuffer = zA1S;
                    }
                    if (iA003 == -1) {
                        if (iA003 == 3 && traceContext != null && zA1S) {
                            Buffer buffer = traceContext.A09;
                            strGenerateMemoryMappingFilePath = buffer.generateMemoryMappingFilePath();
                            strGenerateLocalSymbolsFilePath = buffer.generateLocalSymbolsFilePath();
                        }
                        boolean z2 = this.mIsFileBackedBuffer;
                        synchronized (C16930jM.class) {
                            AbstractC20710qO abstractC20710qO = C20800qY.A00;
                            StringBuilder sbA0l = AnonymousClass001.A0l(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                            sbA0l.append(z2 ? 1 : 0);
                            sbA0l.append(',');
                            AbstractC24870yj.A03(sbA0l, iA009, iA0010, iA00);
                            AbstractC24870yj.A03(sbA0l, iA002, iA003, i2);
                            AbstractC24870yj.A03(sbA0l, iA0011, i3, i4);
                            AbstractC24870yj.A03(sbA0l, i5, i6, i7);
                            AbstractC24870yj.A03(sbA0l, iA004, iA005, i8);
                            sbA0l.append(i9);
                            sbA0l.append(',');
                            sbA0l.append(iA006);
                            sbA0l.append(",(");
                            sbA0l.append(strA01);
                            sbA0l.append("),");
                            AbstractC24870yj.A03(sbA0l, i10, iA007, iA008);
                            sbA0l.append(i11);
                            abstractC20710qO.A02(AbstractC19630oQ.A6l, EnumC20320pd.CRITICAL_REPORT, sbA0l.toString());
                            C16930jM.A03 = true;
                            C16930jM.A00 = true;
                            C16930jM.A00();
                        }
                        if (i2 != 0) {
                            try {
                                C24010wk c24010wk = new C24010wk();
                                c24010wk.A05 = AnonymousClass001.A0x();
                                c24010wk.A08 = new String[1];
                                c24010wk.A07 = new long[1];
                                c24010wk.A02 = this;
                                c24010wk.A03 = this;
                                c24010wk.A06 = z;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.mDeallocationMonitor = c24010wk;
                            } catch (Throwable th) {
                                C18960nH.A0I("MemoryAllocationProvider", "Exception while initializing java memory allocation provider.", th);
                                synchronized (C16930jM.class) {
                                    C16930jM.A03 = false;
                                    C16930jM.A00 = false;
                                    C16930jM.A00();
                                }
                            }
                        }
                        if (nativeInitialize(this.mDeallocationMonitor, this, getLogger(), iA009, iA0010, iA00, iA002, iA003, i2, strGenerateMemoryMappingFilePath, iA0011, i3, i4, i5, i6, i7, iA004, iA005, i8, i9, iA006, strA01, i10, iA007, strGenerateLocalSymbolsFilePath, i11) != 0) {
                            synchronized (C16930jM.class) {
                                C16930jM.A03 = false;
                                C16930jM.A00 = false;
                                C16930jM.A00();
                            }
                        } else if (iA008 == 0) {
                            startProfiling();
                        } else {
                            this.mProviderTriggerMonitor = new C0zD(this, iA008);
                        }
                        C0DX.A09(65702128, iA03);
                        return;
                    }
                    iA003 = i;
                    strGenerateLocalSymbolsFilePath = null;
                    boolean z22 = this.mIsFileBackedBuffer;
                    synchronized (C16930jM.class) {
                    }
                }
                i11 = 0;
                this.mIsFileBackedBuffer = false;
                boolean zA1S2 = false;
                if (traceContext != null) {
                }
                if (iA003 == -1) {
                }
                strGenerateLocalSymbolsFilePath = null;
                boolean z222 = this.mIsFileBackedBuffer;
                synchronized (C16930jM.class) {
                }
            } else {
                strA01 = null;
            }
            i10 = 0;
            if (traceContext == null) {
            }
            i11 = 0;
            this.mIsFileBackedBuffer = false;
            boolean zA1S22 = false;
            if (traceContext != null) {
            }
            if (iA003 == -1) {
            }
            strGenerateLocalSymbolsFilePath = null;
            boolean z2222 = this.mIsFileBackedBuffer;
            synchronized (C16930jM.class) {
            }
        }
        i = 1;
        if (Build.VERSION.SDK_INT >= 29) {
        }
        if (traceContext == null) {
        }
        int iA00112 = 512;
        if (traceContext == null) {
        }
        String strGenerateMemoryMappingFilePath2 = null;
        if (traceContext == null) {
        }
        i10 = 0;
        if (traceContext == null) {
        }
        i11 = 0;
        this.mIsFileBackedBuffer = false;
        boolean zA1S222 = false;
        if (traceContext != null) {
        }
        if (iA003 == -1) {
        }
        strGenerateLocalSymbolsFilePath = null;
        boolean z22222 = this.mIsFileBackedBuffer;
        synchronized (C16930jM.class) {
        }
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        if (!nativeIsTracingEnabled()) {
            return 0;
        }
        int i = PROVIDER_MEMORY;
        if (TraceEvents.isEnabled(i)) {
            return i;
        }
        return 0;
    }

    @Override // p000X.AbstractC24870yj
    public void onTraceEnded(TraceContext traceContext, C0MU c0mu) {
        int iA03 = C0DX.A03(543012337);
        stopTraceIfRunning();
        C0DX.A09(1232010347, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void onTraceStarted(TraceContext traceContext, C0MU c0mu) {
        int iA03 = C0DX.A03(331605494);
        super.onTraceStarted(traceContext, c0mu);
        synchronized (this) {
            try {
                this.mRunning = true;
                nativeResetFrameworkNamesSet();
            } catch (Throwable th) {
                C0DX.A09(2099817828, iA03);
                throw th;
            }
        }
        C0DX.A09(1400048898, iA03);
    }

    @Override // p000X.InterfaceC09400Kn
    public void onTrigger() throws IOException {
        startProfiling();
    }

    public void setErrorMessage(String str) {
        this.mErrorMessage = str;
    }
}
