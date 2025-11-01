package com.facebook.profilo.provider.memorymappings;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import p000X.AbstractC24870yj;
import p000X.C0DX;
import p000X.C16930jM;

/* loaded from: classes.dex */
public final class MemoryMappingActionsProvider extends AbstractC24870yj {
    public static final int PROVIDER_MAPPINGS = ProvidersRegistry.A00.A02("memory_mapping_actions");
    public boolean isProfiling;

    public static native void nativeStartProfiling(MultiBufferLogger multiBufferLogger, int i, int i2, String str, boolean z, boolean z2, int i3, boolean z3, boolean z4, int i4, String str2);

    public static native void nativeStopProfiling();

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDER_MAPPINGS;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        if (!this.isProfiling) {
            return 0;
        }
        int i = PROVIDER_MAPPINGS;
        if (TraceEvents.isEnabled(i)) {
            return i;
        }
        return 0;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int iA03 = C0DX.A03(2132660497);
        nativeStopProfiling();
        this.isProfiling = false;
        synchronized (C16930jM.class) {
            C16930jM.A01 = false;
            C16930jM.A00();
        }
        C0DX.A09(-930113607, iA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021 A[PHI: r11
      0x0021: PHI (r11v3 boolean) = (r11v0 boolean), (r11v4 boolean) binds: [B:10:0x001f, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[PHI: r11
      0x002c: PHI (r11v2 boolean) = (r11v0 boolean), (r11v3 boolean) binds: [B:10:0x001f, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[PHI: r13 r14
      0x0036: PHI (r13v4 int) = (r13v0 int), (r13v5 int) binds: [B:35:0x007d, B:18:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r14v4 boolean) = (r14v0 boolean), (r14v5 boolean) binds: [B:35:0x007d, B:18:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041 A[PHI: r13 r14
      0x0041: PHI (r13v1 int) = (r13v4 int), (r13v5 int) binds: [B:20:0x003f, B:18:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r14v1 boolean) = (r14v4 boolean), (r14v5 boolean) binds: [B:20:0x003f, B:18:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063 A[PHI: r13 r14 r15
      0x0063: PHI (r13v3 int) = (r13v1 int), (r13v4 int) binds: [B:22:0x0042, B:20:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r14v3 boolean) = (r14v1 boolean), (r14v4 boolean) binds: [B:22:0x0042, B:20:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r15v2 boolean) = (r15v0 boolean), (r15v3 boolean) binds: [B:22:0x0042, B:20:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void enable() {
        int iA00;
        int iA002;
        boolean z;
        boolean z2;
        int iA003;
        boolean z3;
        boolean z4;
        int iA004;
        String strGenerateLocalSymbolsFilePath;
        String strGenerateMemoryMappingFilePath;
        int i;
        int iA03 = C0DX.A03(1667667562);
        TraceContext traceContext = this.mEnablingContext;
        if (traceContext == null) {
            iA00 = 0;
            iA002 = 0;
        } else {
            iA00 = traceContext.A08.A00("provider.memory_mapping_actions.unwinder_type", 0);
            iA002 = traceContext.A08.A00("provider.memory_mapping_actions.max_unwind_depth", 0);
        }
        if (traceContext != null) {
            z = false;
            if (traceContext.A08.A02("provider.memory_mapping_actions.detail_fd", true)) {
                z = true;
                if (traceContext != null) {
                    z2 = traceContext.A08.A02("provider.memory_mapping_actions.log_unmapping", true);
                }
            }
        }
        if (traceContext != null) {
            iA003 = traceContext.A08.A00("provider.memory_mapping_actions.async_unwinder_queue_size", 256);
            z3 = true;
            if (traceContext.A08.A02("provider.memory_mapping_actions.share_async_unwinder_thread", false)) {
                z4 = true;
                if (!traceContext.A08.A02("provider.memory_mapping_actions.use_lock_free_queue_async_unwinder", true)) {
                    z4 = false;
                    iA004 = traceContext == null ? 0 : traceContext.A08.A00("provider.memory_mapping_actions.async_unwinder_thread_priority", 0);
                }
            }
            if (iA00 != 0 || traceContext == null) {
                strGenerateLocalSymbolsFilePath = null;
                strGenerateMemoryMappingFilePath = null;
            } else {
                Buffer buffer = traceContext.A09;
                if (buffer.getFilePath() != null) {
                    strGenerateMemoryMappingFilePath = buffer.generateMemoryMappingFilePath();
                    strGenerateLocalSymbolsFilePath = buffer.generateLocalSymbolsFilePath();
                }
            }
            synchronized (C16930jM.class) {
                C16930jM.A04 = true;
                C16930jM.A01 = true;
                C16930jM.A00();
            }
            try {
                nativeStartProfiling(getLogger(), iA00, iA002, strGenerateMemoryMappingFilePath, z, z2, iA003, z3, z4, iA004, strGenerateLocalSymbolsFilePath);
                this.isProfiling = true;
                i = 596278585;
            } catch (RuntimeException e) {
                e.getMessage();
                synchronized (C16930jM.class) {
                    C16930jM.A04 = false;
                    C16930jM.A01 = false;
                    C16930jM.A00();
                    i = 849709483;
                }
            }
            C0DX.A09(i, iA03);
            return;
        }
        iA003 = 256;
        z3 = false;
        if (traceContext != null) {
        }
        if (iA00 != 0) {
            strGenerateLocalSymbolsFilePath = null;
            strGenerateMemoryMappingFilePath = null;
        }
        synchronized (C16930jM.class) {
        }
    }
}
