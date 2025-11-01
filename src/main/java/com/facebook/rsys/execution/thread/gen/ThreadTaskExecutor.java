package com.facebook.rsys.execution.thread.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.execution.gen.TaskExecutor;
import p000X.AbstractC165647oU;
import p000X.AbstractC52353Plg;
import p000X.C20050pB;

/* loaded from: classes10.dex */
public abstract class ThreadTaskExecutor {

    public final class CProxy extends ThreadTaskExecutor {
        static {
            if (AbstractC52353Plg.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (AbstractC165647oU.A1L()) {
                C20050pB.loadLibrary("rsysthreadexecutionjniStaging");
            } else {
                C20050pB.loadLibrary("rsysthreadexecutionjniLatest");
            }
            AbstractC52353Plg.A00 = true;
        }

        public static native ThreadTaskExecutor createFromMcfType(McfReference mcfReference);

        public static native TaskExecutor createTaskExecutor(String str);

        public static native long nativeGetMcfTypeId();
    }
}
