package com.facebook.wearable.common.comms.hera.shared.bridge;

import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeFeatures;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawAudioSink;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C18P;

/* loaded from: classes10.dex */
public final class VirtualRawAudioSink implements IRawAudioSink {
    public static final Companion Companion = new Companion();
    public final HybridData mHybridData;

    public VirtualRawAudioSink() {
        if (!C18P.A1Z(NativeFeatures.hasRsysAudio$delegate)) {
            throw AnonymousClass001.A0q("VirtualRawAudioSink not available! Check native build config.");
        }
        HeraNativeLoader.load();
        this.mHybridData = initHybrid();
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawAudioSink
    public native void release();

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final boolean available() {
            return C18P.A1Z(NativeFeatures.hasRsysAudio$delegate);
        }

        public Companion() {
        }
    }
}
