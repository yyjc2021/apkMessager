package com.facebook.wearable.common.comms.hera.host.intf;

import com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener;
import p000X.C03R;
import p000X.InterfaceC09350Kg;

/* loaded from: classes10.dex */
public interface IHeraCallManager {
    void addCallStateEventListener(IHeraCallEngineStateListener.ICallStateListener iCallStateListener);

    void addCameraStateEventListener(IHeraCallEngineStateListener.ICameraStateListener iCameraStateListener);

    void addDeviceStateEventListener(IHeraCallEngineStateListener.IDeviceStateListener iDeviceStateListener);

    void addPeerVideoStreamEventListener(IHeraCallEngineStateListener.IPeerVideoStreamListener iPeerVideoStreamListener);

    C03R getCurrentDesiredCamera();

    String getDebugStats();

    Object init(InterfaceC09350Kg interfaceC09350Kg);

    Object isCameraEnabled(String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg);

    Object isSelfVideoEnabled(InterfaceC09350Kg interfaceC09350Kg);

    Object isTogglingCameraSupported(InterfaceC09350Kg interfaceC09350Kg);

    boolean isWearableCameraActive();

    boolean isWearableCameraEnabled();

    Object release(InterfaceC09350Kg interfaceC09350Kg);

    void removeCallStateEventListener(IHeraCallEngineStateListener.ICallStateListener iCallStateListener);

    void removeCameraStateEventListener(IHeraCallEngineStateListener.ICameraStateListener iCameraStateListener);

    void removeDeviceStateEventListener(IHeraCallEngineStateListener.IDeviceStateListener iDeviceStateListener);

    void removePeerVideoStreamEventListener(IHeraCallEngineStateListener.IPeerVideoStreamListener iPeerVideoStreamListener);

    void setCallStateLogger(IHeraHostEventLogger iHeraHostEventLogger);

    void setPendingCamera(String str, String str2);

    void toggleCamera();

    void updateActiveCamera(String str, String str2);

    void updateActiveCameraOnSwitchComplete(boolean z);
}
