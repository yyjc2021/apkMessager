package p000X;

import com.facebook.rssignalingtransportplatform.dgw.gen.SignalingTransportMessageReceiver;
import com.facebook.rsys.transport.gen.SignalingMessage;

/* renamed from: X.M0g */
/* loaded from: classes9.dex */
public final class C46431M0g extends SignalingTransportMessageReceiver {
    @Override // com.facebook.rssignalingtransportplatform.dgw.gen.SignalingTransportMessageReceiver
    public void onMessageReceived(SignalingMessage signalingMessage) {
        C24750yX.A0G(signalingMessage, 0);
        AbstractC33121bL.A0J(EnumC46562MFp.A03, signalingMessage.metricIdentifiers.flowId, signalingMessage.payload, r4.length);
    }
}
