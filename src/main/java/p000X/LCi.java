package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.webrtc.lite.SignalMessageProcessingInfo;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes9.dex */
public final class LCi {
    public static final Set A0K = Collections.unmodifiableSet(C18N.A0y(AbstractC16250gj.A1H(EnumC125695vq.MQTT, EnumC125695vq.GCM, EnumC125695vq.FBNS_LITE, EnumC125695vq.IRIS, EnumC125695vq.REQUEST_STREAM, EnumC125695vq.CHAT_D)));
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public InterfaceC22341Ak2 A0E;
    public C125145uo A0F;
    public String A0G;
    public C0K4 A0H;
    public C0K4 A0I;
    public String A0J;

    public static final void A00(LCi lCi, EnumC125695vq enumC125695vq, Long l, byte[] bArr, long j) {
        boolean zIsOffer;
        int i;
        String strName;
        SignalMessageProcessingInfo signalMessageProcessingInfo;
        String str;
        C02M.A05("RtcSignalingLauncherImpl.onMultiwayMessageInternal", -506113689);
        try {
            boolean zContains = A0K.contains(enumC125695vq);
            if (C273418w.A0K(lCi.A04)) {
                if (C18P.A1Z(lCi.A0I)) {
                    zIsOffer = false;
                } else {
                    C44919LCl c44919LCl = (C44919LCl) C273418w.A0D(lCi.A09);
                    C24750yX.A0G(enumC125695vq, 1);
                    C44919LCl c44919LCl2 = C44919LCl.$redex_init_class;
                    ((C5v7) C273418w.A0D(c44919LCl.A06)).A0D(l, "siglite_is_offer");
                    zIsOffer = c44919LCl.A0C.isOffer(new SignalingMessage(0, AbstractC44916LCg.A00(enumC125695vq), new MetricIdentifiers(null, null, null, null, null), bArr, null, null, false, false, 0));
                    ((C5v7) C273418w.A0D(c44919LCl.A06)).A0C(l, "siglite_is_offer");
                    if (l != null) {
                        C5v7.A00((C5v7) C273418w.A0D(c44919LCl.A06)).markerAnnotate(538655551, (int) (l.longValue() & KeyPairVersion.UINT32MAX), "siglite_is_offer", zIsOffer);
                    }
                    if (zIsOffer && C18N.A1X(AbstractC93744aC.A0L(c44919LCl.A04), 36321121084392739L)) {
                        c44919LCl.A0A.A04.triggerEarlyConnection(true);
                    }
                }
                if (zIsOffer) {
                    ((C125785w0) C273418w.A0D(lCi.A08)).A01(EnumC78313kS.A1f, null, l, null, C05A.A0D(AbstractC22356AkH.A1b("message_type", "RING", C18N.A17("message_source", enumC125695vq.name()))));
                    C205959pq c205959pq = (C205959pq) C273418w.A0D(lCi.A03);
                    if (C18N.A1X(C1CO.A0B(lCi.A00, 0), 36323406006210758L)) {
                        ((C29321Iv) C273418w.A0D(c205959pq.A00)).A04(144192964);
                    }
                }
                if (!C18P.A1Z(lCi.A0I)) {
                    C44919LCl c44919LCl3 = (C44919LCl) C273418w.A0D(lCi.A09);
                    synchronized (c44919LCl3) {
                        try {
                            C24750yX.A0G(enumC125695vq, 1);
                            C78353kW c78353kW = C78343kV.A03;
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("sigLite processing message from ");
                            strName = enumC125695vq.name();
                            sbA0k.append(strName);
                            c78353kW.A05("RtcSignalingLiteWrapper", AnonymousClass001.A0Z(l, " with flowId ", sbA0k), new Object[0]);
                            signalMessageProcessingInfo = null;
                            if (C273418w.A0K(c44919LCl3.A03)) {
                                ((C5v7) C273418w.A0D(c44919LCl3.A06)).A0D(l, "siglite_process_msg_multiway");
                                MetricIdentifiers metricIdentifiersA00 = C44919LCl.A00(c44919LCl3, l);
                                if (zIsOffer) {
                                    C5v7 c5v7 = (C5v7) C273418w.A0D(c44919LCl3.A06);
                                    if (l != null) {
                                        int iLongValue = (int) l.longValue();
                                        C5v7.A00(c5v7).markerStart(538654622, iLongValue, false);
                                        C5v7.A00(c5v7).markerAnnotate(538654622, iLongValue, UserFlowLoggerImpl.SOURCE_ANNOTATION, "siglite");
                                        C5v7.A00(c5v7).markerAnnotate(538654622, iLongValue, "message_type", metricIdentifiersA00.messageType);
                                        C5v7.A00(c5v7).markerAnnotate(538654622, iLongValue, "transaction_id", metricIdentifiersA00.transactionId);
                                        C5v7.A00(c5v7).markerAnnotate(538654622, iLongValue, "shared_call_id", metricIdentifiersA00.sharedCallId);
                                        AbstractC165637oT.A12(C18P.A0H());
                                        C5v7.A02(c5v7, iLongValue);
                                    }
                                }
                                SignalMessageProcessingInfo signalMessageProcessingInfoProcessMessage = c44919LCl3.A0C.processMessage(new SignalingMessage(0, AbstractC44916LCg.A00(enumC125695vq), metricIdentifiersA00, bArr, null, null, false, false, 0), new C44918LCk(c44919LCl3, enumC125695vq, l, bArr, 0));
                                ((C5v7) C273418w.A0D(c44919LCl3.A06)).A0C(l, "siglite_process_msg_multiway");
                                if (signalMessageProcessingInfoProcessMessage.status == 3) {
                                    if (zIsOffer) {
                                        C5v7 c5v72 = (C5v7) C273418w.A0D(c44919LCl3.A06);
                                        if (l != null) {
                                            C5v7.A00(c5v72).markerEnd(538654622, (int) l.longValue(), (short) 216);
                                            ((C5v7) C273418w.A0D(c44919LCl3.A06)).A04(l.longValue(), "siglite_invalid_message");
                                        }
                                        c78353kW.A08("RtcSignalingLiteWrapper", "Dropping incoming multiway message: invalid message", new Object[0]);
                                    } else {
                                        if (l != null) {
                                            ((C5v7) C273418w.A0D(c44919LCl3.A06)).A04(l.longValue(), "siglite_invalid_message");
                                        }
                                        c78353kW.A08("RtcSignalingLiteWrapper", "Dropping incoming multiway message: invalid message", new Object[0]);
                                    }
                                }
                                if (signalMessageProcessingInfoProcessMessage.status != 3) {
                                    signalMessageProcessingInfo = signalMessageProcessingInfoProcessMessage;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    C1WD c1wd = (C1WD) C273418w.A0D(lCi.A0A);
                    AbstractC22375Akb.A01(c1wd, new C22408Al8(8, signalMessageProcessingInfo != null ? Integer.valueOf(signalMessageProcessingInfo.status) : null, c1wd));
                    if (zIsOffer && signalMessageProcessingInfo != null && (str = signalMessageProcessingInfo.serverInfoData) != null) {
                        ((C191158zE) C273418w.A0D(lCi.A02)).A07(str, AbstractC76793hO.A00(171), 4, true);
                        ((C191158zE) C273418w.A0D(lCi.A02)).A06(str, 16, false);
                        A02(lCi, str, null);
                        if (l != null) {
                            C186958qt c186958qt = (C186958qt) C273418w.A0D(lCi.A01);
                            long jLongValue = l.longValue();
                            C24750yX.A0G(strName, 2);
                            int i2 = (int) (jLongValue & KeyPairVersion.UINT32MAX);
                            if (!C186958qt.A09(c186958qt, Integer.valueOf(i2), 16260658)) {
                                C186958qt.A00(c186958qt).markerStart(16260658, i2, false);
                            }
                            C186958qt.A00(c186958qt).markerPoint(16260658, i2, "alert_ack_notification");
                            C186958qt.A00(c186958qt).markerAnnotate(16260658, i2, C18M.A00(205), ((C1GO) C273418w.A0D(c186958qt.A04)).A0I());
                            C186958qt.A00(c186958qt).markerAnnotate(16260658, i2, "notification_source", strName);
                            C186958qt.A00(c186958qt).markerAnnotate(16260658, i2, AbstractC93724aA.A00(87), ((StartupStateMachine) C273418w.A0D(c186958qt.A0A)).A00() == 3);
                            C186958qt.A00(c186958qt).markerAnnotate(16260658, i2, C18M.A00(55), str);
                        }
                        ((C125785w0) C273418w.A0D(lCi.A08)).A01(EnumC78313kS.A1d, null, l, signalMessageProcessingInfo.serverInfoData, C05A.A0D(AbstractC22356AkH.A1b("message_type", "RING", C18N.A17("message_source", strName))));
                    }
                }
                C78343kV.A03.A05("RtcSignalingLauncherImpl", "Disabled Siglite: %b", (Boolean) lCi.A0I.getValue());
                C44917LCh c44917LCh = new C44917LCh(lCi, enumC125695vq, l, bArr, j, zIsOffer, zContains);
                C02M.A05("RtcSignalingLauncherImpl.initEngine", 124948649);
                try {
                    ((C8Qg) C273418w.A0D(lCi.A06)).A00(lCi.A00, c44917LCh);
                    C02M.A00(-97575038);
                    i = -927554940;
                } catch (Throwable th2) {
                    C02M.A00(544788863);
                    throw th2;
                }
            } else {
                if (zContains && l != null) {
                    A01(lCi, C0RG.A06, l);
                }
                C78343kV.A03.A05("RtcSignalingLauncherImpl", "Dropping incoming message: voip disabled", new Object[0]);
                i = 604485470;
            }
            C02M.A00(i);
        } catch (Throwable th3) {
            C02M.A00(-1686546561);
            throw th3;
        }
    }

    public static final void A01(LCi lCi, Integer num, Long l) {
        if (l != null) {
            C5v7 c5v7 = (C5v7) C273418w.A0D(lCi.A07);
            long jLongValue = l.longValue();
            c5v7.A09(num, jLongValue);
            C186958qt c186958qt = (C186958qt) C273418w.A0D(lCi.A01);
            C186958qt.A08(c186958qt, new C22481AmL(AbstractC47377Mh8.A00(num), c186958qt, 28), jLongValue);
        }
        C125785w0 c125785w0 = (C125785w0) C273418w.A0D(lCi.A08);
        EnumC78313kS enumC78313kS = EnumC78313kS.A1c;
        String strA00 = AbstractC47377Mh8.A00(num);
        c125785w0.A01(enumC78313kS, null, l, null, C18O.A0x("reason", strA00));
        AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(lCi.A0A);
        AbstractC22375Akb.A01(abstractC22375Akb, new C22410AlA(strA00, abstractC22375Akb, 13));
    }

    public static final void A02(LCi lCi, String str, String str2) {
        String str3;
        String str4;
        if (str != null && ((str4 = lCi.A0G) == null || !str4.equals(str))) {
            lCi.A0G = str;
        }
        if (str2 == null) {
            str3 = lCi.A0J;
            if (str3 == null) {
                return;
            }
        } else {
            str3 = str2;
        }
        String str5 = lCi.A0G;
        if (str5 == null) {
            lCi.A0J = str2;
            return;
        }
        C191158zE c191158zE = (C191158zE) C273418w.A0D(lCi.A02);
        Long lValueOf = Long.valueOf(C273418w.A01(lCi.A05));
        if (C191158zE.A02(c191158zE)) {
            ConnectFunnel.CProxy.markPoint(str5, 9, lValueOf);
        }
        ((C191158zE) C273418w.A0D(lCi.A02)).A05(str5, 12, str3);
        lCi.A0J = null;
    }

    public void A03(EnumC125695vq enumC125695vq, Long l, byte[] bArr, long j) {
        C24750yX.A0G(bArr, 0);
        if (A0K.contains(enumC125695vq) && l != null) {
            ((C5v7) C273418w.A0D(this.A07)).A04(l.longValue(), "onMultiwayMessage");
        }
        A00(this, enumC125695vq, l, bArr, j);
    }
}
