package com.facebook.rsys.turnallocation.msys.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mci.RedactedString;
import com.facebook.rsys.turnallocation.gen.TurnAllocationProxy;
import p000X.C20050pB;
import p000X.C8UM;

/* loaded from: classes5.dex */
public abstract class TurnAllocationMsysProxy {

    public final class CProxy extends TurnAllocationMsysProxy {
        static {
            if (C8UM.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            C20050pB.loadLibrary("rsysturnallocationmsysjni");
            C8UM.A00 = true;
        }

        public static native TurnAllocationProxy create(NetworkSession networkSession, RedactedString redactedString);

        public static native TurnAllocationMsysProxy createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
