package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.transport.gen.MessageReceiveCallbacks;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.rsys.transport.gen.SendMessageAttemptStats;
import com.facebook.rsys.transport.gen.SendMessageStats;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import com.facebook.rsys.transport.gen.SignalingTransportSink;
import com.facebook.rsys.transport.gen.StatusUpdate;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.webrtc.signaling.WebrtcSignalingMessageInterface;
import java.util.List;

/* renamed from: X.8RC */
/* loaded from: classes5.dex */
public final class C8RC extends SignalingTransportProxy {
    public C8SE A00;
    public boolean A01;
    public final int A02;
    public final C273418w A03;
    public final WebrtcSignalingMessageInterface A04;
    public final Object A05;
    public final FbUserSession A06;

    public C8RC(WebrtcSignalingMessageInterface webrtcSignalingMessageInterface) {
        C24750yX.A0G(webrtcSignalingMessageInterface, 1);
        this.A04 = webrtcSignalingMessageInterface;
        this.A03 = C273518x.A00(67805);
        this.A05 = new Object();
        FbUserSession fbUserSession = C19p.A07;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552));
        this.A02 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36604984061992380L);
    }

    public static final void A00(final C8RC c8rc, final SignalingMessage signalingMessage, final SignalingTransportCallback signalingTransportCallback, final SignalingTransportCallbackExt signalingTransportCallbackExt, final int i, final int i2) {
        String str;
        C97k c97k = new C97k(c8rc, signalingTransportCallback);
        C02M.A05("sendMultiwaySignalingMessage", 704642694);
        try {
            MetricIdentifiers metricIdentifiers = signalingMessage.metricIdentifiers;
            if (metricIdentifiers == null || (str = metricIdentifiers.messageType) == null) {
                str = StrictModeDI.empty;
            }
            int i3 = signalingMessage.transportChannel;
            WebrtcSignalingMessageInterface webrtcSignalingMessageInterface = c8rc.A04;
            boolean zSupportsMultiwaySignalingMessageExt = webrtcSignalingMessageInterface.supportsMultiwaySignalingMessageExt();
            C0M4 c0m4 = c8rc.A03.A00;
            C1WD c1wd = (C1WD) c0m4.get();
            AbstractC22375Akb.A01(c1wd, new C65482xp(c1wd, str, i3, 0, zSupportsMultiwaySignalingMessageExt));
            boolean zSendMultiwaySignalingMessage = signalingMessage.payload != null ? (signalingTransportCallbackExt == null || !webrtcSignalingMessageInterface.supportsMultiwaySignalingMessageExt()) ? webrtcSignalingMessageInterface.sendMultiwaySignalingMessage(signalingMessage.payload, c97k, i, signalingMessage.metricIdentifiers, Boolean.valueOf(signalingMessage.isRetryableMessage)) : webrtcSignalingMessageInterface.sendMultiwaySignalingMessageExt(signalingMessage.payload, c97k, new C1927797l(c8rc, signalingMessage, signalingTransportCallback, signalingTransportCallbackExt, new SignalingTransportCallbackExt(c8rc) { // from class: X.97m
                public final /* synthetic */ C8RC A02;

                {
                    this.A02 = c8rc;
                }

                @Override // com.facebook.rsys.transport.gen.SignalingTransportCallbackExt
                public void sendAttemptCallbackExt(SendMessageAttemptStats sendMessageAttemptStats) {
                    C24750yX.A0G(sendMessageAttemptStats, 0);
                    signalingTransportCallbackExt.sendAttemptCallbackExt(sendMessageAttemptStats);
                }

                @Override // com.facebook.rsys.transport.gen.SignalingTransportCallbackExt
                public void sendCompleteCallbackExt(SendMessageStats sendMessageStats) {
                    C24750yX.A0G(sendMessageStats, 0);
                    SignalingTransportCallbackExt signalingTransportCallbackExt2 = signalingTransportCallbackExt;
                    signalingTransportCallbackExt2.sendCompleteCallbackExt(sendMessageStats);
                    if (sendMessageStats.getIsSuccess()) {
                        return;
                    }
                    int i4 = i2;
                    C8RC c8rc2 = this.A02;
                    if (i4 < c8rc2.A02) {
                        C8RC.A00(c8rc2, signalingMessage, signalingTransportCallback, signalingTransportCallbackExt2, i, i4 + 1);
                    }
                }
            }), i, signalingMessage.metricIdentifiers, Boolean.valueOf(signalingMessage.isRetryableMessage)) : false;
            AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) c0m4.get();
            AbstractC22375Akb.A01(abstractC22375Akb, new C22430AlU(9, abstractC22375Akb, zSendMultiwaySignalingMessage));
            C02M.A00(1066044527);
        } catch (Throwable th) {
            AbstractC22375Akb abstractC22375Akb2 = (AbstractC22375Akb) C273418w.A0D(c8rc.A03);
            AbstractC22375Akb.A01(abstractC22375Akb2, new C22430AlU(9, abstractC22375Akb2, false));
            C02M.A00(482425164);
            throw th;
        }
    }

    @Override // com.facebook.rsys.transport.gen.SignalingTransportProxy
    public SignalingTransportSink getTransportSink() {
        return null;
    }

    @Override // com.facebook.rsys.transport.gen.SignalingTransportProxy
    public void onStatusUpdate(StatusUpdate statusUpdate) {
        C24750yX.A0G(statusUpdate, 0);
        this.A04.onStatusUpdate(statusUpdate);
    }

    @Override // com.facebook.rsys.transport.gen.SignalingTransportProxy
    public void sendSignalingMessage(SignalingMessage signalingMessage, SignalingTransportCallback signalingTransportCallback, SignalingTransportCallbackExt signalingTransportCallbackExt, int i) {
        C24750yX.A0G(signalingMessage, 0);
        C24750yX.A0G(signalingTransportCallback, 1);
        this.A04.sendSignalingMessage(signalingMessage, signalingTransportCallback, signalingTransportCallbackExt, i);
        A00(this, signalingMessage, signalingTransportCallback, signalingTransportCallbackExt, i, 0);
        synchronized (this.A05) {
            C8SE c8se = this.A00;
            if (c8se != null) {
                synchronized (c8se) {
                    if (c8se.A00) {
                        c8se.A00 = false;
                        List<C03R> list = c8se.A02;
                        for (C03R c03r : list) {
                            c8se.A01.signalingMessageReceived((SignalingMessage) c03r.first, (MessageReceiveCallbacks) c03r.second);
                        }
                        list.clear();
                    }
                }
            }
            this.A01 = false;
        }
    }

    @Override // com.facebook.rsys.transport.gen.SignalingTransportProxy
    public void setSink(SignalingTransportSink signalingTransportSink) {
        C24750yX.A0G(signalingTransportSink, 0);
        synchronized (this.A05) {
            this.A00 = new C8SE(signalingTransportSink, this.A01);
        }
    }
}
