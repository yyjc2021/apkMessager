package com.facebook.rsys.corefeature.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.audio.gen.AudioProxy;
import com.facebook.rsys.base.gen.FeatureHolder;
import com.facebook.rsys.camera.gen.CameraProxy;
import com.facebook.rsys.groupexpansion.gen.GroupExpansionProxy;
import p000X.C20050pB;
import p000X.C8PK;
import p000X.C8RY;

/* loaded from: classes5.dex */
public abstract class CoreFeatureFactory {

    public final class CProxy extends CoreFeatureFactory {
        static {
            if (C8PK.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsyscorefeaturejniStaging");
            } else {
                C20050pB.loadLibrary("rsyscorefeaturejniLatest");
            }
            C8PK.A00 = true;
        }

        public static native FeatureHolder create(AudioProxy audioProxy, CameraProxy cameraProxy, GroupExpansionProxy groupExpansionProxy);

        public static native CoreFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
