package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.model.PresenceItem;
import com.facebook.presence.model.PresenceList;
import com.facebook.realtime.requeststream.RequestStreamClient;
import com.facebook.realtime.requeststream.api.BaseRequestStreamClient;
import com.facebook.realtime.requeststream.streameventhandler.StreamEventHandler;
import com.facebook.realtime.requeststream.streamref.NativeStream;
import com.facebook.systrace.Systrace;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Fa */
/* loaded from: classes4.dex */
public final class C5Fa {
    public SYG A01;
    public NativeStream A02;
    public boolean A03;
    public final Context A04 = C18N.A0D();
    public final C273418w A05 = C273518x.A00(67561);
    public final C273418w A06 = C273518x.A00(83206);
    public final C273418w A07 = C273518x.A00(16635);
    public int A00 = 3;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.5Fa) */
    public static final synchronized void A00(SYG syg, C5Fa c5Fa) {
        NativeStream nativeStream;
        synchronized (c5Fa) {
            try {
                nativeStream = c5Fa.A02;
            } catch (C79233mE e) {
                C18960nH.A0H("PresenceRequestStreamManager", "[presence_bladerunner] Error amending stream and sending generic polling mode.", e);
            }
            if (nativeStream != null) {
                C59187Tjp c59187Tjp = new C59187Tjp();
                c59187Tjp.newPollingMode = syg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C56614SLp c56614SLp = new C56614SLp();
                c56614SLp.setField_ = 2;
                c56614SLp.value_ = c59187Tjp;
                nativeStream.amend(A02(c56614SLp, ""));
                c5Fa.A01 = syg;
            }
        }
    }

    public static final boolean A01(FbUserSession fbUserSession, final C1YM c1ym, SYG syg, final C5Fa c5Fa, final boolean z) {
        RequestStreamClient requestStreamClient;
        long j;
        long j2;
        BaseRequestStreamClient baseRequestStreamClient;
        synchronized (c5Fa) {
            if (c5Fa.A02 != null) {
                SYG syg2 = SYG.BuddyListPolling;
                if (syg == syg2 && c5Fa.A01 != syg) {
                    C5FW c5fw = (C5FW) C273418w.A0D(c5Fa.A05);
                    if (C273418w.A0D(c5fw.A00) == C02P.A0D && c5fw.A04) {
                        A00(syg2, c5Fa);
                        return true;
                    }
                }
            } else if (!c5Fa.A03) {
                c5Fa.A03 = true;
                Context context = c5Fa.A04;
                final C1YG c1ygA00 = C1YG.A00(context, fbUserSession);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                boolean zA1X = C18N.A1X(interfaceC90164IoA08, 36317045160488959L);
                C1YI c1yi = c1ygA00.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c1yi.A02;
                String strA00 = C18M.A00(542);
                c1ye.A05(strA00, "markRequestStreamConnectStart");
                try {
                    if (C1YI.A00(c1yi)) {
                        C18N.A1G(c1ye, "markRequestStreamConnectStart", atomicIntegerA15);
                        try {
                            try {
                                C31941Xh c31941XhA03 = AbstractC29061Hl.A03(c1yi);
                                synchronized (c31941XhA03) {
                                    C31941Xh.A01(c31941XhA03, "rs_connect_start", "rs_connect_start");
                                }
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    }
                    if (zA1X) {
                        C1YG c1ygA002 = C1YG.A00(context, fbUserSession);
                        if (z) {
                            c1ygA002.A02();
                            baseRequestStreamClient = (C5FH) C1C7.A02(null, fbUserSession, 49639);
                            c1ygA002.A01();
                        } else {
                            c1ygA002.A04();
                            baseRequestStreamClient = (C7Ld) C272118f.A01(69561);
                            c1ygA002.A03();
                        }
                        requestStreamClient = baseRequestStreamClient;
                    } else {
                        c1ygA00.A04();
                        RequestStreamClient requestStreamClient2 = (C7Ld) C272118f.A01(69561);
                        c1ygA00.A03();
                        c1ygA00.A02();
                        RequestStreamClient requestStreamClient3 = (C5FH) C1C7.A02(null, fbUserSession, 49639);
                        c1ygA00.A01();
                        if (z) {
                            requestStreamClient2 = requestStreamClient3;
                        }
                        requestStreamClient = requestStreamClient2;
                    }
                    if (requestStreamClient == null) {
                        return false;
                    }
                    Executor executor = (Executor) AbstractC272018e.A05(16420);
                    EnumC110355Fb enumC110355Fb = ((C31951Xi) C273418w.A0D(c5Fa.A06)).A07() ? ((C1XB) C273418w.A0D(c5Fa.A07)).A04.isAppForegrounded() ? EnumC110355Fb.ACTIVE : EnumC110355Fb.IDLE : EnumC110355Fb.OFFLINE;
                    byte[] bArrA00 = null;
                    try {
                        SYC syc = ((C02P) C272118f.A01(131141)).ordinal() == 0 ? SYC.Messenger : SYC.Facebook;
                        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                        Long l = C7WC.A00;
                        C59230TkY c59230TkY = new C59230TkY();
                        c59230TkY.foregrounded = true;
                        c59230TkY.availability = enumC110355Fb;
                        c59230TkY.capabilities = l;
                        c59230TkY.mutationId = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Long lValueOf = Long.valueOf(C18N.A0B(interfaceC90164IoA082, 36596471437331814L));
                        SY6 sy6 = SY6.ThriftCompact;
                        C5FW c5fw2 = (C5FW) C273418w.A0D(c5Fa.A05);
                        Boolean boolValueOf = Boolean.valueOf(C273418w.A0D(c5fw2.A00) == C02P.A0D ? c5fw2.A02 : c5fw2.A01);
                        C59223TkR c59223TkR = new C59223TkR();
                        c59223TkR.pollingMode = syg;
                        c59223TkR.desiredPollingIntervalS = lValueOf;
                        c59223TkR.appFamily = syc;
                        c59223TkR.publishEncoding = sy6;
                        c59223TkR.initialAdditionalContacts = null;
                        c59223TkR.dasmSchemaVersion = null;
                        c59223TkR.batchPollingRequests = boolValueOf;
                        c59223TkR.presenceReportingRequest = c59230TkY;
                        c59223TkR.lifecycleMode = null;
                        c59223TkR.timeToLiveInSec = null;
                        c59223TkR.delayInitialPollBySec = null;
                        c59223TkR.initialPresenceData = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bArrA00 = new C58962lG(new C58952lF()).A00(c59223TkR);
                    } catch (C79233mE e2) {
                        C18960nH.A0H("PresenceRequestStreamManager", "PresenceStreamRequest serialization error", e2);
                    }
                    NativeStream nativeStreamCreateStream = requestStreamClient.createStream("{\"method\":\"Presence\"}", bArrA00, null, new StreamEventHandler() { // from class: X.3TV
                        /* JADX WARN: Removed duplicated region for block: B:76:0x0157  */
                        @Override // com.facebook.realtime.requeststream.streameventhandler.StreamEventHandler
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void onData(byte[] bArr) {
                            long jLongValue;
                            C24750yX.A0G(bArr, 0);
                            C1YM c1ym2 = c1ym;
                            String strA002 = AbstractC93724aA.A00(268);
                            try {
                                C58952lF c58952lF = new C58952lF();
                                C58982lI c58982lI = C58972lH.A02;
                                AbstractC30253EFc abstractC30253EFcB82 = c58952lF.B82(new C58972lH(new ByteArrayInputStream(bArr, 0, bArr.length)));
                                abstractC30253EFcB82.A0o();
                                ArrayList arrayListA0u = null;
                                C39R c39r = null;
                                String strA0l = null;
                                while (true) {
                                    C58942lE c58942lEA0h = abstractC30253EFcB82.A0h();
                                    byte b = c58942lEA0h.A00;
                                    if (b == 0) {
                                        abstractC30253EFcB82.A0p();
                                        boolean zA1W = C18O.A1W(c39r, C39R.Full);
                                        arrayListA0u.size();
                                        ImmutableList.Builder builder = ImmutableList.builder();
                                        Iterator it = arrayListA0u.iterator();
                                        while (it.hasNext()) {
                                            C72263Ts c72263Ts = (C72263Ts) it.next();
                                            String string = c72263Ts.userId.toString();
                                            Long l2 = c72263Ts.lastActiveTimeSeconds;
                                            if (l2 != null) {
                                                jLongValue = l2.longValue();
                                                if (jLongValue == 0) {
                                                    jLongValue = -1;
                                                }
                                            }
                                            builder.add((Object) new PresenceItem(C18N.A0a(string), c72263Ts.allCapabilities, c72263Ts.alohaProxyUserId, null, null, 0, jLongValue, C18O.A1W(c72263Ts.presenceStatus, C39Q.Active)));
                                        }
                                        ImmutableList immutableListA01 = C1C4.A01(builder);
                                        immutableListA01.size();
                                        c1ym2.A02(new PresenceList(immutableListA01), strA0l, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, zA1W);
                                        return;
                                    }
                                    short s = c58942lEA0h.A03;
                                    if (s != 1) {
                                        if (s != 2) {
                                            if (s == 3 && b == 11) {
                                                strA0l = abstractC30253EFcB82.A0l();
                                            } else {
                                                TIF.A00(abstractC30253EFcB82, b);
                                            }
                                        } else if (b == 8) {
                                            int iA0f = abstractC30253EFcB82.A0f();
                                            c39r = iA0f != 1 ? iA0f != 2 ? null : C39R.Incremental : C39R.Full;
                                        } else {
                                            TIF.A00(abstractC30253EFcB82, b);
                                        }
                                    } else if (b == 15) {
                                        int i = abstractC30253EFcB82.A0i().A01;
                                        arrayListA0u = AnonymousClass001.A0u(Math.max(0, i));
                                        if (i < 0) {
                                            AbstractC30253EFc.A0D();
                                            throw C0RU.createAndThrow();
                                        }
                                        for (int i2 = 0; i2 < i; i2++) {
                                            abstractC30253EFcB82.A0o();
                                            Long lValueOf2 = null;
                                            Long lValueOf3 = null;
                                            C39Q c39q = null;
                                            Long lValueOf4 = null;
                                            Long lValueOf5 = null;
                                            Long lValueOf6 = null;
                                            Long lValueOf7 = null;
                                            while (true) {
                                                C58942lE c58942lEA0h2 = abstractC30253EFcB82.A0h();
                                                byte b2 = c58942lEA0h2.A00;
                                                if (b2 != 0) {
                                                    switch (c58942lEA0h2.A03) {
                                                        case 1:
                                                            if (b2 == 10) {
                                                                lValueOf3 = Long.valueOf(abstractC30253EFcB82.A0g());
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFcB82, b2);
                                                                break;
                                                            }
                                                        case 2:
                                                            if (b2 == 8) {
                                                                int iA0f2 = abstractC30253EFcB82.A0f();
                                                                if (iA0f2 != 0) {
                                                                    if (iA0f2 != 2) {
                                                                        c39q = null;
                                                                        break;
                                                                    } else {
                                                                        c39q = C39Q.Active;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    c39q = C39Q.Inactive;
                                                                    break;
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFcB82, b2);
                                                                break;
                                                            }
                                                        case 3:
                                                            if (b2 == 10) {
                                                                lValueOf4 = Long.valueOf(abstractC30253EFcB82.A0g());
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFcB82, b2);
                                                                break;
                                                            }
                                                        case 4:
                                                            if (b2 == 10) {
                                                                lValueOf5 = Long.valueOf(abstractC30253EFcB82.A0g());
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFcB82, b2);
                                                                break;
                                                            }
                                                        case 5:
                                                            if (b2 == 10) {
                                                                lValueOf6 = Long.valueOf(abstractC30253EFcB82.A0g());
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFcB82, b2);
                                                                break;
                                                            }
                                                        case 6:
                                                            if (b2 == 10) {
                                                                lValueOf7 = Long.valueOf(abstractC30253EFcB82.A0g());
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFcB82, b2);
                                                                break;
                                                            }
                                                        case 7:
                                                            if (b2 == 10) {
                                                                lValueOf2 = Long.valueOf(abstractC30253EFcB82.A0g());
                                                                break;
                                                            } else {
                                                                TIF.A00(abstractC30253EFcB82, b2);
                                                                break;
                                                            }
                                                        default:
                                                            TIF.A00(abstractC30253EFcB82, b2);
                                                            break;
                                                    }
                                                } else {
                                                    abstractC30253EFcB82.A0p();
                                                    C72263Ts c72263Ts2 = new C72263Ts();
                                                    c72263Ts2.userId = lValueOf3;
                                                    c72263Ts2.presenceStatus = c39q;
                                                    c72263Ts2.allCapabilities = lValueOf4;
                                                    c72263Ts2.lastActiveTimeSeconds = lValueOf5;
                                                    c72263Ts2.voipCapability = lValueOf6;
                                                    c72263Ts2.alohaProxyUserId = lValueOf7;
                                                    c72263Ts2.correlationId = lValueOf2;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    arrayListA0u.add(c72263Ts2);
                                                }
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFcB82, b);
                                    }
                                }
                            } catch (C79233mE e3) {
                                C18960nH.A0Q(strA002, e3, "[presence_bladerunner] Error on data payload");
                            }
                        }

                        @Override // com.facebook.realtime.requeststream.streameventhandler.StreamEventHandler
                        public void onFlowStatus(int i) {
                            C5Fa c5Fa2 = c5Fa;
                            synchronized (c5Fa2) {
                                c5Fa2.A00 = i;
                            }
                            if (i != 2) {
                                if (i == 3) {
                                    c1ym.A01();
                                    return;
                                }
                                return;
                            }
                            boolean z2 = z;
                            C1YI c1yi2 = c1ygA00.A00.A00;
                            AtomicInteger atomicIntegerA152 = C18N.A15();
                            C1YE c1ye2 = c1yi2.A02;
                            try {
                                if (z2) {
                                    c1ye2.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markRSDgwConnectEnd");
                                    if (C1YI.A00(c1yi2)) {
                                        C18N.A1G(c1ye2, "markRSDgwConnectEnd", atomicIntegerA152);
                                        try {
                                            try {
                                                C31941Xh c31941XhA032 = AbstractC29061Hl.A03(c1yi2);
                                                synchronized (c31941XhA032) {
                                                    C31941Xh.A01(c31941XhA032, "rs_dgw_connect_end", "rs_dgw_connect_end");
                                                }
                                            } catch (Exception e3) {
                                                throw e3;
                                            }
                                        } finally {
                                        }
                                    }
                                } else {
                                    c1ye2.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markRSMqttConnectEnd");
                                    if (C1YI.A00(c1yi2)) {
                                        try {
                                            C18N.A1G(c1ye2, "markRSMqttConnectEnd", atomicIntegerA152);
                                            try {
                                                C31941Xh c31941XhA033 = AbstractC29061Hl.A03(c1yi2);
                                                synchronized (c31941XhA033) {
                                                    C31941Xh.A01(c31941XhA033, "rs_mqtt_connect_end", "rs_mqtt_connect_end");
                                                }
                                            } catch (Exception e4) {
                                                throw e4;
                                            }
                                        } catch (Throwable th2) {
                                            C18P.A18(c1ye2);
                                            throw th2;
                                        }
                                    }
                                }
                                c1ye2.A00();
                                atomicIntegerA152.getAndIncrement();
                                c1ye2.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markRequestStreamConnectEnd");
                                if (C1YI.A00(c1yi2)) {
                                    C18N.A1G(c1ye2, "markRequestStreamConnectEnd", atomicIntegerA152);
                                    try {
                                        try {
                                            C31941Xh c31941XhA034 = AbstractC29061Hl.A03(c1yi2);
                                            synchronized (c31941XhA034) {
                                                C31941Xh.A01(c31941XhA034, "rs_connect_end", "rs_connect_end");
                                            }
                                        } catch (Exception e5) {
                                            throw e5;
                                        }
                                    } finally {
                                    }
                                }
                                c1ye2.A00();
                                c1ym.A00();
                            } catch (Throwable th3) {
                                c1ye2.A00();
                                throw th3;
                            }
                        }

                        @Override // com.facebook.realtime.requeststream.streameventhandler.StreamEventHandler
                        public void onLog(String str) {
                        }

                        @Override // com.facebook.realtime.requeststream.streameventhandler.StreamEventHandler
                        public void onTermination(int i, String str, boolean z2) {
                        }
                    }, executor, C1Vd.A00(C7WD.A00, interfaceC90164IoA08, 0));
                    C24750yX.A0C(nativeStreamCreateStream);
                    synchronized (c5Fa) {
                        c5Fa.A02 = nativeStreamCreateStream;
                        c5Fa.A01 = syg;
                        c5Fa.A03 = false;
                    }
                    if (z) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A05(strA00, "markRSDgwConnectStart");
                        if (C1YI.A00(c1yi)) {
                            try {
                                C18N.A1G(c1ye, "markRSDgwConnectStart", atomicIntegerA15);
                                try {
                                    C31941Xh c31941XhA032 = AbstractC29061Hl.A03(c1yi);
                                    synchronized (c31941XhA032) {
                                        C31941Xh.A01(c31941XhA032, "rs_dgw_connect_start", "rs_dgw_connect_start");
                                    }
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } catch (Exception e3) {
                                    throw e3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        }
                    } else {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A05(strA00, "markRSMqttConnectStart");
                        if (C1YI.A00(c1yi)) {
                            try {
                                C18N.A1G(c1ye, "markRSMqttConnectStart", atomicIntegerA15);
                                try {
                                    C31941Xh c31941XhA033 = AbstractC29061Hl.A03(c1yi);
                                    synchronized (c31941XhA033) {
                                        C31941Xh.A01(c31941XhA033, "rs_mqtt_connect_start", "rs_mqtt_connect_start");
                                    }
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } catch (Exception e4) {
                                    throw e4;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        }
                    }
                    return true;
                } finally {
                    c1ye.A00();
                }
            }
            return false;
        }
    }

    public static final byte[] A02(C56614SLp c56614SLp, String str) {
        Tk4 tk4 = new Tk4();
        tk4.payload = c56614SLp;
        tk4.requestId = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        byte[] bArrA00 = new C58962lG(new C58952lF()).A00(tk4);
        C24750yX.A0C(bArrA00);
        return bArrA00;
    }

    public final synchronized void A03(EnumC110355Fb enumC110355Fb, boolean z) {
        try {
            Boolean boolValueOf = Boolean.valueOf(z);
            if (this.A02 != null && ((C31951Xi) C273418w.A0D(this.A06)).A07()) {
                C59228TkW c59228TkW = new C59228TkW(new C59230TkY(enumC110355Fb, boolValueOf, C7WC.A00));
                NativeStream nativeStream = this.A02;
                C24750yX.A0F(nativeStream);
                C56614SLp c56614SLp = new C56614SLp();
                c56614SLp.setField_ = 3;
                c56614SLp.value_ = c59228TkW;
                nativeStream.amend(A02(c56614SLp, ""));
            }
        } catch (C79233mE e) {
            C18960nH.A0H("PresenceRequestStreamManager", "[presence_bladerunner] Error amending stream and reporting user status.", e);
        }
    }

    public final synchronized void A04(String str, List list) {
        try {
            if (this.A02 != null) {
                C59185Tjn c59185Tjn = new C59185Tjn();
                c59185Tjn.additionalContacts = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ExecutorService executorService = (ExecutorService) AbstractC272018e.A05(16420);
                C1BN.A09();
                if (C18N.A1X(C1CO.A08(), 36314996460168514L)) {
                    NativeStream nativeStream = this.A02;
                    C24750yX.A0F(nativeStream);
                    C56614SLp c56614SLp = new C56614SLp();
                    c56614SLp.setField_ = 1;
                    c56614SLp.value_ = c59185Tjn;
                    if (str == null) {
                        str = "";
                    }
                    C1E6.A0E(new C190358xp(5), nativeStream.nativeAmendWithAck(A02(c56614SLp, str), null), executorService);
                } else {
                    NativeStream nativeStream2 = this.A02;
                    C24750yX.A0F(nativeStream2);
                    C56614SLp c56614SLp2 = new C56614SLp();
                    c56614SLp2.setField_ = 1;
                    c56614SLp2.value_ = c59185Tjn;
                    if (str == null) {
                        str = "";
                    }
                    nativeStream2.amend(A02(c56614SLp2, str));
                }
            }
        } catch (C79233mE e) {
            C18960nH.A0H("PresenceRequestStreamManager", "[presence_bladerunner] Error amending stream.", e);
        }
    }
}
