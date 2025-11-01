package com.facebook.webrtc.signaling;

import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import com.facebook.rsys.transport.gen.StatusUpdate;
import p000X.InterfaceC21897AcH;
import p000X.InterfaceC21898AcI;
import p000X.InterfaceC22240AiK;

/* loaded from: classes5.dex */
public interface WebrtcSignalingMessageInterface {
    void onStatusUpdate(StatusUpdate statusUpdate);

    boolean sendMultiwaySignalingMessage(String str, String str2, byte[] bArr, MetricIdentifiers metricIdentifiers, Boolean bool);

    boolean sendMultiwaySignalingMessage(byte[] bArr, InterfaceC21897AcH interfaceC21897AcH, int i, MetricIdentifiers metricIdentifiers, Boolean bool);

    boolean sendMultiwaySignalingMessageExt(byte[] bArr, InterfaceC21897AcH interfaceC21897AcH, InterfaceC21898AcI interfaceC21898AcI, int i, MetricIdentifiers metricIdentifiers, Boolean bool);

    void sendSignalingMessage(SignalingMessage signalingMessage, SignalingTransportCallback signalingTransportCallback, SignalingTransportCallbackExt signalingTransportCallbackExt, int i);

    void setWebrtcInteractor(InterfaceC22240AiK interfaceC22240AiK);

    boolean supportsMultiwaySignalingMessageExt();

    void triggerEarlyConnection(boolean z);
}
