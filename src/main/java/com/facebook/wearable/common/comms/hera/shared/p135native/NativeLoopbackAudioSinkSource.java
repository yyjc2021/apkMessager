package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.facebook.wearable.common.comms.rtc.hera.intf.INativeLoopbackAudioSinkSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class NativeLoopbackAudioSinkSource implements INativeLoopbackAudioSinkSource {
    public static final Companion Companion = new Companion();
    public static final String TAG = "NativeLoopbackAudioSinkSource";
    public static NativeLoopbackAudioSinkSource instance;
    public final HybridData mHybridData;

    public NativeLoopbackAudioSinkSource() {
        if (!C18P.A1Z(NativeFeatures.hasLoopbackAudio$delegate)) {
            throw AnonymousClass001.A0q("NativeLoopbackAudioSinkSource not available! Check native build config.");
        }
        HeraNativeLoader.load();
        this.mHybridData = initHybrid();
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.INativeLoopbackAudioSinkSource, com.facebook.wearable.common.comms.rtc.hera.intf.IRawAudioSink
    public native void release();

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final boolean available() {
            return C18P.A1Z(NativeFeatures.hasLoopbackAudio$delegate);
        }

        public final NativeLoopbackAudioSinkSource getInstance() {
            NativeLoopbackAudioSinkSource nativeLoopbackAudioSinkSource = NativeLoopbackAudioSinkSource.instance;
            if (nativeLoopbackAudioSinkSource == null) {
                nativeLoopbackAudioSinkSource = new NativeLoopbackAudioSinkSource();
                NativeLoopbackAudioSinkSource.instance = nativeLoopbackAudioSinkSource;
            }
            C24750yX.A0K(nativeLoopbackAudioSinkSource, "null cannot be cast to non-null type com.facebook.wearable.common.comms.hera.shared.native.NativeLoopbackAudioSinkSource");
            return nativeLoopbackAudioSinkSource;
        }

        public Companion() {
        }
    }
}
