package com.facebook.wearable.common.comms.hera.shared.intf;

import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Participant;
import java.util.List;
import p000X.InterfaceC09350Kg;

/* loaded from: classes11.dex */
public interface IHeraCallEngineStateListener {

    /* loaded from: classes10.dex */
    public interface ICallStateListener {
        Object onCallEnd(String str, InterfaceC09350Kg interfaceC09350Kg);

        Object onCallStart(String str, CallStartInfo callStartInfo, InterfaceC09350Kg interfaceC09350Kg);
    }

    /* loaded from: classes10.dex */
    public interface ICameraStateListener {
        void onActiveCameraChanged(Camera camera);

        void onAvailableCameraChanged(List list);

        void onCameraSwitchComplete(Camera camera);

        void onCameraSwitchInProgress(Camera camera, Camera camera2);

        void onDesiredCameraChanged(Camera camera);
    }

    /* loaded from: classes10.dex */
    public interface IDeviceStateListener {
        void onDeviceStateChanged(List list);
    }

    /* loaded from: classes10.dex */
    public interface IPeerVideoStreamListener {
        void onPeerVideoStarted(Participant participant);

        void onPeerVideoStopped(Participant participant);
    }
}
