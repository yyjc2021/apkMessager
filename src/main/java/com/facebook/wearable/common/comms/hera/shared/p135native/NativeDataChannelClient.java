package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import com.meta.wearable.warp.core.intf.datachannel.IDataChannel;
import java.nio.ByteBuffer;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class NativeDataChannelClient {
    public final HybridData mHybridData;

    public NativeDataChannelClient(IRemoteRtcEndpoint iRemoteRtcEndpoint) {
        C24750yX.A0G(iRemoteRtcEndpoint, 1);
        HeraNativeLoader.load();
        this.mHybridData = initHybrid(iRemoteRtcEndpoint);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public final native IDataChannel createChannel(String str, String str2);

    public final native HybridData initHybrid(IRemoteRtcEndpoint iRemoteRtcEndpoint);

    public final native boolean onCoordinationMessage(int i, int i2, ByteBuffer byteBuffer);

    public final native void onRemoteAvailability(int i, boolean z);

    public final native void removeChannel(IDataChannel iDataChannel);
}
