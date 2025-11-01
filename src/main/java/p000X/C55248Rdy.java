package p000X;

import android.content.Context;
import com.facebook.fbwebrtc.GenericDataMessage;
import com.facebook.fbwebrtc.multiway.ClientMediaStatus;
import com.facebook.fbwebrtc.multiway.ClientTrackInfo;
import com.facebook.fbwebrtc.multiway.DataHeader;
import com.facebook.fbwebrtc.multiway.DataMessageBody;
import com.facebook.fbwebrtc.multiway.E2eeEnforcement;
import com.facebook.fbwebrtc.multiway.EndpointSettings;
import com.facebook.fbwebrtc.multiway.JoinRequest;
import com.facebook.fbwebrtc.multiway.SessionDescription;
import com.facebook.fbwebrtc.multiway.State;
import com.facebook.fbwebrtc.multiway.SyncPayload;
import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRsysDelegate;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.PregenerateSdpWrapper;
import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.gen.PregenerateSdpData;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.MetaAiVoiceStateProxyImpl;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quickpromotion.ondemand.OnDemandControllerManager;
import com.facebook.quickpromotion.ondemand.PushOnDemandControllerManager;
import com.facebook.rsys.call.datamessage.gen.DataMessage;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy;
import com.facebook.rsys.outgoingcallconfig.gen.StateSyncMessage;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.voiceads.gen.AdContext;
import com.facebook.rsys.voiceads.gen.VoiceAdsUtils;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.systrace.SystraceMessage;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rdy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55248Rdy extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f3241$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final String A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55248Rdy(TFD tfd, CUs cUs, C23900BQd c23900BQd, MetaAiRsysSdk metaAiRsysSdk, MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, MetaAiVoiceStateProxyImpl metaAiVoiceStateProxyImpl, String str, List list, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f3241$t = 3;
        this.A07 = metaAiRsysSdk;
        this.A05 = c23900BQd;
        this.A03 = list;
        this.A04 = cUs;
        this.A02 = tfd;
        this.A08 = str;
        this.A01 = metaAiVoiceStateProxyImpl;
        this.A06 = metaAiRsysSdkRealTimeSession;
    }

    public static void A00(Object[] objArr, int i, int i2) {
        objArr[i] = PxH.A00(objArr[i]);
        objArr[i2] = PxH.A00(objArr[i2]);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C55248Rdy c55248Rdy;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        String str;
        int i;
        switch (this.f3241$t) {
            case 0:
                c55248Rdy = new C55248Rdy(this.A04, this.A05, this.A03, this.A06, this.A07, this.A02, this.A08, interfaceC09350Kg, 0);
                c55248Rdy.A01 = obj;
                return c55248Rdy;
            case 1:
                obj2 = this.A02;
                obj3 = this.A07;
                obj4 = this.A04;
                obj5 = this.A05;
                obj6 = this.A06;
                obj7 = this.A03;
                str = this.A08;
                i = 1;
                c55248Rdy = new C55248Rdy(obj4, obj5, obj7, obj6, obj3, obj2, str, interfaceC09350Kg, i);
                c55248Rdy.A01 = obj;
                return c55248Rdy;
            case 2:
                obj2 = this.A02;
                obj3 = this.A07;
                obj4 = this.A04;
                obj5 = this.A05;
                obj6 = this.A06;
                obj7 = this.A03;
                str = this.A08;
                i = 2;
                c55248Rdy = new C55248Rdy(obj4, obj5, obj7, obj6, obj3, obj2, str, interfaceC09350Kg, i);
                c55248Rdy.A01 = obj;
                return c55248Rdy;
            default:
                MetaAiRsysSdk metaAiRsysSdk = (MetaAiRsysSdk) this.A07;
                C23900BQd c23900BQd = (C23900BQd) this.A05;
                List list = (List) this.A03;
                CUs cUs = (CUs) this.A04;
                TFD tfd = (TFD) this.A02;
                String str2 = this.A08;
                return new C55248Rdy(tfd, cUs, c23900BQd, metaAiRsysSdk, (MetaAiRsysSdkRealTimeSession) this.A06, (MetaAiVoiceStateProxyImpl) this.A01, str2, list, interfaceC09350Kg);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C55248Rdy) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object c0ak;
        QuickPromotionDefinition quickPromotionDefinition;
        Object c0ak2;
        C191228zL c191228zL;
        AdContext adContext;
        StateSyncMessage stateSyncMessageCreateInitialStateSyncMessage;
        Object objAAi = obj;
        int i = this.f3241$t;
        C0AY c0ay = C0AY.A02;
        switch (i) {
            case 0:
                if (this.A00 != 0) {
                    C0AX.A01(objAAi);
                } else {
                    C0AX.A01(objAAi);
                    C122715q4 c122715q4A01 = AbstractC42681u7.A01(C0RG.A00, C0AR.A00, new C22458Aly(this.A02, this.A07, null, 43), (C4D0) this.A01);
                    this.A00 = 1;
                    objAAi = c122715q4A01.AAi(this);
                    if (objAAi == c0ay) {
                        return c0ay;
                    }
                }
                Number number = (Number) objAAi;
                if (number != null) {
                    long jLongValue = number.longValue();
                    GJH gjh = (GJH) this.A04;
                    MailboxNullable mailboxNullable = new MailboxNullable(C24750yX.A07(new Long(jLongValue)));
                    Message message = (Message) this.A05;
                    String str = this.A08;
                    HNB hnb = (HNB) this.A03;
                    InterfaceC113135Si interfaceC113135Si = (InterfaceC113135Si) this.A06;
                    C18O.A1L(message, 1, hnb);
                    gjh.A0D.execute(new RunnableC36117HFh(interfaceC113135Si, message, hnb, gjh, null, mailboxNullable, null, null, str));
                }
                return C0Es.A00;
            case 1:
                try {
                    if (this.A00 != 0) {
                        C0AX.A01(objAAi);
                    } else {
                        C0AX.A01(objAAi);
                        OnDemandControllerManager onDemandControllerManager = (OnDemandControllerManager) this.A07;
                        EnumC46596MHe enumC46596MHe = (EnumC46596MHe) this.A04;
                        InterstitialTrigger interstitialTrigger = (InterstitialTrigger) this.A05;
                        InterfaceC50847OfJ interfaceC50847OfJ = (InterfaceC50847OfJ) this.A06;
                        C4D0 c4d0 = (C4D0) this.A03;
                        String str2 = this.A08;
                        this.A00 = 1;
                        objAAi = onDemandControllerManager.A01(interstitialTrigger, interfaceC50847OfJ, enumC46596MHe, str2, this, c4d0);
                        if (objAAi == c0ay) {
                            return c0ay;
                        }
                    }
                    c0ak = (QuickPromotionDefinition) objAAi;
                } catch (Throwable th) {
                    c0ak = new C0AK(th);
                }
                OnDemandControllerManager onDemandControllerManager2 = (OnDemandControllerManager) this.A07;
                Throwable thA00 = C0AW.A00(c0ak);
                if (thA00 != null) {
                    C273418w.A06(onDemandControllerManager2.A02).softReport("OnDemandControllerManager", "Error in chooseBestPromotion", thA00);
                }
                if (c0ak instanceof C0AK) {
                    c0ak = null;
                }
                quickPromotionDefinition = (QuickPromotionDefinition) c0ak;
                break;
            case 2:
                try {
                    if (this.A00 != 0) {
                        C0AX.A01(objAAi);
                    } else {
                        C0AX.A01(objAAi);
                        PushOnDemandControllerManager pushOnDemandControllerManager = (PushOnDemandControllerManager) this.A07;
                        EnumC46596MHe enumC46596MHe2 = (EnumC46596MHe) this.A04;
                        InterstitialTrigger interstitialTrigger2 = (InterstitialTrigger) this.A05;
                        InterfaceC50847OfJ interfaceC50847OfJ2 = (InterfaceC50847OfJ) this.A06;
                        C4D0 c4d02 = (C4D0) this.A03;
                        String str3 = this.A08;
                        this.A00 = 1;
                        objAAi = pushOnDemandControllerManager.A00(interstitialTrigger2, interfaceC50847OfJ2, enumC46596MHe2, str3, this, c4d02);
                        if (objAAi == c0ay) {
                            return c0ay;
                        }
                    }
                    c0ak2 = (QuickPromotionDefinition) objAAi;
                } catch (Throwable th2) {
                    c0ak2 = new C0AK(th2);
                }
                PushOnDemandControllerManager pushOnDemandControllerManager2 = (PushOnDemandControllerManager) this.A07;
                Throwable thA002 = C0AW.A00(c0ak2);
                if (thA002 != null) {
                    C273418w.A06(pushOnDemandControllerManager2.A02).softReport("PushOnDemandControllerManager", "Error in chooseBestPromotion", thA002);
                }
                if (c0ak2 instanceof C0AK) {
                    c0ak2 = null;
                }
                quickPromotionDefinition = (QuickPromotionDefinition) c0ak2;
                break;
            default:
                try {
                    if (this.A00 == 0) {
                        C0AX.A01(objAAi);
                        MetaAiRsysSdk metaAiRsysSdk = (MetaAiRsysSdk) this.A07;
                        MessengerMetaAiRsysDelegate messengerMetaAiRsysDelegate = metaAiRsysSdk.A01;
                        long jA0B = C18N.A0B(C1CO.A08(), 36605289004408385L);
                        if (((C8Qg) C273418w.A0D(messengerMetaAiRsysDelegate.A04)).A03.AmN() != C0RG.A0C) {
                            boolean z = jA0B == 1;
                            SKZ skz = null;
                            if (z) {
                                PregenerateSdpWrapper pregenerateSdpWrapper = (PregenerateSdpWrapper) metaAiRsysSdk.A09.invoke(new Long(Long.parseLong(metaAiRsysSdk.A04)));
                                C23900BQd c23900BQd = (C23900BQd) this.A05;
                                String str4 = c23900BQd.A05;
                                if (str4 != null) {
                                    String str5 = c23900BQd.A06;
                                    String str6 = c23900BQd.A07;
                                    List list = c23900BQd.A0B;
                                    ArrayList arrayListA0v = AnonymousClass001.A0v(list != null ? AnonymousClass001.A0v(list) : C17700kr.A00);
                                    List list2 = c23900BQd.A0C;
                                    adContext = new AdContext(str4, str5, str6, arrayListA0v, AnonymousClass001.A0v(list2 != null ? AnonymousClass001.A0v(list2) : C17700kr.A00));
                                } else {
                                    adContext = null;
                                }
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                if (adContext != null) {
                                    try {
                                        stateSyncMessageCreateInitialStateSyncMessage = VoiceAdsUtils.CProxy.createInitialStateSyncMessage(adContext, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, null);
                                    } catch (Exception e) {
                                        C78333kU.A00.A05("MetaAiRsysSdk", AbstractC10760Rg.A1C("Error creating StateSyncMessage: ", e), e);
                                        stateSyncMessageCreateInitialStateSyncMessage = null;
                                    }
                                    if (stateSyncMessageCreateInitialStateSyncMessage != null) {
                                        arrayListA0t.add(stateSyncMessageCreateInitialStateSyncMessage);
                                    }
                                }
                                Context contextA08 = AbstractC22353AkE.A08(c23900BQd.A01);
                                long j = c23900BQd.A00;
                                BR2 br2A00 = messengerMetaAiRsysDelegate.A00();
                                List<DataMessage> list3 = (List) this.A03;
                                C52381PmJ c52381PmJ = (C52381PmJ) metaAiRsysSdk.A08.invoke(contextA08);
                                MetricIdentifiers metricIdentifiers = new MetricIdentifiers(null, null, null, null, null);
                                PregenerateSdpData data = pregenerateSdpWrapper.A00.getData();
                                String strValueOf = String.valueOf(j);
                                int i2 = (int) br2A00.A00;
                                if (list3 == null) {
                                    list3 = C17700kr.A00;
                                }
                                C24750yX.A0G(data, 0);
                                Object[] objArr = new Object[25];
                                objArr[1] = "";
                                Object obj2 = data.transactionId;
                                if (obj2 == null) {
                                    obj2 = HyperThriftBase.A02;
                                }
                                objArr[2] = obj2;
                                Object obj3 = data.signalingId;
                                if (obj3 == null) {
                                    obj3 = HyperThriftBase.A02;
                                }
                                objArr[8] = obj3;
                                objArr[12] = 15;
                                Object objA00 = C1F0.A00(new Object[]{4001, 4002});
                                if (objA00 == null) {
                                    objA00 = HyperThriftBase.A02;
                                }
                                objArr[21] = objA00;
                                objArr[0] = 0;
                                objArr[3] = (short) 0;
                                Object[] objArrA00 = HyperThriftBase.Builder.A00(objArr);
                                A00(objArrA00, 6, 21);
                                String strA00 = AbstractC56223RyW.A00(9);
                                Object[] objArr2 = new Object[3];
                                Object obj4 = data.sdpString;
                                if (obj4 == null) {
                                    obj4 = HyperThriftBase.A02;
                                }
                                objArr2[0] = obj4;
                                Object[] objArrA002 = HyperThriftBase.Builder.A00(objArr2);
                                SessionDescription sessionDescription = new SessionDescription();
                                sessionDescription.A02("com.facebook.fbwebrtc.multiway.SessionDescription", objArrA002);
                                Set setA07 = AbstractC23750vr.A07(3, 4, 5, 7, 8, 10, 11, 13, 14, 15, 16, 17, 18);
                                Object[] objArrA003 = HyperThriftBase.Builder.A00(new Object[]{0});
                                EndpointSettings endpointSettings = new EndpointSettings();
                                endpointSettings.A02("com.facebook.fbwebrtc.multiway.EndpointSettings", objArrA003);
                                Object[] objArr3 = new Object[4];
                                objArr3[0] = 0;
                                objArr3[1] = false;
                                Object[] objArrA004 = HyperThriftBase.Builder.A00(objArr3);
                                E2eeEnforcement e2eeEnforcement = new E2eeEnforcement();
                                e2eeEnforcement.A02("com.facebook.fbwebrtc.multiway.E2eeEnforcement", objArrA004);
                                HashMap mapA0w = AnonymousClass001.A0w();
                                String str7 = data.audioTrack;
                                Object[] objArr4 = new Object[9];
                                objArr4[0] = true;
                                objArr4[4] = 0;
                                objArr4[5] = 0;
                                Object[] objArrA005 = HyperThriftBase.Builder.A00(objArr4);
                                ClientTrackInfo clientTrackInfo = new ClientTrackInfo();
                                clientTrackInfo.A02("com.facebook.fbwebrtc.multiway.ClientTrackInfo", objArrA005);
                                mapA0w.put(str7, clientTrackInfo);
                                String str8 = data.videoTrack;
                                Object[] objArr5 = new Object[9];
                                objArr5[0] = false;
                                objArr5[4] = 1;
                                objArr5[5] = 0;
                                Object[] objArrA006 = HyperThriftBase.Builder.A00(objArr5);
                                ClientTrackInfo clientTrackInfo2 = new ClientTrackInfo();
                                clientTrackInfo2.A02("com.facebook.fbwebrtc.multiway.ClientTrackInfo", objArrA006);
                                mapA0w.put(str8, clientTrackInfo2);
                                Object[] objArrA007 = HyperThriftBase.Builder.A00(new Object[]{mapA0w});
                                ClientMediaStatus clientMediaStatus = new ClientMediaStatus();
                                clientMediaStatus.A02("com.facebook.fbwebrtc.multiway.ClientMediaStatus", objArrA007);
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                Object[] objArr6 = new Object[7];
                                objArr6[1] = "";
                                Object[] objArrA008 = HyperThriftBase.Builder.A00(objArr6);
                                A00(objArrA008, 2, 4);
                                DataHeader dataHeader = new DataHeader();
                                dataHeader.A02("com.facebook.fbwebrtc.multiway.DataHeader", objArrA008);
                                Object[] objArr7 = new Object[3];
                                objArr7[0] = AbstractC93724aA.A00(1266);
                                Charset charset = AnonymousClass062.A05;
                                byte[] bytes = "{\"calling_tags\":0,\"is_meta_ai_call\":true}".getBytes(charset);
                                C24750yX.A0C(bytes);
                                objArr7[1] = bytes;
                                Object[] objArrA009 = HyperThriftBase.Builder.A00(objArr7);
                                GenericDataMessage genericDataMessage = new GenericDataMessage();
                                genericDataMessage.A02("com.facebook.fbwebrtc.GenericDataMessage", objArrA009);
                                Object[] objArr8 = new Object[9];
                                objArr8[0] = genericDataMessage;
                                Object[] objArrA0010 = HyperThriftBase.Builder.A00(objArr8);
                                DataMessageBody dataMessageBody = new DataMessageBody();
                                dataMessageBody.A02("com.facebook.fbwebrtc.multiway.DataMessageBody", objArrA0010);
                                Object[] objArr9 = new Object[3];
                                objArr9[0] = dataHeader;
                                objArr9[2] = dataMessageBody;
                                Object[] objArrA0011 = HyperThriftBase.Builder.A00(objArr9);
                                com.facebook.fbwebrtc.multiway.DataMessage dataMessage = new com.facebook.fbwebrtc.multiway.DataMessage();
                                dataMessage.A02("com.facebook.fbwebrtc.multiway.DataMessage", objArrA0011);
                                arrayListA0t2.add(dataMessage);
                                for (DataMessage dataMessage2 : list3) {
                                    Object[] objArr10 = new Object[9];
                                    Object[] objArr11 = new Object[3];
                                    Object obj5 = dataMessage2.topic;
                                    if (obj5 == null) {
                                        obj5 = HyperThriftBase.A02;
                                    }
                                    objArr11[0] = obj5;
                                    Object obj6 = dataMessage2.payload;
                                    if (obj6 == null) {
                                        obj6 = HyperThriftBase.A02;
                                    }
                                    objArr11[1] = obj6;
                                    Object[] objArrA0012 = HyperThriftBase.Builder.A00(objArr11);
                                    GenericDataMessage genericDataMessage2 = new GenericDataMessage();
                                    genericDataMessage2.A02("com.facebook.fbwebrtc.GenericDataMessage", objArrA0012);
                                    objArr10[0] = genericDataMessage2;
                                    Object[] objArrA0013 = HyperThriftBase.Builder.A00(objArr10);
                                    DataMessageBody dataMessageBody2 = new DataMessageBody();
                                    dataMessageBody2.A02("com.facebook.fbwebrtc.multiway.DataMessageBody", objArrA0013);
                                    Object[] objArr12 = new Object[3];
                                    Object[] objArr13 = new Object[7];
                                    Object obj7 = dataMessage2.topic;
                                    if (obj7 == null) {
                                        obj7 = HyperThriftBase.A02;
                                    }
                                    objArr13[1] = obj7;
                                    Object[] objArrA0014 = HyperThriftBase.Builder.A00(objArr13);
                                    A00(objArrA0014, 2, 4);
                                    DataHeader dataHeader2 = new DataHeader();
                                    dataHeader2.A02("com.facebook.fbwebrtc.multiway.DataHeader", objArrA0014);
                                    objArr12[0] = dataHeader2;
                                    objArr12[2] = dataMessageBody2;
                                    Object[] objArrA0015 = HyperThriftBase.Builder.A00(objArr12);
                                    com.facebook.fbwebrtc.multiway.DataMessage dataMessage3 = new com.facebook.fbwebrtc.multiway.DataMessage();
                                    dataMessage3.A02("com.facebook.fbwebrtc.multiway.DataMessage", objArrA0015);
                                    arrayListA0t2.add(dataMessage3);
                                }
                                byte[] bytes2 = "".getBytes(charset);
                                C24750yX.A0C(bytes2);
                                Object[] objArrA0016 = HyperThriftBase.Builder.A00(new Object[]{1, bytes2});
                                State state = new State();
                                state.A02("com.facebook.fbwebrtc.multiway.State", objArrA0016);
                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                HashMap mapA0w3 = AnonymousClass001.A0w();
                                mapA0w3.put(1, state);
                                Iterator it = arrayListA0t.iterator();
                                while (it.hasNext()) {
                                    StateSyncMessage stateSyncMessage = (StateSyncMessage) it.next();
                                    String str9 = stateSyncMessage.topic;
                                    C24750yX.A0B(str9);
                                    if (!str9.equals("conversation_bot")) {
                                        throw C18O.A0S("Invalid topic: ", str9, ". Currently, Only 'conversation_bot' is supported in pregenSdp.");
                                    }
                                    Object obj8 = stateSyncMessage.data;
                                    if (obj8 == null) {
                                        obj8 = HyperThriftBase.A02;
                                    }
                                    Object[] objArrA0017 = HyperThriftBase.Builder.A00(new Object[]{1, obj8});
                                    State state2 = new State();
                                    state2.A02("com.facebook.fbwebrtc.multiway.State", objArrA0017);
                                    mapA0w3.put(72, state2);
                                }
                                Object[] objArrA0018 = HyperThriftBase.Builder.A00(new Object[]{mapA0w2, mapA0w3});
                                SyncPayload syncPayload = new SyncPayload();
                                syncPayload.A02("com.facebook.fbwebrtc.multiway.SyncPayload", objArrA0018);
                                Object[] objArr14 = new Object[21];
                                Object objValueOf = Integer.valueOf(i2);
                                if (objValueOf == null) {
                                    objValueOf = HyperThriftBase.A02;
                                }
                                objArr14[20] = objValueOf;
                                objArr14[14] = e2eeEnforcement;
                                objArr14[0] = sessionDescription;
                                objArr14[1] = setA07;
                                byte[] bytes3 = "".getBytes(charset);
                                C24750yX.A0C(bytes3);
                                objArr14[4] = bytes3;
                                Object objA002 = C1F0.A00(new Object[]{strValueOf});
                                if (objA002 == null) {
                                    objA002 = HyperThriftBase.A02;
                                }
                                objArr14[2] = objA002;
                                objArr14[19] = AbstractC23750vr.A07(1, 2, 5);
                                objArr14[16] = 1;
                                objArr14[17] = endpointSettings;
                                objArr14[10] = clientMediaStatus;
                                objArr14[12] = syncPayload;
                                objArr14[6] = arrayListA0t2;
                                Object[] objArrA0019 = HyperThriftBase.Builder.A00(objArr14);
                                A00(objArrA0019, 1, 2);
                                objArrA0019[6] = PxH.A00(objArrA0019[6]);
                                A00(objArrA0019, 13, 19);
                                JoinRequest joinRequest = new JoinRequest();
                                joinRequest.A02("com.facebook.fbwebrtc.multiway.JoinRequest", objArrA0019);
                                Object[] objArr15 = new Object[30];
                                objArr15[0] = joinRequest;
                                Object[] objArrA0020 = HyperThriftBase.Builder.A00(objArr15);
                                String strA002 = AbstractC56223RyW.A00(33);
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                C58952lF c58952lF = new C58952lF();
                                C58972lH c58972lH = new C58972lH();
                                c58972lH.A00 = null;
                                c58972lH.A01 = byteArrayOutputStream;
                                AbstractC30253EFc abstractC30253EFcB82 = c58952lF.B82(c58972lH);
                                C51280OpE c51280OpE = c52381PmJ.A00.A00;
                                TRm tRm = new TRm();
                                tRm.A00 = c51280OpE;
                                tRm.A01 = abstractC30253EFcB82;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                String strA003 = AbstractC76793hO.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                                InterfaceC24810yd interfaceC24810yd = SystraceMessage.A00;
                                SystraceMessage.A00(interfaceC24810yd, strA003, 4L).A01(strA00, "type");
                                try {
                                    C56344S1w c56344S1wA00 = tRm.A00.A00(strA00);
                                    AbstractC30253EFc abstractC30253EFc = tRm.A01;
                                    abstractC30253EFc.A0r();
                                    C56345S1y[] c56345S1yArr = c56344S1wA00.A02;
                                    int length = c56345S1yArr.length;
                                    for (int i3 = 0; i3 < length; i3++) {
                                        C56345S1y c56345S1y = c56345S1yArr[i3];
                                        Object obj9 = objArrA00[i3];
                                        if (obj9 != null && obj9 != HyperThriftBase.A02) {
                                            TRm.A01(tRm, c56345S1y, obj9);
                                        }
                                    }
                                    abstractC30253EFc.A0q();
                                    abstractC30253EFc.A0s();
                                    AbstractC56339S1j.A00();
                                    TRm tRm2 = new TRm();
                                    tRm2.A00 = c51280OpE;
                                    tRm2.A01 = abstractC30253EFcB82;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    SystraceMessage.A00(interfaceC24810yd, strA003, 4L).A01(strA002, "type");
                                    C56344S1w c56344S1wA002 = tRm2.A00.A00(strA002);
                                    AbstractC30253EFc abstractC30253EFc2 = tRm2.A01;
                                    abstractC30253EFc2.A0r();
                                    C56345S1y[] c56345S1yArr2 = c56344S1wA002.A02;
                                    int length2 = c56345S1yArr2.length;
                                    for (int i4 = 0; i4 < length2; i4++) {
                                        C56345S1y c56345S1y2 = c56345S1yArr2[i4];
                                        Object obj10 = objArrA0020[i4];
                                        if (obj10 != null && obj10 != HyperThriftBase.A02) {
                                            TRm.A01(tRm2, c56345S1y2, obj10);
                                        }
                                    }
                                    abstractC30253EFc2.A0q();
                                    abstractC30253EFc2.A0s();
                                    AbstractC56339S1j.A00();
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    C24750yX.A0C(byteArray);
                                    SignalingMessage signalingMessage = new SignalingMessage(0, 26, metricIdentifiers, byteArray, null, null, false, false, 0);
                                    C8RC c8rc = (C8RC) AbstractC29061Hl.A06(messengerMetaAiRsysDelegate.A01, 66394);
                                    c8rc.sendSignalingMessage(signalingMessage, new P4N(), null, 1);
                                    synchronized (c8rc.A05) {
                                        try {
                                            C8SE c8se = c8rc.A00;
                                            if (c8se == null) {
                                                c8rc.A01 = true;
                                            } else {
                                                synchronized (c8se) {
                                                    c8se.A00 = true;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    c191228zL = new C191228zL(pregenerateSdpWrapper, 15);
                                } catch (Throwable th4) {
                                    AbstractC56339S1j.A00();
                                    throw th4;
                                }
                            } else {
                                c191228zL = null;
                            }
                            C23900BQd c23900BQd2 = (C23900BQd) this.A05;
                            String strValueOf2 = String.valueOf(c23900BQd2.A00);
                            String str10 = c23900BQd2.A0A;
                            C177288Ry c177288Ry = new C177288Ry();
                            int[] iArr = c177288Ry.A00;
                            iArr[3318] = 1;
                            iArr[4733] = 1;
                            iArr[3319] = 2;
                            iArr[4463] = 1;
                            iArr[3511] = 1;
                            iArr[1928] = 0;
                            iArr[4359] = 20;
                            iArr[2927] = 20;
                            iArr[2337] = 20;
                            iArr[1543] = 20;
                            iArr[2920] = 20;
                            iArr[2960] = 20;
                            iArr[1529] = 20;
                            iArr[3139] = 20;
                            iArr[4419] = 1;
                            iArr[4420] = 1;
                            iArr[778] = 1;
                            iArr[4695] = 1;
                            iArr[4824] = 1;
                            iArr[4725] = 1;
                            iArr[4887] = 1;
                            iArr[4784] = 0;
                            iArr[1112] = 0;
                            String str11 = c23900BQd2.A05;
                            String str12 = c23900BQd2.A06;
                            String str13 = c23900BQd2.A07;
                            List list4 = c23900BQd2.A0B;
                            List list5 = c23900BQd2.A0C;
                            BRT brt = c23900BQd2.A03;
                            String str14 = brt != null ? brt.A05 : null;
                            CUs cUs = (CUs) this.A04;
                            boolean z2 = cUs.A03;
                            boolean z3 = cUs.A04;
                            TFD tfd = (TFD) this.A02;
                            if (tfd != null) {
                                skz = new SKZ();
                                skz.A00 = tfd;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            String str15 = this.A08;
                            MetaAiVoiceStateProxy metaAiVoiceStateProxy = (MetaAiVoiceStateProxy) this.A01;
                            C191228zL c191228zL2 = new C191228zL(metaAiRsysSdk, 16);
                            C22428AlS c22428AlS = new C22428AlS(16, cUs, c23900BQd2, this.A06, metaAiRsysSdk);
                            List list6 = (List) this.A03;
                            AbstractC93764aE.A0k(1, str15, str10, metaAiVoiceStateProxy);
                            P10 p10 = new P10();
                            p10.A07 = str15;
                            p10.A08 = strValueOf2;
                            p10.A09 = str10;
                            p10.A01 = metaAiVoiceStateProxy;
                            p10.A0D = c191228zL2;
                            p10.A02 = c177288Ry;
                            p10.A03 = str11;
                            p10.A04 = str12;
                            p10.A06 = str13;
                            p10.A05 = str14;
                            p10.A0A = list4;
                            p10.A0C = list5;
                            p10.A0F = c22428AlS;
                            p10.A0H = z2;
                            p10.A0G = z3;
                            p10.A0E = c191228zL;
                            p10.A0B = list6;
                            p10.A00 = skz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A00 = 1;
                            objAAi = messengerMetaAiRsysDelegate.A01(p10, this);
                            if (objAAi == c0ay) {
                                return c0ay;
                            }
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objAAi);
                    if (objAAi == null) {
                        String str16 = this.A08;
                        String strA004 = AbstractC22351AkC.A00(745);
                        C24750yX.A0G(str16, 0);
                        ConnectFunnel.CProxy.fail(str16, strA004, "call == null");
                    }
                    return C0Es.A00;
                } catch (CancellationException e2) {
                    C78333kU c78333kU = C78333kU.A00;
                    c78333kU.A03("MetaAiRsysSdk", "Scope cancelled before session ready");
                    C27600CyN c27600CyN = ((MetaAiRsysSdkRealTimeSession) this.A06).A04;
                    String str17 = c27600CyN.A04;
                    String str18 = this.A08;
                    if (C24750yX.areEqual(str17, str18)) {
                        c78333kU.A03("MetaAiRsysSdk", "Session UI closed before StartSessionResult available, ending session.");
                        c27600CyN.A02(AbstractC22351AkC.A00(460));
                        throw e2;
                    }
                    MetaAiRsysSdk metaAiRsysSdk2 = (MetaAiRsysSdk) this.A07;
                    synchronized (metaAiRsysSdk2) {
                        metaAiRsysSdk2.A05.add(str18);
                        throw e2;
                    }
                }
        }
        ((InterfaceC55701Rn2) this.A02).BuM(quickPromotionDefinition);
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55248Rdy(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f3241$t = i;
        this.A04 = obj;
        this.A05 = obj2;
        this.A08 = str;
        this.A03 = obj3;
        this.A06 = obj4;
        this.A07 = obj5;
        this.A02 = obj6;
    }
}
