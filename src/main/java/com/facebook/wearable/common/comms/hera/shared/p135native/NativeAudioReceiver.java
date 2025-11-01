package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.facebook.wearable.common.comms.rtc.hera.intf.IAudioReceiver;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawAudioSink;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class NativeAudioReceiver implements IAudioReceiver {
    public static final Companion Companion = new Companion();
    public static final String TAG = "NativeAudioReceiver";
    public final HybridData mHybridData;
    public final int streamId;

    public NativeAudioReceiver(int i, IRawAudioSink iRawAudioSink) {
        C24750yX.A0G(iRawAudioSink, 2);
        this.streamId = i;
        if (!C18P.A1Z(NativeFeatures.hasAudio$delegate)) {
            throw AnonymousClass001.A0q("NativeAudioReceiver not available! Check native build config.");
        }
        HeraNativeLoader.load();
        this.mHybridData = initHybrid(this.streamId, iRawAudioSink);
    }

    private final native void connectNative();

    private final native void disconnectNative();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid(int i, IRawAudioSink iRawAudioSink);

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IAudioReceiver
    public void connect() {
        connectNative();
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IAudioReceiver
    public void disconnect() {
        disconnectNative();
    }

    @Override // p000X.InterfaceC55830RqS
    public native String getDebugStats();

    @Override // p000X.InterfaceC55830RqS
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
