package com.facebook.rsys.appdrivenaudio.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC58278T7p;

/* loaded from: classes11.dex */
public abstract class NativeAppDrivenAudioDevice {

    public final class CProxy extends NativeAppDrivenAudioDevice {
        static {
            AbstractC58278T7p.A00();
        }

        public static native AppDrivenAudioDevice create();

        public static native NativeAppDrivenAudioDevice createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
