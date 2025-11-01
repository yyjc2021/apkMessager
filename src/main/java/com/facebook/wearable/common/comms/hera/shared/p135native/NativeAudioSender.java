package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.facebook.wearable.common.comms.rtc.hera.intf.IAudioSender;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawAudioSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class NativeAudioSender implements IAudioSender {
    public static final Companion Companion = new Companion();
    public static final String TAG = "NativeAudioSender";
    public final HybridData mHybridData;
    public final int streamId;

    public NativeAudioSender(int i, IRawAudioSource iRawAudioSource) {
        C24750yX.A0G(iRawAudioSource, 2);
        this.streamId = i;
        if (!C18P.A1Z(NativeFeatures.hasAudio$delegate)) {
            throw AnonymousClass001.A0q("NativeAudioSender not available! Check native build config.");
        }
        HeraNativeLoader.load();
        this.mHybridData = initHybrid(this.streamId, iRawAudioSource);
    }

    private final native void activateNative();

    private final native void deactivateNative();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid(int i, IRawAudioSource iRawAudioSource);

    @Override // p000X.InterfaceC55921RsP
    public void activate() {
        activateNative();
    }

    @Override // p000X.InterfaceC55921RsP
    public void deactivate() {
        deactivateNative();
    }

    @Override // p000X.InterfaceC55921RsP
    public native String getDebugStats();

    @Override // p000X.InterfaceC55921RsP
    public int getStreamId() {
        return this.streamId;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final boolean available() {
            return C18P.A1Z(NativeFeatures.hasAudio$delegate);
        }

        public Companion() {
        }
    }
}
