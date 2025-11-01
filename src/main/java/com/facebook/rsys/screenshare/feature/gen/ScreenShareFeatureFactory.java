package com.facebook.rsys.screenshare.feature.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.base.gen.FeatureHolder;
import com.facebook.rsys.screenshare.gen.ScreenShareAudioProxy;
import com.facebook.rsys.screenshare.gen.ScreenShareProxy;
import p000X.AbstractC176758Nh;
import p000X.C20050pB;
import p000X.C8RY;

/* loaded from: classes5.dex */
public abstract class ScreenShareFeatureFactory {

    public final class CProxy extends ScreenShareFeatureFactory {
        static {
            if (AbstractC176758Nh.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsysscreensharefeaturejniStaging");
            } else {
                C20050pB.loadLibrary("rsysscreensharefeaturejniLatest");
            }
            AbstractC176758Nh.A00 = true;
        }

        public static native FeatureHolder create(int i, ScreenShareProxy screenShareProxy, ScreenShareAudioProxy screenShareAudioProxy);

        public static native ScreenShareFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
