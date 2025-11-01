package p000X;

import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import com.facebook.rsys.transport.gen.StatusUpdate;

/* renamed from: X.Ai9, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC22231Ai9 {
    boolean CvK(MetricIdentifiers metricIdentifiers, String str, String str2, byte[] bArr, boolean z);

    boolean CvL(MetricIdentifiers metricIdentifiers, InterfaceC21897AcH interfaceC21897AcH, byte[] bArr, int i, boolean z);

    boolean CvM(MetricIdentifiers metricIdentifiers, InterfaceC21897AcH interfaceC21897AcH, InterfaceC21898AcI interfaceC21898AcI, byte[] bArr, int i, boolean z);

    void onStatusUpdate(StatusUpdate statusUpdate);

    void sendSignalingMessage(SignalingMessage signalingMessage, SignalingTransportCallback signalingTransportCallback, SignalingTransportCallbackExt signalingTransportCallbackExt, int i);

    void setWebrtcInteractor(InterfaceC22240AiK interfaceC22240AiK);

    void triggerEarlyConnection(boolean z);
}
