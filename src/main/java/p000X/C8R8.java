package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderApi;
import com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderSendInput;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.rsys.transport.gen.SendMessageStats;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import com.facebook.rsys.transport.gen.StatusUpdate;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8R8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8R8 implements InterfaceC22231Ai9 {
    public boolean A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ChatDTransportSenderApi A04;
    public final Queue A05;
    public final boolean A06;
    public final int A07;
    public final int A08;
    public final C54422bh A09;
    public final InterfaceC90164Io A0A;
    public final Function1 A0B;

    public C8R8(FbUserSession fbUserSession, ChatDTransportSenderApi chatDTransportSenderApi, Function1 function1, boolean z) {
        C24750yX.A0G(function1, 4);
        this.A04 = chatDTransportSenderApi;
        this.A06 = z;
        this.A0B = function1;
        this.A01 = C273518x.A00(65725);
        this.A03 = C273518x.A00(67805);
        this.A02 = C273318u.A00(16444);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A0A = interfaceC90164IoA08;
        C54422bh c54422bh = (C54422bh) C1C7.A02(null, fbUserSession, 68252);
        this.A09 = c54422bh;
        this.A05 = new LinkedList();
        if (!chatDTransportSenderApi.hasChatDSender()) {
            throw AnonymousClass001.A0L("Cannot instantiate ChatDSignalingTransport without an available RSChatDSender.");
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        this.A07 = (int) mobileConfigUnsafeContext.AxI(36602596060830039L);
        this.A08 = (int) mobileConfigUnsafeContext.AxI(36602596061026649L);
        final SettableFuture settableFuture = c54422bh.A00;
        C24750yX.A0B(settableFuture);
        settableFuture.addListener(new Runnable() { // from class: X.8R9
            public static final String __redex_internal_original_name = "ChatDSignalingTransport$2";

            @Override // java.lang.Runnable
            public final void run() {
                Object next;
                C8R8 c8r8 = this.A00;
                Queue queue = c8r8.A05;
                ListenableFuture listenableFuture = settableFuture;
                synchronized (queue) {
                    if (listenableFuture.isCancelled()) {
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        while (!queue.isEmpty()) {
                            Object objPoll = queue.poll();
                            if (objPoll == null) {
                                throw AnonymousClass001.A0O();
                            }
                            ChatDTransportSenderSendInput chatDTransportSenderSendInput = (ChatDTransportSenderSendInput) objPoll;
                            String str = chatDTransportSenderSendInput.remoteSignalingId;
                            if (str == null) {
                                str = StrictModeDI.empty;
                            }
                            Object objA0w = linkedHashMapA10.get(str);
                            if (objA0w == null) {
                                objA0w = AbstractC165617oR.A0w(str, linkedHashMapA10);
                            }
                            List list = (List) objA0w;
                            String str2 = chatDTransportSenderSendInput.messageId;
                            if (str2 == null) {
                                str2 = StrictModeDI.empty;
                            }
                            list.add(str2);
                            SignalingTransportCallbackExt signalingTransportCallbackExt = chatDTransportSenderSendInput.extCallbacks;
                            if (signalingTransportCallbackExt != null) {
                                long j = SendMessageStats.sMcfTypeId;
                                signalingTransportCallbackExt.sendCompleteCallbackExt(new SendMessageStats((short) 0, 0L, 0L, 0L, false, -3, "intentional_drop", 21, 0, ((C1GO) C273418w.A0D(c8r8.A01)).A08(), null));
                            }
                        }
                        EnumC78313kS enumC78313kS = EnumC78313kS.A1h;
                        Iterator itA0t = C18O.A0t(linkedHashMapA10);
                        while (true) {
                            if (!itA0t.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = itA0t.next();
                                if (!C24750yX.areEqual((String) next, StrictModeDI.empty)) {
                                    break;
                                }
                            }
                        }
                        String str3 = (String) next;
                        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(linkedHashMapA10.size()));
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entry = (Map.Entry) itA10.next();
                            linkedHashMap.put(entry.getKey(), C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, (List) entry.getValue(), null));
                        }
                        AbstractC78323kT.A00(enumC78313kS, null, null, str3, linkedHashMap);
                        C78343kV.A03.A06("ChatDSignalingTransport", AnonymousClass001.A0Z(linkedHashMapA10, "MEMState future was canceled. Dropping messages: ", AnonymousClass001.A0k()), C18N.A1Z());
                    } else {
                        while (!queue.isEmpty()) {
                            ChatDTransportSenderApi chatDTransportSenderApi2 = c8r8.A04;
                            Object objPoll2 = queue.poll();
                            if (objPoll2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            chatDTransportSenderApi2.send((ChatDTransportSenderSendInput) objPoll2);
                        }
                    }
                    c8r8.A00 = true;
                }
            }
        }, (Executor) this.A02.A00.get());
    }

    private final Map A00() {
        return C03S.A01(new C03R("TimeSinceInitMs", String.valueOf(((C1GO) this.A01.A00.get()).A08())));
    }

    private final void A01(ChatDTransportSenderSendInput chatDTransportSenderSendInput) {
        SettableFuture settableFuture = this.A09.A00;
        C24750yX.A0B(settableFuture);
        if (settableFuture.isDone()) {
            this.A04.send(chatDTransportSenderSendInput);
            return;
        }
        Queue queue = this.A05;
        synchronized (queue) {
            if (this.A00) {
                this.A04.send(chatDTransportSenderSendInput);
            } else {
                queue.add(chatDTransportSenderSendInput);
            }
        }
    }

    private final void A02(String str) {
        AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A03.A00.get();
        AbstractC22375Akb.A01(abstractC22375Akb, new C22410AlA(str, abstractC22375Akb, 15));
    }

    @Override // p000X.InterfaceC22231Ai9
    public boolean CvK(MetricIdentifiers metricIdentifiers, String str, String str2, byte[] bArr, boolean z) {
        if (!this.A06) {
            return false;
        }
        A02("chatd_send_mws");
        A01(new ChatDTransportSenderSendInput(bArr, metricIdentifiers.flowId, str2, metricIdentifiers.sharedCallId, null, null, metricIdentifiers.messageType, Boolean.valueOf(z), A00()));
        return true;
    }

    @Override // p000X.InterfaceC22231Ai9
    public boolean CvL(MetricIdentifiers metricIdentifiers, InterfaceC21897AcH interfaceC21897AcH, byte[] bArr, int i, boolean z) {
        if (!this.A06 || i == 1) {
            return false;
        }
        A02("chatd_send_mws");
        A01(new ChatDTransportSenderSendInput(bArr, metricIdentifiers.flowId, metricIdentifiers.transactionId, metricIdentifiers.sharedCallId, ((C97k) interfaceC21897AcH).A01, null, metricIdentifiers.messageType, Boolean.valueOf(z), A00()));
        return true;
    }

    @Override // p000X.InterfaceC22231Ai9
    public boolean CvM(MetricIdentifiers metricIdentifiers, InterfaceC21897AcH interfaceC21897AcH, InterfaceC21898AcI interfaceC21898AcI, byte[] bArr, int i, boolean z) {
        if (!this.A06 || i == 1) {
            return false;
        }
        A02("chatd_send_mws_ext");
        C1927797l c1927797l = (C1927797l) interfaceC21898AcI;
        A01(new ChatDTransportSenderSendInput(bArr, metricIdentifiers.flowId, metricIdentifiers.transactionId, metricIdentifiers.sharedCallId, ((C97k) interfaceC21897AcH).A01, c1927797l.A01.isRetryableMessage ? c1927797l.A04 : c1927797l.A03, metricIdentifiers.messageType, Boolean.valueOf(z), A00()));
        return true;
    }

    @Override // p000X.InterfaceC22231Ai9
    public void onStatusUpdate(StatusUpdate statusUpdate) {
        int iIntValue = ((Number) this.A0B.invoke(statusUpdate)).intValue();
        ChatDTransportSenderApi chatDTransportSenderApi = this.A04;
        if (iIntValue > 0) {
            chatDTransportSenderApi.activeConnection();
        } else {
            chatDTransportSenderApi.idleConnection();
        }
    }

    @Override // p000X.InterfaceC22231Ai9
    public /* synthetic */ void sendSignalingMessage(SignalingMessage signalingMessage, SignalingTransportCallback signalingTransportCallback, SignalingTransportCallbackExt signalingTransportCallbackExt, int i) {
    }

    @Override // p000X.InterfaceC22231Ai9
    public void setWebrtcInteractor(InterfaceC22240AiK interfaceC22240AiK) {
    }

    @Override // p000X.InterfaceC22231Ai9
    public void triggerEarlyConnection(boolean z) {
        int i = z ? this.A08 : this.A07;
        if (i > 0) {
            this.A04.earlyConnection(i);
        }
    }
}
