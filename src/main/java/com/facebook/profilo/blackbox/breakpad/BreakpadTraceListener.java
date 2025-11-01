package com.facebook.profilo.blackbox.breakpad;

import com.facebook.common.build.BuildConstants;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.mmapbuf.core.Buffer;
import java.io.File;
import java.io.IOException;
import p000X.AnonymousClass001;
import p000X.C00Q;
import p000X.C055401p;
import p000X.C0JP;
import p000X.C0M4;
import p000X.C0Mj;
import p000X.C20050pB;
import p000X.C271818c;
import p000X.C3M6;

/* loaded from: classes2.dex */
public class BreakpadTraceListener extends C0JP {
    public static boolean sInitialized;
    public final C0M4 mDumpTraceManager = C271818c.A00(69234);

    public BreakpadTraceListener() {
        C055401p c055401p = C055401p.A0C;
        if (c055401p != null) {
            for (TraceContext traceContext : c055401p.A0B()) {
                if (traceContext.A01 == C00Q.A00) {
                    onTraceStart(traceContext);
                }
            }
        }
    }

    public static synchronized void ensureLibInitialized() {
        if (!sInitialized) {
            C20050pB.loadLibrary("profilo_breakpad");
            sInitialized = true;
        }
    }

    public static native void nativeOnTraceStart(Buffer buffer, String str, String str2, String str3, long j, long j2, int i);

    public static native void nativeOnTraceStop();

    @Override // p000X.C0JP, p000X.C01a
    public void onTraceAbort(TraceContext traceContext) {
        if (traceContext.A01 == C00Q.A00) {
            ensureLibInitialized();
            nativeOnTraceStop();
        }
    }

    @Override // p000X.C0JP, p000X.C01a
    public void onTraceStart(TraceContext traceContext) {
        if (traceContext.A01 == C00Q.A00) {
            ensureLibInitialized();
            C3M6 c3m6 = (C3M6) this.mDumpTraceManager.get();
            long j = traceContext.A06;
            File fileA00 = C3M6.A00(c3m6);
            if (fileA00 != null) {
                try {
                    StringBuilder sbA0o = AnonymousClass001.A0o(fileA00.getCanonicalPath());
                    sbA0o.append(File.separatorChar);
                    sbA0o.append(j);
                    String[] strArr = {AnonymousClass001.A0e("_tmp", sbA0o), AnonymousClass001.A0e(".pdmp", sbA0o)};
                    Buffer buffer = traceContext.A09;
                    String str = traceContext.A0D;
                    String str2 = strArr[0];
                    String str3 = strArr[1];
                    long j2 = traceContext.A06;
                    C0Mj c0Mj = traceContext.A07;
                    nativeOnTraceStart(buffer, str, str2, str3, j2, c0Mj == null ? 0L : c0Mj.getID(), BuildConstants.A01());
                } catch (IOException unused) {
                }
            }
        }
    }

    @Override // p000X.C0JP, p000X.C01a
    public void onTraceStop(TraceContext traceContext) {
        if (traceContext.A01 == C00Q.A00) {
            ensureLibInitialized();
            nativeOnTraceStop();
        }
    }
}
