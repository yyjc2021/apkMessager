package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.initparams.metadataprovider.navigationtrigger.model.NavigationTriggerMetadata;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.OnSaveInstanceStateEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.composer.send.event.RetryMessageSendEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.send.metadata.AiBotMessageQPLLogMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.MetaAiE2eeEntrypointMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadReopenedEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Preconditions;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.6wV */
/* loaded from: classes4.dex */
public final class C148726wV implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final Bundle A02;
    public final FbUserSession A03;
    public final C148716wU A04;
    public final C148696wS A05;
    public final InterfaceC164337lz A06;
    public final C148316vo A07;
    public final C148686wR A08;
    public final InterfaceC30104E8q A09;
    public final C146906tL A0A;
    public final C146906tL A0B;
    public final HeterogeneousMap A0C;
    public final String A0D;

    /* JADX WARN: Multi-variable type inference failed */
    public C148726wV(C148306vn c148306vn) {
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = 0;
        this.A0A = c146906tL;
        this.A0B = new C146906tL();
        this.A02 = c148306vn.A00;
        InterfaceC164337lz interfaceC164337lz = c148306vn.A04;
        InterfaceC164337lz interfaceC164337lz2 = interfaceC164337lz;
        if (interfaceC164337lz != null) {
            this.A06 = interfaceC164337lz;
            this.A05 = c148306vn.A03;
            C148686wR c148686wR = c148306vn.A06;
            interfaceC164337lz2 = c148686wR;
            if (c148686wR != 0) {
                this.A08 = c148686wR;
                C148316vo c148316vo = c148306vn.A05;
                interfaceC164337lz2 = c148316vo;
                if (c148316vo != 0) {
                    this.A07 = c148316vo;
                    this.A09 = c148306vn.A07;
                    this.A04 = c148306vn.A02;
                    this.A0C = c148306vn.A08;
                    FbUserSession fbUserSession = c148306vn.A01;
                    interfaceC164337lz2 = fbUserSession;
                    if (fbUserSession != 0) {
                        this.A03 = fbUserSession;
                        this.A0D = c148306vn.A09;
                        this.A00 = null;
                        return;
                    }
                }
            }
        }
        Preconditions.checkNotNull(interfaceC164337lz2);
        throw C0RU.createAndThrow();
    }

    private void A00() {
        Object parcelable;
        if (this.A01) {
            return;
        }
        Bundle bundle = this.A02;
        Object obj = this.A0C;
        C146906tL c146906tL = this.A0A;
        C146906tL c146906tL2 = this.A0B;
        C24750yX.A0G(c146906tL, 3);
        C24750yX.A0G(c146906tL2, 4);
        c146906tL.A00 = Integer.valueOf(bundle != null ? bundle.getInt("COMPOSER_SEND_COUNT") : 0);
        if (bundle != null && (parcelable = bundle.getParcelable("COMPOSER_SEND_THREAD_PARAMS")) != null) {
            obj = parcelable;
        }
        c146906tL2.A00 = obj;
        this.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(RetryMessageSendEvent.class, SendMessageEvent.class, OnThreadReopenedEvent.class, OnSaveInstanceStateEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "SendPlugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:241:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x00e4 A[Catch: all -> 0x0159, TryCatch #3 {all -> 0x0159, blocks: (B:239:0x00dd, B:242:0x00e4, B:245:0x00fa, B:247:0x0118, B:250:0x011e, B:251:0x0121), top: B:403:0x00dd }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0343 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws Throwable {
        Number number;
        boolean zA00;
        C51R c51r;
        String str;
        int i;
        Pj8 pj8;
        NavigationTrigger navigationTriggerA01;
        C51R c51rA01;
        NavigationTriggerMetadata navigationTriggerMetadata;
        int iHashCode;
        int i2;
        boolean zA19;
        final FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00;
        int i3;
        AbstractC56276RzS abstractC56276RzS;
        String strA00;
        if (!(composerEvent instanceof SendMessageEvent)) {
            if (composerEvent instanceof RetryMessageSendEvent) {
                A00();
                RetryMessageSendEvent retryMessageSendEvent = (RetryMessageSendEvent) composerEvent;
                InterfaceC164337lz interfaceC164337lz = this.A06;
                FbUserSession fbUserSession = this.A03;
                C24750yX.A0G(c137236bs, 0);
                C18Q.A0W(retryMessageSendEvent, interfaceC164337lz, fbUserSession);
                InterfaceC164647mX interfaceC164647mX = retryMessageSendEvent.A00;
                interfaceC164337lz.Csk(fbUserSession, interfaceC164647mX);
                C24750yX.A0G(interfaceC164647mX, 0);
                AbstractC167517se.A02(c137236bs, new MessageSentEvent(interfaceC164647mX, null));
                return;
            }
            if (composerEvent instanceof OnSaveInstanceStateEvent) {
                A00();
                OnSaveInstanceStateEvent onSaveInstanceStateEvent = (OnSaveInstanceStateEvent) composerEvent;
                Number number2 = (Number) this.A0A.A00;
                HeterogeneousMap heterogeneousMap = (HeterogeneousMap) this.A0B.A00;
                C24750yX.A0G(onSaveInstanceStateEvent, 1);
                Bundle bundle = onSaveInstanceStateEvent.A00;
                bundle.putInt("COMPOSER_SEND_COUNT", number2 != null ? number2.intValue() : 0);
                bundle.putParcelable("COMPOSER_SEND_THREAD_PARAMS", heterogeneousMap);
                return;
            }
            if (composerEvent instanceof OnThreadReopenedEvent) {
                A00();
                OnThreadReopenedEvent onThreadReopenedEvent = (OnThreadReopenedEvent) composerEvent;
                C146906tL c146906tL = this.A0B;
                C146906tL c146906tL2 = this.A0A;
                C24750yX.A0G(onThreadReopenedEvent, 1);
                C24750yX.A0G(c146906tL, 2);
                C24750yX.A0G(c146906tL2, 3);
                c146906tL.A00 = onThreadReopenedEvent.A00;
                c146906tL2.A00 = 0;
                return;
            }
            return;
        }
        A00();
        SendMessageEvent sendMessageEvent = (SendMessageEvent) composerEvent;
        InterfaceC164337lz interfaceC164337lz2 = this.A06;
        C148316vo c148316vo = this.A07;
        C148686wR c148686wR = this.A08;
        final FbUserSession fbUserSession2 = this.A03;
        InterfaceC30104E8q interfaceC30104E8q = this.A09;
        C148696wS c148696wS = this.A05;
        String str2 = this.A0D;
        C148716wU c148716wU = this.A04;
        C146906tL c146906tL3 = this.A0A;
        HeterogeneousMap heterogeneousMap2 = (HeterogeneousMap) this.A0B.A00;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(sendMessageEvent, 1);
        C24750yX.A0G(interfaceC1518978u, 2);
        C24750yX.A0G(capabilities, 3);
        C24750yX.A0G(interfaceC164337lz2, 4);
        C24750yX.A0G(c148316vo, 5);
        C24750yX.A0G(c148686wR, 6);
        C24750yX.A0G(fbUserSession2, 7);
        C24750yX.A0G(c146906tL3, 12);
        AbstractC187598s8 abstractC187598s8 = sendMessageEvent.A00;
        ThreadKey threadKeyBIw = interfaceC30104E8q != null ? interfaceC30104E8q.BIw() : null;
        String str3 = abstractC187598s8.A0A;
        if (str3 != null) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (threadKeyBIw == null || !(((zA19 = threadKeyBIw.A19()) || C18N.A1X(interfaceC90164IoA08, 36324174805357935L)) && (abstractC187598s8 instanceof C113905Vz) && ((C113905Vz) abstractC187598s8).A01 == null && !C24750yX.areEqual(interfaceC164337lz2.Azh(), "AdapterSender"))) {
                iHashCode = str3.hashCode();
                Integer numValueOf = Integer.valueOf(iHashCode);
                C02M.A05("FBNTextS2STracingHelper.maybeDropUnifiedLogger", -1051238966);
                if (numValueOf != null) {
                    try {
                        FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA002 = C142186kx.A00(fbUserSession2, numValueOf);
                        if (fBFOAMessagingSendToSentLoggerA002 != null) {
                            fBFOAMessagingSendToSentLoggerA002.onDropFlow();
                        }
                    } catch (Throwable th) {
                        th = th;
                        i = 1360618498;
                    }
                }
                i2 = -834130486;
                C02M.A00(i2);
                C81A c81a = new C81A();
                c81a.A01(iHashCode);
                AbstractC167517se.A02(c137236bs, new C1516573r(c81a));
            } else {
                iHashCode = str3.hashCode();
                String str4 = sendMessageEvent.A02;
                final Integer numValueOf2 = Integer.valueOf(iHashCode);
                if (AbstractC142176kw.A06(fbUserSession2, numValueOf2, true)) {
                    AbstractC142176kw.A00(fbUserSession2, iHashCode, zA19);
                    C02M.A05("FBNTextS2STracingHelper.maybeScheduleTimeoutAtAppLayer", 1215164150);
                    fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession2, numValueOf2);
                    if (fBFOAMessagingSendToSentLoggerA00 != 0) {
                    }
                    C02M.A00(i3);
                    AbstractC142176kw.A04(fbUserSession2, str4, iHashCode);
                    AbstractC272018e.A05(68505);
                    strA00 = AnonymousClass819.A00(c137236bs.A00, fbUserSession2);
                    C02M.A05("FBNTextS2STracingHelper.maybeLogNavigationChain", 2082662896);
                    if (strA00 != null) {
                    }
                    i2 = -928148381;
                    C02M.A00(i2);
                    C81A c81a2 = new C81A();
                    c81a2.A01(iHashCode);
                    AbstractC167517se.A02(c137236bs, new C1516573r(c81a2));
                } else {
                    C02M.A05("FBNTextS2STracingHelper.maybeLogSendPluginStart", 993149044);
                    try {
                        FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA003 = C142186kx.A00(fbUserSession2, numValueOf2);
                        if (fBFOAMessagingSendToSentLoggerA003 != null) {
                            fBFOAMessagingSendToSentLoggerA003.onLogSendPluginStart();
                        }
                        C02M.A00(2114368959);
                        AbstractC142176kw.A00(fbUserSession2, iHashCode, zA19);
                        C02M.A05("FBNTextS2STracingHelper.maybeScheduleTimeoutAtAppLayer", 1215164150);
                        try {
                            fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession2, numValueOf2);
                            if (fBFOAMessagingSendToSentLoggerA00 != 0) {
                                i3 = -1691535554;
                            } else {
                                final InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(36324174805030250L)) {
                                    fBFOAMessagingSendToSentLoggerA00.onLogScheduledAppLayerTimeout();
                                    ScheduledFuture<?> scheduledFutureSchedule = ((ScheduledExecutorService) C272118f.A01(16427)).schedule(new Runnable() { // from class: X.818
                                        public static final String __redex_internal_original_name = "FBNTextS2STracingHelper$maybeScheduleTimeoutAtAppLayer$future$1";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Integer num = numValueOf2;
                                            if (!C18N.A1X(interfaceC90164IoA082, 2342167184018920813L)) {
                                                fBFOAMessagingSendToSentLoggerA00.timeOutS2SAtAppLayer();
                                                AbstractC142176kw.A05(num);
                                            } else {
                                                AbstractC165627oS.A0N().A04(new AUW(fbUserSession2, fBFOAMessagingSendToSentLoggerA00, num));
                                            }
                                        }
                                    }, 130L, TimeUnit.SECONDS);
                                    if ((fBFOAMessagingSendToSentLoggerA00 instanceof AbstractC56276RzS) && (abstractC56276RzS = (AbstractC56276RzS) fBFOAMessagingSendToSentLoggerA00) != null) {
                                        if (scheduledFutureSchedule == null) {
                                            C24750yX.A0F(scheduledFutureSchedule);
                                        }
                                        C24750yX.A0G(scheduledFutureSchedule, 0);
                                        abstractC56276RzS.A04 = scheduledFutureSchedule;
                                    }
                                    i3 = 1579842521;
                                } else {
                                    i3 = -145873893;
                                }
                            }
                            C02M.A00(i3);
                            AbstractC142176kw.A04(fbUserSession2, str4, iHashCode);
                            AbstractC272018e.A05(68505);
                            strA00 = AnonymousClass819.A00(c137236bs.A00, fbUserSession2);
                            C02M.A05("FBNTextS2STracingHelper.maybeLogNavigationChain", 2082662896);
                            if (strA00 != null) {
                                try {
                                    FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA004 = C142186kx.A00(fbUserSession2, numValueOf2);
                                    if (fBFOAMessagingSendToSentLoggerA004 != null) {
                                        fBFOAMessagingSendToSentLoggerA004.onLogNavigationChain(strA00);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    i = 767467764;
                                }
                            }
                            i2 = -928148381;
                            C02M.A00(i2);
                            C81A c81a22 = new C81A();
                            c81a22.A01(iHashCode);
                            AbstractC167517se.A02(c137236bs, new C1516573r(c81a22));
                        } catch (Throwable th3) {
                            th = th3;
                            i = -118335200;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        i = 1292514399;
                    }
                }
            }
            c148316vo.A00(abstractC187598s8);
            for (InterfaceC163907lG interfaceC163907lG : c148686wR.A00) {
                InterfaceC21907AcR interfaceC21907AcRAuz = interfaceC163907lG.Auz();
                InterfaceC118405he interfaceC118405heB0G = interfaceC163907lG.B0G(capabilities, interfaceC1518978u);
                if (interfaceC118405heB0G != null) {
                    abstractC187598s8.A01(interfaceC21907AcRAuz, interfaceC118405heB0G);
                }
            }
            number = (Number) c146906tL3.A00;
            if (number == null) {
                boolean z = number.intValue() == 0;
                abstractC187598s8.A01(C81B.A00, new SubsequentSendMetadata(!z));
                abstractC187598s8.A01(C81C.A00, new AiBotMessageQPLLogMetadata(capabilities.A00(243)));
                InterfaceC164647mX interfaceC164647mXA00 = abstractC187598s8.A00();
                if (threadKeyBIw != null && (interfaceC164647mXA00 instanceof C5W2) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052387788005L)) {
                    CharSequence charSequence = ((C5W2) interfaceC164647mXA00).A02;
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    zA00 = C5WA.A00(charSequence);
                } else {
                    zA00 = false;
                }
                if (c148716wU != null) {
                    String str5 = (zA00 && sendMessageEvent.A01 == null) ? "meta_ai_invocation" : sendMessageEvent.A02;
                    if (threadKeyBIw != null) {
                        String strValueOf = String.valueOf(threadKeyBIw.A0w());
                        Context contextA00 = FbInjector.A00();
                        C24750yX.A0C(contextA00);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy);
                        String strBGD = ((MobileConfigUnsafeContext) C1CO.A03()).BGD(72906464259277350L);
                        C24750yX.A0C(strBGD);
                        if (C24750yX.areEqual(strValueOf, strBGD)) {
                            c51r = C51R.A4w;
                        } else if (C24750yX.areEqual(str5, "meta_ai_invocation") && threadKeyBIw != null && !c148716wU.A00.A1T(String.valueOf(threadKeyBIw.A0w()))) {
                            c51r = C51R.A6d;
                        } else if (threadKeyBIw != null && threadKeyBIw.A13()) {
                            if (heterogeneousMap2 != null) {
                                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap2.A00(ThreadViewAiBotParamsMetadata.A10);
                                boolean z2 = threadViewAiBotParamsMetadata != null ? threadViewAiBotParamsMetadata.A0T : false;
                                c51rA01 = AbstractC70593Md.A02(AbstractC136606an.A01(EnumC28021Bz.A1r, str2));
                                if (c51rA01 == C51R.A9L) {
                                    if (z2) {
                                        c51rA01 = C51R.A7x;
                                    }
                                    navigationTriggerMetadata = (NavigationTriggerMetadata) heterogeneousMap2.A00(NavigationTriggerMetadata.A01);
                                    if (navigationTriggerMetadata != null) {
                                    }
                                }
                                if (z) {
                                    c51r = c51rA01;
                                }
                            }
                            navigationTriggerA01 = NavigationTrigger.A01(null, "thread_view_messages_fragment_unknown", "messenger_inbox:in_thread");
                            if (navigationTriggerA01 == null) {
                            }
                            c51rA01 = AbstractC113885Vw.A01(navigationTriggerA01, "thread_view", str5);
                            C24750yX.A0C(c51rA01);
                            if (z) {
                            }
                        } else if (heterogeneousMap2 != null) {
                            navigationTriggerMetadata = (NavigationTriggerMetadata) heterogeneousMap2.A00(NavigationTriggerMetadata.A01);
                            if (navigationTriggerMetadata != null || (navigationTriggerA01 = navigationTriggerMetadata.A00) == null) {
                                navigationTriggerA01 = NavigationTrigger.A01(null, "thread_view_messages_fragment_unknown", "messenger_inbox:in_thread");
                                if (navigationTriggerA01 == null) {
                                    navigationTriggerA01 = NavigationTrigger.A03("thread_view_messages_fragment_unknown");
                                }
                            }
                            c51rA01 = AbstractC113885Vw.A01(navigationTriggerA01, "thread_view", str5);
                            C24750yX.A0C(c51rA01);
                            if (z || ((threadKeyBIw != null && threadKeyBIw.A16()) || C24750yX.areEqual(str5, C5QV.A0W.toString()))) {
                                c51r = c51rA01;
                            } else {
                                c51r = C51R.A7u;
                                if (c51rA01 != c51r) {
                                    c51r = C51R.A6Z;
                                }
                            }
                        }
                    }
                } else {
                    c51r = null;
                }
                String strA002 = sendMessageEvent.A01;
                if (strA002 == null) {
                    strA002 = c148696wS != null ? c148696wS.A00(c137236bs.A00, fbUserSession2, c51r, interfaceC164647mXA00) : null;
                }
                if (!zA00 || threadKeyBIw == null || !threadKeyBIw.A15() || strA002 == null || c148696wS == null) {
                    InterfaceC164647mX interfaceC164647mXA6k = interfaceC164647mXA00;
                    interfaceC164337lz2.CvF(fbUserSession2, c51r, interfaceC164647mXA6k, sendMessageEvent.A02, strA002);
                    C24750yX.A0G(interfaceC164647mXA00, 0);
                    AbstractC167517se.A02(c137236bs, new MessageSentEvent(interfaceC164647mXA00, str2));
                    Number number3 = (Number) c146906tL3.A00;
                    c146906tL3.A00 = Integer.valueOf((number3 != null ? number3.intValue() : 0) + 1);
                    str = abstractC187598s8.A0A;
                    if (str == null) {
                        return;
                    }
                    int iHashCode2 = str.hashCode();
                    AbstractC142176kw.A02(fbUserSession2, AbstractC10760Rg.A0P(interfaceC164337lz2.Azh(), ':', iHashCode2), iHashCode2);
                    AbstractC142176kw.A03(fbUserSession2, strA002, iHashCode2);
                    Integer numValueOf3 = Integer.valueOf(iHashCode2);
                    C02M.A05("FBNTextS2STracingHelper.maybeStopComponentAttribution", -1131620454);
                    try {
                        FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA005 = C142186kx.A00(fbUserSession2, numValueOf3);
                        if (fBFOAMessagingSendToSentLoggerA005 != null) {
                            fBFOAMessagingSendToSentLoggerA005.stopComponentAttribution();
                        }
                        C02M.A00(-2130210450);
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        i = 14002967;
                    }
                } else {
                    if (strA002.equals("messenger_inbox:meta_ai_invocation")) {
                        pj8 = Pj8.A0X;
                    } else {
                        if (strA002.equals("meta_ai_prompt_sheet")) {
                            pj8 = Pj8.A0a;
                        }
                        InterfaceC164647mX interfaceC164647mXA6k2 = interfaceC164647mXA00;
                        interfaceC164337lz2.CvF(fbUserSession2, c51r, interfaceC164647mXA6k2, sendMessageEvent.A02, strA002);
                        C24750yX.A0G(interfaceC164647mXA00, 0);
                        AbstractC167517se.A02(c137236bs, new MessageSentEvent(interfaceC164647mXA00, str2));
                        Number number32 = (Number) c146906tL3.A00;
                        c146906tL3.A00 = Integer.valueOf((number32 != null ? number32.intValue() : 0) + 1);
                        str = abstractC187598s8.A0A;
                        if (str == null) {
                        }
                    }
                    String str6 = pj8.mValue;
                    if (str6 == null || (interfaceC164647mXA6k2 = interfaceC164647mXA00.A6k(C7e1.A00, new MetaAiE2eeEntrypointMetadata(str6))) == null) {
                    }
                    interfaceC164337lz2.CvF(fbUserSession2, c51r, interfaceC164647mXA6k2, sendMessageEvent.A02, strA002);
                    C24750yX.A0G(interfaceC164647mXA00, 0);
                    AbstractC167517se.A02(c137236bs, new MessageSentEvent(interfaceC164647mXA00, str2));
                    Number number322 = (Number) c146906tL3.A00;
                    c146906tL3.A00 = Integer.valueOf((number322 != null ? number322.intValue() : 0) + 1);
                    str = abstractC187598s8.A0A;
                    if (str == null) {
                    }
                }
            }
        } else {
            c148316vo.A00(abstractC187598s8);
            while (r12.hasNext()) {
            }
            number = (Number) c146906tL3.A00;
            if (number == null) {
            }
        }
        C02M.A00(i);
        throw th;
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}
