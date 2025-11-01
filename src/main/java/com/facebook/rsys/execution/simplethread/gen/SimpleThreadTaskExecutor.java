package com.facebook.rsys.execution.simplethread.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.execution.gen.TaskExecutor;
import p000X.AbstractC198909ab;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public abstract class SimpleThreadTaskExecutor {

    public final class CProxy extends SimpleThreadTaskExecutor {
        static {
            if (AbstractC198909ab.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            C20050pB.loadLibrary("rsyssimplethreadexecutionjni");
            AbstractC198909ab.A00 = true;
        }

        public static native SimpleThreadTaskExecutor createFromMcfType(McfReference mcfReference);

        public static native TaskExecutor createTaskExecutor(String str);

        public static native long nativeGetMcfTypeId();
    }
}
