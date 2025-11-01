package p000X;

import com.facebook.rsys.transport.gen.MessageReceiveCallbacks;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingTransportSink;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.8SE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8SE extends SignalingTransportSink {
    public boolean A00;
    public final SignalingTransportSink A01;
    public final List A02 = new ArrayList();

    public C8SE(SignalingTransportSink signalingTransportSink, boolean z) {
        this.A01 = signalingTransportSink;
        this.A00 = z;
    }

    @Override // com.facebook.rsys.transport.gen.SignalingTransportSink
    public void signalingMessageReceived(SignalingMessage signalingMessage, MessageReceiveCallbacks messageReceiveCallbacks) {
        C24750yX.A0G(signalingMessage, 0);
        synchronized (this) {
            if (this.A00) {
                this.A02.add(C18N.A17(new SignalingMessage(signalingMessage.signalingProtocol, signalingMessage.transportChannel, signalingMessage.metricIdentifiers, signalingMessage.payload, signalingMessage.extraContext, signalingMessage.incomingStats, true, signalingMessage.isRetryableMessage, 1), messageReceiveCallbacks));
            } else {
                this.A01.signalingMessageReceived(signalingMessage, messageReceiveCallbacks);
            }
        }
    }
}
