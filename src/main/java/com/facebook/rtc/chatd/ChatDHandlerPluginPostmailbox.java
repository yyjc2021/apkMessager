package com.facebook.rtc.chatd;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mcf.MsysError;
import com.facebook.msys.mci.AccountSession;
import com.facebook.rsys.chatdtransportsender.gen.ChatDPublishDataContainer;
import com.facebook.rsys.chatdtransportsender.gen.ChatdStats;
import com.facebook.rsys.chatdtransportsender.gen.ChatdStatsCreator;
import com.facebook.rsys.transport.gen.ChatdSendStats;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.rsys.transport.gen.SendMessageStats;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import com.facebook.rtc.chatd.utils.JavaCppHelper;
import com.facebook.wamsys.wcc.TransferStats;
import com.facebook.wamsys.wcc.XMPPStats;
import com.facebook.wamsys.wcp.MultiwayNotificationResult;
import com.facebook.wamsys.wcp.MultiwaySendResult;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22363AkO;
import p000X.AbstractC33121bL;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C06S;
import p000X.C072509z;
import p000X.C08O;
import p000X.C0K4;
import p000X.C0K8;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C125785w0;
import p000X.C17700kr;
import p000X.C186968qu;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1BN;
import p000X.C1DO;
import p000X.C1GO;
import p000X.C201419hA;
import p000X.C21717AYe;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C44923LCq;
import p000X.C47373Mh4;
import p000X.C47374Mh5;
import p000X.C48J;
import p000X.C58972lH;
import p000X.C58982lI;
import p000X.C59112li;
import p000X.C5v7;
import p000X.C78343kV;
import p000X.C78353kW;
import p000X.C79233mE;
import p000X.ENR;
import p000X.EnumC125695vq;
import p000X.EnumC46562MFp;
import p000X.InterfaceC90164Io;
import p000X.RunnableC44915LCf;
import p000X.RunnableC44920LCn;

/* loaded from: classes9.dex */
public final class ChatDHandlerPluginPostmailbox extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(ChatDHandlerPluginPostmailbox.class, "appStateManager", "getAppStateManager()Lcom/facebook/common/appstate/AppStateManager;"), new C072509z(ChatDHandlerPluginPostmailbox.class, "mobileConfig", "getMobileConfig()Lcom/facebook/mobileconfig/factory/module/UserIdMetaConfig;"), new C072509z(ChatDHandlerPluginPostmailbox.class, "rtcSignalingFlowLogger", "getRtcSignalingFlowLogger()Lcom/facebook/rtc/helpers/signalingflowlogger/RtcSignalingFlowLogger;"), new C072509z(ChatDHandlerPluginPostmailbox.class, "rtcSignalingFlowUtils", "getRtcSignalingFlowUtils()Lcom/facebook/rtc/helpers/signalingflowlogger/RtcSignalingFlowUtils;"), new C072509z(ChatDHandlerPluginPostmailbox.class, "executor", "getExecutor()Lcom/facebook/common/executors/SerialListeningExecutorService;")};
    public final C273418w appStateManager$delegate;
    public final C47373Mh4 chatdSendStatsFactory;
    public final C273418w executor$delegate;
    public final EnumC125695vq fbMessageSource;
    public final JavaCppHelper javaCppHelper;
    public final EnumC46562MFp messageSource;
    public final C273418w mobileConfig$delegate;
    public final AccountSession pluginContext;
    public final C273418w rtcSignalingFlowLogger$delegate;
    public final C273418w rtcSignalingFlowUtils$delegate;
    public final C47374Mh5 sendMessageStatsFactory;
    public final C0K4 unexpectedEventReporter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatDHandlerPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this(accountSession, messengerSessionedMCPContext, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 28, 0 == true ? 1 : 0);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
    }

    private final List convertUserData(Object obj) {
        if (obj instanceof McfReference) {
            obj = this.javaCppHelper.convertPackedParamsToArrayList((McfReference) obj);
        } else {
            if (obj instanceof ArrayList) {
                return AbstractC12100Xa.A0m((Iterable) obj);
            }
            if (!(obj instanceof List)) {
                C78353kW c78353kW = C78343kV.A03;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Could not convert user data of type: ");
                Class<?> cls = obj.getClass();
                c78353kW.A06("ChatDSignaling", AnonymousClass001.A0b(new C08O(cls), sbA0k), C18N.A1Z());
                C201419hA c201419hAA01 = ((C186968qu) this.unexpectedEventReporter.getValue()).A01("chatd_m4a");
                c201419hAA01.A01("error", "userData_parse_failure");
                c201419hAA01.A01("class", String.valueOf(new C08O(cls)));
                c201419hAA01.A01("oncall", "rp_signaling_transport");
                c201419hAA01.A00();
                return C17700kr.A00;
            }
        }
        return (List) obj;
    }

    private final C1GO getAppStateManager() {
        return (C1GO) C273418w.A0D(this.appStateManager$delegate);
    }

    private final C48J getExecutor() {
        return (C48J) C273418w.A0D(this.executor$delegate);
    }

    private final InterfaceC90164Io getMobileConfig() {
        return AbstractC93744aC.A0L(this.mobileConfig$delegate);
    }

    private final C5v7 getRtcSignalingFlowLogger() {
        return (C5v7) C273418w.A0D(this.rtcSignalingFlowLogger$delegate);
    }

    private final C125785w0 getRtcSignalingFlowUtils() {
        return (C125785w0) C273418w.A0D(this.rtcSignalingFlowUtils$delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void internalHandleMessageResponse(MultiwaySendResult multiwaySendResult, Object obj) {
        Long l;
        Object obj2;
        int i;
        ChatdSendStats chatdSendStats;
        XMPPStats xmppStats;
        byte[] data = multiwaySendResult.getData();
        MsysError error = multiwaySendResult.getError();
        TransferStats outgoingStats = multiwaySendResult.getOutgoingStats();
        long encryptedBytes = (outgoingStats == null || (xmppStats = outgoingStats.getXmppStats()) == null) ? 0L : xmppStats.getEncryptedBytes();
        if (obj != null) {
            List listConvertUserData = convertUserData(obj);
            if (listConvertUserData.isEmpty()) {
                l = null;
            } else {
                if (listConvertUserData.get(0) instanceof ChatDPublishDataContainer) {
                    Object obj3 = listConvertUserData.get(0);
                    if (obj3 == null) {
                        C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.rsys.chatdtransportsender.gen.ChatDPublishDataContainer");
                        throw C0RU.createAndThrow();
                    }
                    ChatDPublishDataContainer chatDPublishDataContainer = (ChatDPublishDataContainer) obj3;
                    SignalingTransportCallbackExt signalingTransportCallbackExt = chatDPublishDataContainer.extCallbacks;
                    if (signalingTransportCallbackExt != null) {
                        if (C18N.A1V(C1DO.A0A, AbstractC93744aC.A0L(this.mobileConfig$delegate), 2342164130297627937L)) {
                            int code = error != null ? error.getCode() : 0;
                            ChatdStats chatdStatsCreate = ChatdStatsCreator.CProxy.create(this.pluginContext);
                            if (chatdStatsCreate != null) {
                                i = chatdStatsCreate.networkType;
                                String str = chatdStatsCreate.connectionState;
                                C24750yX.A0B(str);
                                long j = chatdStatsCreate.connectionId;
                                long j2 = chatdStatsCreate.lastConnectedTimeMs;
                                long j3 = chatdStatsCreate.catExpiryS;
                                String str2 = chatdStatsCreate.disconnectFlags;
                                C24750yX.A0B(str2);
                                chatdSendStats = new ChatdSendStats(str, j, j2, j3, str2, false, 0);
                            } else {
                                i = 0;
                                chatdSendStats = null;
                            }
                            signalingTransportCallbackExt.sendCompleteCallbackExt(new SendMessageStats((short) 1, encryptedBytes, 0L, 0L, AnonymousClass001.A1T(error), code, null, 21, i, getAppStateManager().A08(), chatdSendStats));
                        }
                    }
                    SignalingTransportCallback signalingTransportCallback = chatDPublishDataContainer.callbacks;
                    if (signalingTransportCallback != null) {
                        if (error == null) {
                            signalingTransportCallback.sendSuccessCallback();
                        } else {
                            signalingTransportCallback.sendFailureCallback();
                        }
                    }
                }
                if (listConvertUserData.size() >= 5 && ((obj2 = listConvertUserData.get(4)) == null || (obj2 instanceof Long))) {
                    l = (Long) obj2;
                }
            }
        }
        if (data == null || data.length == 0) {
            return;
        }
        AbstractC33121bL.A0J(this.messageSource, l, data, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void internalHandleNotification(AccountSession accountSession, MultiwayNotificationResult multiwayNotificationResult, String str) {
        XMPPStats xmppStats;
        byte[] data = multiwayNotificationResult.getData();
        int encryptedBytes = 0;
        if (data == null || data.length == 0) {
            C78343kV.A03.A05("ChatDSignaling", "Received empty notification", new Object[0]);
            return;
        }
        getRtcSignalingFlowLogger();
        long jNextInt = new Random().nextInt();
        C5v7 rtcSignalingFlowLogger = getRtcSignalingFlowLogger();
        String strA0Z = AbstractC10760Rg.A0Z("trigger_source_chatd_", str);
        C125785w0 rtcSignalingFlowUtils = getRtcSignalingFlowUtils();
        C24750yX.A0G(C0RG.A01, 1);
        C1BN.A09();
        HashMap mapA0w = AnonymousClass001.A0w();
        C271818c c271818cA0H = AbstractC93744aC.A0H();
        try {
            C44923LCq c44923LCq = ((ENR) C273418w.A0D(rtcSignalingFlowUtils.A00)).A00;
            String strA00 = AbstractC56223RyW.A00(9);
            C58982lI c58982lI = C58972lH.A02;
            HyperThriftBase hyperThriftBaseA00 = c44923LCq.A00.A00(new C59112li(new C58972lH(new ByteArrayInputStream(data)), -1L, -1L), strA00);
            Number number = (Number) hyperThriftBaseA00.A00(0);
            if (number != null) {
                String strA002 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                switch (number.intValue()) {
                    case 0:
                        strA002 = "JOIN";
                        break;
                    case 1:
                        strA002 = "SERVER_MEDIA_UPDATE";
                        break;
                    case 2:
                        strA002 = "HANGUP";
                        break;
                    case 3:
                        strA002 = "ICE_CANDIDATE";
                        break;
                    case 4:
                        strA002 = "RING";
                        break;
                    case 5:
                        strA002 = "DISMISS";
                        break;
                    case 6:
                        strA002 = "CONFERENCE_STATE";
                        break;
                    case 7:
                        strA002 = "ADD_PARTICIPANTS";
                        break;
                    case 8:
                        strA002 = "SUBSCRIPTION";
                        break;
                    case 9:
                        strA002 = "CLIENT_MEDIA_UPDATE";
                        break;
                    case 10:
                        strA002 = "DATA_MESSAGE";
                        break;
                    case 11:
                        strA002 = "REMOVE_PARTICIPANTS";
                        break;
                    case 18:
                        strA002 = "PING";
                        break;
                    case 20:
                        strA002 = "UPDATE";
                        break;
                    case 21:
                        strA002 = "NOTIFY";
                        break;
                    case 22:
                        strA002 = AnonymousClass000.A00(169);
                        break;
                    case 23:
                        strA002 = "CLIENT_EVENT";
                        break;
                    case 25:
                        strA002 = AnonymousClass000.A00(189);
                        break;
                    case 26:
                        strA002 = "APPROVAL";
                        break;
                    case 27:
                        strA002 = "TRANSFER";
                        break;
                    case 28:
                        strA002 = "WAKEUP";
                        break;
                }
                mapA0w.put("message_type", strA002);
            }
            Object objA00 = hyperThriftBaseA00.A00(16);
            if (objA00 != null) {
                mapA0w.put("user_id", objA00);
            }
            Object objA002 = hyperThriftBaseA00.A00(4);
            if (objA002 != null) {
                mapA0w.put("shared_call_id", objA002);
            }
            if (hyperThriftBaseA00.A00(18) != null) {
                long jA0F = C18P.A0F(c271818cA0H);
                Number number2 = (Number) hyperThriftBaseA00.A00(18);
                C24750yX.A0F(number2);
                AbstractC44810L6p.A1N("serverClientLatencyMs", mapA0w, jA0F - number2.longValue());
            }
            Object objA003 = hyperThriftBaseA00.A00(2);
            if (objA003 != null) {
                mapA0w.put("transaction_id", objA003);
            }
        } catch (C79233mE e) {
            C18960nH.A0H("RtcSignalingFlowUtils", "Thrift exception: could not extract metadata annotations from payload", e);
        }
        rtcSignalingFlowLogger.A08(new MetricIdentifiers(null, AbstractC44811L6q.A0g("transaction_id", mapA0w), AbstractC44811L6q.A0g("shared_call_id", mapA0w), null, AbstractC44811L6q.A0g("message_type", mapA0w)), this.fbMessageSource, strA0Z, jNextInt);
        C5v7 rtcSignalingFlowLogger2 = getRtcSignalingFlowLogger();
        C06S c06s = new C06S();
        c06s.A00("from_background", getAppStateManager().A0J() ? ConstantsKt.CAMERA_ID_FRONT : ConstantsKt.CAMERA_ID_BACK);
        rtcSignalingFlowLogger2.A07(c06s, "handle_notification", jNextInt);
        TransferStats incomingStats = multiwayNotificationResult.getIncomingStats();
        if (incomingStats != null && (xmppStats = incomingStats.getXmppStats()) != null) {
            encryptedBytes = xmppStats.getEncryptedBytes();
        }
        AbstractC33121bL.A0J(this.messageSource, Long.valueOf(jNextInt), data, encryptedBytes);
    }

    @Override // com.facebook.rtc.chatd.Postmailbox
    /* renamed from: ChatDHandlerPluginPostMailboxImpl_MEMHandleInMultiwaySessionedNotification */
    public boolean mo311xd7f53e24(MultiwayNotificationResult multiwayNotificationResult) {
        C24750yX.A0G(multiwayNotificationResult, 0);
        if (C18N.A1V(C1DO.A0A, AbstractC93744aC.A0L(this.mobileConfig$delegate), 2342164130297496864L)) {
            getExecutor().execute(new RunnableC44920LCn(this, multiwayNotificationResult));
            return true;
        }
        internalHandleNotification(this.pluginContext, multiwayNotificationResult, "sync");
        return true;
    }

    @Override // com.facebook.rtc.chatd.Postmailbox
    /* renamed from: ChatDHandlerPluginPostMailboxImpl_MEMMultiwayMessageSessionedHandler */
    public void mo312x58d4760d(MultiwaySendResult multiwaySendResult, Object obj) {
        C24750yX.A0G(multiwaySendResult, 0);
        if (C18N.A1X(AbstractC93744aC.A0L(this.mobileConfig$delegate), 2342164130297496864L)) {
            getExecutor().execute(new RunnableC44915LCf(this, multiwaySendResult, obj));
        } else {
            internalHandleMessageResponse(multiwaySendResult, obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatDHandlerPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext, JavaCppHelper javaCppHelper) {
        this(accountSession, messengerSessionedMCPContext, javaCppHelper, null, 0 == true ? 1 : 0, 24, 0 == true ? 1 : 0);
        C18Q.A0W(accountSession, messengerSessionedMCPContext, javaCppHelper);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatDHandlerPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext, JavaCppHelper javaCppHelper, C47374Mh5 c47374Mh5, C47373Mh4 c47373Mh4) {
        super(accountSession, messengerSessionedMCPContext);
        AbstractC22363AkO.A1U(accountSession, messengerSessionedMCPContext, javaCppHelper, c47374Mh5);
        C24750yX.A0G(c47373Mh4, 5);
        this.pluginContext = accountSession;
        this.javaCppHelper = javaCppHelper;
        this.sendMessageStatsFactory = c47374Mh5;
        this.chatdSendStatsFactory = c47373Mh4;
        this.appStateManager$delegate = C273518x.A00(65725);
        this.mobileConfig$delegate = AbstractC93734aB.A0b();
        this.unexpectedEventReporter = AnonymousClass016.A01(C21717AYe.A00);
        this.rtcSignalingFlowLogger$delegate = C273318u.A00(67575);
        this.rtcSignalingFlowUtils$delegate = C273518x.A00(67574);
        this.executor$delegate = C273318u.A00(16444);
        this.messageSource = EnumC46562MFp.A02;
        this.fbMessageSource = EnumC125695vq.CHAT_D;
    }

    public /* synthetic */ ChatDHandlerPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext, JavaCppHelper javaCppHelper, C47374Mh5 c47374Mh5, C47373Mh4 c47373Mh4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(accountSession, messengerSessionedMCPContext, (i & 4) != 0 ? new JavaCppHelper() : javaCppHelper, (i & 8) != 0 ? new C47374Mh5() : c47374Mh5, (i & 16) != 0 ? new C47373Mh4() : c47373Mh4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatDHandlerPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext, JavaCppHelper javaCppHelper, C47374Mh5 c47374Mh5) {
        this(accountSession, messengerSessionedMCPContext, javaCppHelper, c47374Mh5, new C47373Mh4());
        AbstractC22363AkO.A1U(accountSession, messengerSessionedMCPContext, javaCppHelper, c47374Mh5);
    }
}
