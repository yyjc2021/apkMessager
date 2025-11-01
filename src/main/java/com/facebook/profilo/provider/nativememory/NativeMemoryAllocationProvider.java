package com.facebook.profilo.provider.nativememory;

import android.content.Context;
import android.os.Build;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.mallochooks.jni.NativeAllocationHooksUtil$NativeImpl;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.provider.nativememory.NativeMemoryAllocationProvider;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.File;
import java.io.IOException;
import p000X.AbstractC19630oQ;
import p000X.AbstractC20710qO;
import p000X.AbstractC24870yj;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0MU;
import p000X.C0zD;
import p000X.C16930jM;
import p000X.C17360kI;
import p000X.C19510oB;
import p000X.C20800qY;
import p000X.EnumC20320pd;
import p000X.InterfaceC09400Kn;

/* loaded from: classes.dex */
public final class NativeMemoryAllocationProvider extends AbstractC24870yj implements InterfaceC09400Kn {
    public static final int PROVIDER_MEMORY = ProvidersRegistry.A00.A02("native_memory_allocation");
    public boolean isProfiling;
    public final Context mContext;
    public String mErrorMessage;
    public boolean mIsFileBackedBuffer;
    public C0zD mProviderTriggerMonitor;
    public boolean mReuseDispatchTable;

    public static native int nativeInitializeProfiling(Object obj, MultiBufferLogger multiBufferLogger, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str, boolean z, boolean z2, int i9, boolean z3, boolean z4, boolean z5, int i10, boolean z6, int i11, String str2, boolean z7, int i12, int i13, int i14, boolean z8, String str3, boolean z9, int i15, boolean z10);

    public static native void nativeStartProfiling(boolean z);

    public static native void nativeStopProfiling();

    private synchronized void startProfiling() {
        File file;
        if (!this.isProfiling) {
            nativeStartProfiling(this.mReuseDispatchTable);
            if (this.mIsFileBackedBuffer && C19510oB.A04 != null && (file = C19510oB.A04.A0C) != null) {
                try {
                    AnonymousClass001.A0F(file, "nativemp").createNewFile();
                } catch (IOException unused) {
                }
            }
            this.isProfiling = true;
        }
    }

    private synchronized void stopTraceIfRunning() {
        if (this.isProfiling) {
            nativeStopProfiling();
            this.isProfiling = false;
        }
        C0zD c0zD = this.mProviderTriggerMonitor;
        if (c0zD != null) {
            c0zD.A01();
            this.mProviderTriggerMonitor = null;
        }
        synchronized (C16930jM.class) {
            C16930jM.A02 = false;
            C16930jM.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000e  */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int getTracingProviders() {
        int i;
        if (this.isProfiling) {
            i = PROVIDER_MEMORY;
            if (!TraceEvents.isEnabled(i)) {
                i = 0;
            }
        }
        return i;
    }

    public NativeMemoryAllocationProvider(Context context) {
        super("profilo_native_memory", new Runnable() { // from class: X.01E
            public static final String __redex_internal_original_name = "NativeMemoryAllocationProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = NativeMemoryAllocationProvider.PROVIDER_MEMORY;
                C20050pB.loadLibrary("profilo_native_memory");
            }
        });
        this.mContext = context;
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDER_MEMORY;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int iA03 = C0DX.A03(1026252937);
        stopTraceIfRunning();
        C0DX.A09(-467005302, iA03);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050 A[PHI: r20 r33
      0x0050: PHI (r20v8 int) = (r20v0 int), (r20v9 int) binds: [B:85:0x016a, B:26:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0050: PHI (r33v8 int) = (r33v0 int), (r33v9 int) binds: [B:85:0x016a, B:26:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d A[PHI: r20 r33
      0x005d: PHI (r20v1 int) = (r20v8 int), (r20v9 int) binds: [B:28:0x005b, B:26:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x005d: PHI (r33v1 int) = (r33v8 int), (r33v9 int) binds: [B:28:0x005b, B:26:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa A[PHI: r26
      0x00aa: PHI (r26v5 int) = (r26v0 int), (r26v6 int) binds: [B:54:0x00a8, B:52:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b6 A[PHI: r26
      0x00b6: PHI (r26v4 int) = (r26v0 int), (r26v5 int) binds: [B:54:0x00a8, B:56:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c6 A[PHI: r25 r26
      0x00c6: PHI (r25v0 int) = (r25v3 int), (r25v4 int) binds: [B:58:0x00b8, B:56:0x00b4] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r26v1 int) = (r26v4 int), (r26v5 int) binds: [B:58:0x00b8, B:56:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00db A[PHI: r27 r28
      0x00db: PHI (r27v0 int) = (r27v5 int), (r27v6 int) binds: [B:43:0x008a, B:41:0x0086] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r28v1 java.lang.String) = (r28v6 java.lang.String), (r28v7 java.lang.String) binds: [B:43:0x008a, B:41:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f0 A[PHI: r11 r23 r27 r28
      0x00f0: PHI (r11v1 int) = (r11v0 int), (r11v4 int) binds: [B:68:0x00ed, B:46:0x008f] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r23v1 int) = (r23v0 int), (r23v4 int) binds: [B:68:0x00ed, B:46:0x008f] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r27v1 int) = (r27v0 int), (r27v4 int) binds: [B:68:0x00ed, B:46:0x008f] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r28v2 java.lang.String) = (r28v1 java.lang.String), (r28v5 java.lang.String) binds: [B:68:0x00ed, B:46:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0129 A[PHI: r20 r32 r33
      0x0129: PHI (r20v7 int) = (r20v1 int), (r20v8 int) binds: [B:30:0x005f, B:28:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r32v6 int) = (r32v0 int), (r32v7 int) binds: [B:30:0x005f, B:28:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r33v7 int) = (r33v1 int), (r33v8 int) binds: [B:30:0x005f, B:28:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0138 A[PHI: r6 r20 r31 r32 r33
      0x0138: PHI (r6v5 boolean) = (r6v8 boolean), (r6v6 boolean) binds: [B:33:0x0064, B:78:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r20v6 int) = (r20v2 int), (r20v7 int) binds: [B:33:0x0064, B:78:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r31v4 boolean) = (r31v0 boolean), (r31v5 boolean) binds: [B:33:0x0064, B:78:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r32v5 int) = (r32v1 int), (r32v6 int) binds: [B:33:0x0064, B:78:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r33v6 int) = (r33v2 int), (r33v7 int) binds: [B:33:0x0064, B:78:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014e A[PHI: r6 r20 r22 r30 r31 r32 r33
      0x014e: PHI (r6v4 boolean) = (r6v9 boolean), (r6v10 boolean) binds: [B:36:0x006a, B:81:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x014e: PHI (r20v5 int) = (r20v3 int), (r20v6 int) binds: [B:36:0x006a, B:81:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x014e: PHI (r22v3 int) = (r22v1 int), (r22v4 int) binds: [B:36:0x006a, B:81:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x014e: PHI (r30v2 int) = (r30v0 int), (r30v3 int) binds: [B:36:0x006a, B:81:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x014e: PHI (r31v3 boolean) = (r31v1 boolean), (r31v4 boolean) binds: [B:36:0x006a, B:81:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x014e: PHI (r32v4 int) = (r32v2 int), (r32v5 int) binds: [B:36:0x006a, B:81:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x014e: PHI (r33v5 int) = (r33v3 int), (r33v6 int) binds: [B:36:0x006a, B:81:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0158  */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.facebook.profilo.ipc.TraceConfigExtras] */
    /* JADX WARN: Type inference failed for: r2v16, types: [com.facebook.profilo.ipc.TraceConfigExtras] */
    /* JADX WARN: Type inference failed for: r2v18, types: [com.facebook.profilo.ipc.TraceConfigExtras] */
    /* JADX WARN: Type inference failed for: r2v19, types: [com.facebook.profilo.ipc.TraceConfigExtras] */
    /* JADX WARN: Type inference failed for: r2v23, types: [com.facebook.profilo.ipc.TraceConfigExtras] */
    /* JADX WARN: Type inference failed for: r2v24, types: [com.facebook.profilo.ipc.TraceConfigExtras] */
    /* JADX WARN: Type inference failed for: r51v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r53v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r54v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r57v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r60v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r62v1 */
    /* JADX WARN: Type inference failed for: r62v2, types: [int] */
    /* JADX WARN: Type inference failed for: r62v3 */
    /* JADX WARN: Type inference failed for: r62v7 */
    /* JADX WARN: Type inference failed for: r62v8 */
    /* JADX WARN: Type inference failed for: r64v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r66v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r68v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void enable() {
        int iA00;
        int iA002;
        int iA003;
        int iA004;
        int iA005;
        int i;
        int iA006;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int iA007;
        boolean z3;
        int i4;
        int iA008;
        ?? r6;
        String strA01;
        int i5;
        int iA009;
        int i6;
        int i7;
        int iA0010;
        boolean z4;
        ?? r10;
        int i8;
        int i9;
        int iA0011;
        int i10;
        boolean zA00;
        boolean z5;
        String strGenerateLocalSymbolsFilePath;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int iA03 = C0DX.A03(2126727659);
        TraceContext traceContext = this.mEnablingContext;
        int iA0012 = 2;
        int iA0013 = traceContext == null ? 2 : traceContext.A08.A00("provider.native_memory_allocation.sampling_strategy", 2);
        int iA0014 = 0;
        if (traceContext == null) {
            iA00 = 0;
            iA002 = 0;
        } else {
            iA00 = traceContext.A08.A00("provider.native_memory_allocation.small_allocation_sample_rate", SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            iA002 = traceContext.A08.A00("provider.native_memory_allocation.big_allocation_sample_rate", 10);
        }
        int iA0015 = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
        if (traceContext != null) {
            iA0015 = traceContext.A08.A00("provider.native_memory_allocation.big_allocation_threshold", Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
        }
        if (Build.VERSION.SDK_INT >= 29 && BuildConstants.A03()) {
            iA0012 = 3;
        }
        if (traceContext != null) {
            iA0012 = traceContext.A08.A00("provider.native_memory_allocation.unwinder_type", iA0012);
        }
        if (traceContext == null) {
            iA003 = 256;
            iA004 = 100;
            iA005 = 8;
        } else {
            iA003 = traceContext.A08.A00("provider.native_memory_allocation.max_unwind_depth", 256);
            iA004 = traceContext.A08.A00("provider.native_memory_allocation.allocation_tracker_buffer_size", 100);
            iA005 = traceContext.A08.A00("provider.native_memory_allocation.allocation_tracker_bucket_count", 8);
            i = 1;
            if (!traceContext.A08.A02("provider.native_memory_allocation.mixed_stack", false)) {
            }
            if (traceContext != null) {
                iA006 = 512;
            } else {
                iA006 = traceContext.A08.A00("provider.native_memory_allocation.async_unwinder_queue_size", 512);
                i2 = 1;
                if (traceContext.A08.A02("provider.native_memory_allocation.share_async_unwinder_thread", false)) {
                    i3 = 0;
                    if (traceContext.A08.A02("provider.native_memory_allocation.use_lock_free_queue_async_unwinder", true)) {
                        i3 = 1;
                        if (traceContext == null) {
                            z = false;
                        } else {
                            z9 = false;
                            z = false;
                            z2 = true;
                            if (traceContext.A08.A02("provider.native_memory_allocation.log_async_unwider_queue_stats", false)) {
                                iA007 = traceContext.A08.A00("provider.native_memory_allocation.async_unwinder_thread_priority", 0);
                                i4 = 1;
                                z8 = z9;
                                z3 = z9;
                                if (!traceContext.A08.A02("provider.native_memory_allocation.log_mapping_status_per_frame", false)) {
                                    i4 = 0;
                                    z8 = z3;
                                    if (traceContext != null) {
                                        iA008 = 0;
                                        r6 = z3;
                                    } else {
                                        iA008 = traceContext.A08.A00("provider.native_memory_allocation.elements_to_discard_on_unwinder_overflow", 0);
                                        r6 = z8;
                                    }
                                }
                            }
                        }
                        z2 = false;
                        z9 = z;
                        if (traceContext == null) {
                            iA007 = 0;
                            z3 = z;
                        }
                        i4 = 0;
                        z8 = z3;
                        if (traceContext != null) {
                        }
                    }
                }
                String strGenerateMemoryMappingFilePath = null;
                if (traceContext != null) {
                    strA01 = traceContext.A08.A01("provider.native_memory_allocation.dynamic_sampling_config", null);
                    i5 = 1;
                    if (traceContext.A08.A02("provider.native_memory_allocation.log_async_unwinder_failure", false)) {
                        iA009 = traceContext.A08.A00("provider.native_memory_allocation.unwind_on_free_chance", 0);
                        i6 = 0;
                        if (traceContext.A08.A02("provider.native_memory_allocation.log_memory_events", true)) {
                            i6 = 1;
                            if (traceContext != null) {
                                z7 = false;
                                i7 = 1;
                                iA0010 = 0;
                            } else {
                                boolean zA1N = AnonymousClass001.A1N(traceContext.A08.A02("provider.native_memory_allocation.use_no_op_allocation_registry", false) ? 1 : 0);
                                i7 = traceContext.A08.A02("provider.native_memory_allocation.enable_allocation_tracker", true) ? 1 : 0;
                                iA0014 = traceContext.A08.A00("provider.native_memory_allocation.when_to_start", 0);
                                iA0010 = traceContext.A08.A00("provider.native_memory_allocation.hash_mode", r6);
                                z4 = true;
                                z7 = zA1N;
                                r10 = zA1N;
                                if (!traceContext.A08.A02("provider.native_memory_allocation.reuse_dispatch_table", r6)) {
                                }
                            }
                            z4 = false;
                            r10 = z7;
                        }
                    }
                    this.mReuseDispatchTable = z4;
                    if (traceContext == null) {
                        i8 = 1;
                        if (!traceContext.A08.A02("provider.native_memory_allocation.resolve_names_on_client", r6)) {
                            i8 = 0;
                            if (traceContext != null) {
                                i9 = 1;
                                if (!traceContext.A08.A02("provider.native_memory_allocation.enable_jit_unwinding", r6)) {
                                    i9 = 0;
                                    if (traceContext == null) {
                                        iA0011 = 0;
                                    } else {
                                        iA0011 = traceContext.A08.A00("provider.native_memory_allocation.allocation_threshold_for_sync_unwinding", r6);
                                        i10 = 1;
                                        if (!traceContext.A08.A02("provider.native_memory_allocation.avoid_unwinding_if_deallocated", r6)) {
                                        }
                                    }
                                    i10 = 0;
                                }
                            }
                        }
                    }
                    Context context = this.mContext;
                    boolean z10 = this.mReuseDispatchTable;
                    synchronized (C17360kI.class) {
                        zA00 = C17360kI.A00(context, z10);
                    }
                    if (zA00) {
                        this.mIsFileBackedBuffer = r6;
                        if (traceContext != null) {
                            Buffer buffer = traceContext.A09;
                            boolean zA1S = AnonymousClass001.A1S(buffer.getFilePath());
                            this.mIsFileBackedBuffer = zA1S;
                            if (zA1S) {
                                strGenerateMemoryMappingFilePath = buffer.generateMemoryMappingFilePath();
                                strGenerateLocalSymbolsFilePath = buffer.generateLocalSymbolsFilePath();
                                z5 = true;
                            } else {
                                z5 = false;
                                strGenerateLocalSymbolsFilePath = null;
                            }
                            boolean z11 = this.mIsFileBackedBuffer;
                            synchronized (C16930jM.class) {
                                AbstractC20710qO abstractC20710qO = C20800qY.A00;
                                StringBuilder sbA0l = AnonymousClass001.A0l(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                                sbA0l.append(z11 ? 1 : 0);
                                sbA0l.append(',');
                                AbstractC24870yj.A03(sbA0l, iA0013, iA00, iA002);
                                AbstractC24870yj.A03(sbA0l, iA0015, iA0012, iA003);
                                AbstractC24870yj.A03(sbA0l, iA004, iA005, i);
                                AbstractC24870yj.A03(sbA0l, iA006, i2, i3);
                                z6 = z2;
                                AbstractC24870yj.A03(sbA0l, z6 ? 1 : 0, iA007, i4);
                                sbA0l.append(iA008);
                                sbA0l.append(",(");
                                sbA0l.append(strA01);
                                sbA0l.append("),");
                                AbstractC24870yj.A03(sbA0l, i5, iA009, i6);
                                AbstractC24870yj.A03(sbA0l, r10, i7, i8);
                                sbA0l.append(i9);
                                sbA0l.append(',');
                                sbA0l.append(iA0011);
                                sbA0l.append(',');
                                sbA0l.append(i10);
                                abstractC20710qO.A02(AbstractC19630oQ.A86, EnumC20320pd.CRITICAL_REPORT, sbA0l.toString());
                                C16930jM.A05 = true;
                                C16930jM.A02 = true;
                                C16930jM.A00();
                            }
                            boolean zA1N2 = AnonymousClass001.A1N(i6);
                            ?? r62 = zA1N2;
                            if (r10 == 0) {
                                r62 = (zA1N2 ? 1 : 0) | 2;
                            }
                            if (i7 != 0) {
                                r62 = (r62 == true ? 1 : 0) | 4;
                            }
                            if (nativeInitializeProfiling(this, getLogger(), iA0013, iA00, iA002, iA0015, iA0012, iA003, iA004, iA005, strGenerateMemoryMappingFilePath, z5, i, iA006, i2, i3, z6, iA007, i4, iA008, strA01, i5, iA009, r62, iA0010, i8, strGenerateLocalSymbolsFilePath, i9, iA0011, i10) != 0) {
                                synchronized (C16930jM.class) {
                                    C16930jM.A05 = r6;
                                    C16930jM.A02 = r6;
                                    C16930jM.A00();
                                }
                            } else if (iA0014 == 0) {
                                startProfiling();
                            } else {
                                this.mProviderTriggerMonitor = new C0zD(this, iA0014);
                            }
                        }
                    } else {
                        String str = NativeAllocationHooksUtil$NativeImpl.sErrorMessage;
                        synchronized (C16930jM.class) {
                            C16930jM.A05 = r6;
                            C16930jM.A02 = r6;
                            C16930jM.A00();
                        }
                    }
                    C0DX.A09(1019505328, iA03);
                    return;
                }
                strA01 = null;
                i5 = 0;
                if (traceContext == null) {
                    iA009 = 0;
                }
                i6 = 1;
                if (traceContext != null) {
                }
                z4 = false;
                r10 = z7;
                this.mReuseDispatchTable = z4;
                if (traceContext == null) {
                }
                Context context2 = this.mContext;
                boolean z102 = this.mReuseDispatchTable;
                synchronized (C17360kI.class) {
                }
            }
            i2 = 0;
            if (traceContext == null) {
            }
            String strGenerateMemoryMappingFilePath2 = null;
            if (traceContext != null) {
            }
            i5 = 0;
            if (traceContext == null) {
            }
            i6 = 1;
            if (traceContext != null) {
            }
            z4 = false;
            r10 = z7;
            this.mReuseDispatchTable = z4;
            if (traceContext == null) {
            }
            Context context22 = this.mContext;
            boolean z1022 = this.mReuseDispatchTable;
            synchronized (C17360kI.class) {
            }
        }
        i = 0;
        if (traceContext != null) {
        }
        i2 = 0;
        if (traceContext == null) {
        }
        String strGenerateMemoryMappingFilePath22 = null;
        if (traceContext != null) {
        }
        i5 = 0;
        if (traceContext == null) {
        }
        i6 = 1;
        if (traceContext != null) {
        }
        z4 = false;
        r10 = z7;
        this.mReuseDispatchTable = z4;
        if (traceContext == null) {
        }
        Context context222 = this.mContext;
        boolean z10222 = this.mReuseDispatchTable;
        synchronized (C17360kI.class) {
        }
    }

    @Override // p000X.AbstractC24870yj
    public void onTraceEnded(TraceContext traceContext, C0MU c0mu) {
        int iA03 = C0DX.A03(-78574562);
        stopTraceIfRunning();
        C0DX.A09(-1884952386, iA03);
    }

    @Override // p000X.InterfaceC09400Kn
    public void onTrigger() {
        startProfiling();
    }

    public void setErrorMessage(String str) {
        this.mErrorMessage = str;
    }
}
