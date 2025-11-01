package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.facebook.wearable.common.comms.rtc.hera.intf.IAudioReceiver;
import com.facebook.wearable.common.comms.rtc.hera.intf.IAudioSender;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoReceiver;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSender;
import java.nio.ByteBuffer;
import java.util.List;
import p000X.BTR;
import p000X.C24750yX;
import p000X.C51214Omw;
import p000X.EnumC39789Iuw;
import p000X.InterfaceC55548RkH;
import p000X.InterfaceC55741Rnh;
import p000X.InterfaceC55742Rni;
import p000X.InterfaceC55920RsO;
import p000X.InterfaceC55922RsQ;
import p000X.InterfaceC56071RvL;

/* loaded from: classes10.dex */
public final class NativeLinkMultiplexer implements IRemoteRtcEndpoint, InterfaceC55922RsQ, InterfaceC55920RsO, InterfaceC55742Rni {
    public final HybridData mHybridData;
    public InterfaceC56071RvL onCoordinationCallback;
    public InterfaceC55548RkH onLoggingCallback;
    public InterfaceC55741Rnh onRemoteAvailability;

    public NativeLinkMultiplexer(List list) {
        C24750yX.A0G(list, 1);
        HeraNativeLoader.load();
        this.mHybridData = initHybrid(list);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid(List list);

    private final native void sendCoordination(int i, int i2, ByteBuffer byteBuffer);

    @Override // p000X.InterfaceC55920RsO
    public native void addLocalAudioReceiver(IAudioReceiver iAudioReceiver, int i, int i2);

    @Override // p000X.InterfaceC55920RsO
    public native void addLocalAudioSender(IAudioSender iAudioSender, int i, int i2);

    @Override // p000X.InterfaceC55922RsQ
    public native void addLocalVideoReceiver(IVideoReceiver iVideoReceiver, int i, int i2);

    @Override // p000X.InterfaceC55922RsQ
    public native void addLocalVideoSender(IVideoSender iVideoSender, int i, int i2);

    public final native String getDebugStats();

    public final native String getDebugStatsForNode(int i);

    public InterfaceC56071RvL getOnCoordinationCallback() {
        return this.onCoordinationCallback;
    }

    public InterfaceC55548RkH getOnLoggingCallback() {
        return this.onLoggingCallback;
    }

    public InterfaceC55741Rnh getOnRemoteAvailability() {
        return this.onRemoteAvailability;
    }

    public final void onCoordination(int i, int i2, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        try {
            InterfaceC56071RvL interfaceC56071RvL = this.onCoordinationCallback;
            if (interfaceC56071RvL != null) {
                interfaceC56071RvL.onCoordination(i, i2, byteBuffer);
            }
        } catch (Throwable th) {
            UtilsKt.handleUncaughtException(th);
        }
    }

    public final void onLoggingEvent(int i, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 1);
        try {
            InterfaceC55548RkH interfaceC55548RkH = this.onLoggingCallback;
            if (interfaceC55548RkH != null) {
                ((C51214Omw) interfaceC55548RkH).A00.A0O.handleLoggingEventMessage(i, byteBuffer);
            }
        } catch (Throwable th) {
            UtilsKt.handleUncaughtException(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onRemoteAvailability(int i, boolean z, String str, int i2) {
        C24750yX.A0G(str, 2);
        try {
            InterfaceC55741Rnh interfaceC55741Rnh = this.onRemoteAvailability;
            if (interfaceC55741Rnh != null) {
                interfaceC55741Rnh.onRemoteAvailability(i, z, new BTR((EnumC39789Iuw) EnumC39789Iuw.A00.get(i2), str));
            }
        } catch (Throwable th) {
            UtilsKt.handleUncaughtException(th);
        }
    }

    @Override // p000X.InterfaceC55920RsO
    public native void removeLocalAudioReceiver(IAudioReceiver iAudioReceiver);

    @Override // p000X.InterfaceC55920RsO
    public native void removeLocalAudioSender(IAudioSender iAudioSender);

    @Override // p000X.InterfaceC55922RsQ
    public native void removeLocalVideoReceiver(IVideoReceiver iVideoReceiver);

    @Override // p000X.InterfaceC55922RsQ
    public native void removeLocalVideoSender(IVideoSender iVideoSender);

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void sendCoordinationUpdate(int i, int i2, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        if (!byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.capacity());
            byteBufferAllocateDirect.put(byteBuffer);
            byteBufferAllocateDirect.flip();
            byteBuffer = byteBufferAllocateDirect;
        }
        sendCoordination(i, i2, byteBuffer);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void setOnCoordinationCallback(InterfaceC56071RvL interfaceC56071RvL) {
        this.onCoordinationCallback = interfaceC56071RvL;
    }

    public void setOnLoggingCallback(InterfaceC55548RkH interfaceC55548RkH) {
        this.onLoggingCallback = interfaceC55548RkH;
    }

    @Override // p000X.InterfaceC55742Rni
    public void setOnRemoteAvailability(InterfaceC55741Rnh interfaceC55741Rnh) {
        this.onRemoteAvailability = interfaceC55741Rnh;
    }
}
