package com.facebook.rsys.call.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.C8Pm;

/* loaded from: classes5.dex */
public abstract class CallModelUtils {

    public final class CProxy extends CallModelUtils {
        static {
            C8Pm.A00();
        }

        public static native CallModelUtils createFromMcfType(McfReference mcfReference);

        public static native boolean doesAnyParticipantHaveVideo(CallModel callModel);

        public static native int getNumRemoteParticipants(CallModel callModel);

        public static native long nativeGetMcfTypeId();
    }
}
