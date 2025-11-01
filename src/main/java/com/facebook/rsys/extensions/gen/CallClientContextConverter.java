package com.facebook.rsys.extensions.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import p000X.AbstractC165647oU;
import p000X.AbstractC52354Plh;
import p000X.C20050pB;

/* loaded from: classes10.dex */
public abstract class CallClientContextConverter {

    public final class CProxy extends CallClientContextConverter {
        static {
            if (AbstractC52354Plh.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (AbstractC165647oU.A1L()) {
                C20050pB.loadLibrary("rsysextensionscallclientcontextjniStaging");
            } else {
                C20050pB.loadLibrary("rsysextensionscallclientcontextjniLatest");
            }
            AbstractC52354Plh.A00 = true;
        }

        public static native McfReference convertToMcfReference(CallClientContext callClientContext);

        public static native CallClientContextConverter createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
