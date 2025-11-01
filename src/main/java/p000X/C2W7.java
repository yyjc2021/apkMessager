package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.systrace.Systrace;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.2W7 */
/* loaded from: classes2.dex */
public final class C2W7 implements InterfaceC76223ei, C4BH {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C0K4 A0A;

    public C2W7(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 82293);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 100462);
        this.A02 = C273518x.A00(68117);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 101365);
        this.A05 = C273518x.A00(16436);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 100465);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 98567);
        this.A08 = C273518x.A00(16645);
        this.A0A = AnonymousClass016.A01(new C61812rB(this, 5));
    }

    public static final void A00(final C2W7 c2w7, final int i, final boolean z, final boolean z2) {
        ((C1ZI) c2w7.A0A.getValue()).Bet("notif_processing", AbstractC10760Rg.A1D("E2EE StoredProcedure changed, rerouting_enabled: ", z));
        AbstractC31411Sq.A00().D74(C0RG.A0Y, C0RG.A00, null, null);
        AbstractC31411Sq.A00().CHo();
        MailboxFeature mailboxFeature = (MailboxFeature) c2w7.A03.A00.get();
        String str = ((MessengerPerUserMsysMailbox) c2w7.A04.A00.get()).A09;
        C24750yX.A0C(str);
        Long lA0h = AbstractC18180ln.A0h(str, 10);
        C17700kr c17700kr = C17700kr.A00;
        MailboxCallback mailboxCallback = new MailboxCallback() { // from class: X.440
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                C49T c49t = (C49T) mailboxNullable.value;
                AbstractC31411Sq.A00().CHn(c49t != null ? c49t.mResultSet.getCount() : -1);
                if (c49t != null) {
                    c49t.mResultSet.getCount();
                    C4JV c4jv = new C4JV();
                    c4jv.A00 = c49t;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C2W7 c2w72 = this.A01;
                    int count = c4jv.getCount();
                    for (int i2 = 0; i2 < count; i2++) {
                        C4KG c4kgB2S = c4jv.B2S(i2);
                        C90104Ii c90104Ii = (C90104Ii) c2w72.A09.A00.get();
                        C24750yX.A0G(c4kgB2S, 0);
                        String str2 = c4kgB2S.A0A;
                        Long l = c4kgB2S.A05;
                        C82913sv c82913sv = (C82913sv) c90104Ii.A02.A00.get();
                        String string = l != null ? l.toString() : null;
                        String str3 = c4kgB2S.A0B;
                        long jA00 = ((C2R1) c90104Ii.A01.A00.get()).A00();
                        Integer num = C0RG.A0G;
                        C2L6 c2l6 = new C2L6(C38941mF.A00);
                        C0M4 c0m4 = c82913sv.A00;
                        c2l6.A0r(TraceFieldType.NetworkType, ((C126315ww) c0m4.get()).A01());
                        c2l6.A0s("is_connection_slow", ((C126315ww) c0m4.get()).A02());
                        C82913sv.A02(c82913sv, c2l6, num, Long.valueOf(jA00), string, str2, null, null, str3);
                        C4A1 c4a1 = (C4A1) c2w72.A07.A00.get();
                        String str4 = c4kgB2S.A09;
                        String str5 = c4kgB2S.A0B;
                        if (C4A1.A00(c4a1).A02()) {
                            C4HD c4hdA00 = C4A1.A00(c4a1);
                            if (C4HD.A00(c4hdA00).isOngoingFlow(c4hdA00.A01)) {
                                UserFlowLogger userFlowLoggerA00 = C4HD.A00(c4hdA00);
                                long j = c4hdA00.A01;
                                BT1 bt1 = AbstractC92344Tl.A04;
                                userFlowLoggerA00.flowMarkPoint(j, bt1.A01);
                                C4HD.A00(c4hdA00).flowAnnotateWithCrucialData(j, "c", bt1.A00);
                            }
                        }
                        C88914Co c88914Co = (C88914Co) c4a1.A00.A00.get();
                        c88914Co.A02.A00.get();
                        C24750yX.A0G(c88914Co.A01, 0);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159238329609156L)) {
                            C88914Co c88914Co2 = (C88914Co) c4a1.A00.A00.get();
                            c88914Co2.A02.A00.get();
                            C24750yX.A0G(c88914Co2.A01, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316229117553617L)) {
                                if (str5 != null) {
                                    C57342hY c57342hY = C57322hW.A00(c88914Co2.A00, c88914Co2.A01).A00.A00;
                                    AtomicInteger atomicInteger = C1Y5.A04;
                                    atomicInteger.getAndIncrement();
                                    C1YE c1ye = c57342hY.A02;
                                    c1ye.A05(C18M.A00(95), "logNotificationSynced");
                                    try {
                                        if (C57342hY.A00(c57342hY)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04(C18M.A00(96), "logNotificationSynced");
                                            try {
                                                try {
                                                    SecureMessageOverWAPushNotificationHandlerImplementation.A02(new C22410AlA(str5, c57342hY.A00, 35));
                                                    long j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                long j3 = c1ye.A00;
                                                if (Systrace.A0F(j3)) {
                                                    C0CT.A00(j3, 820237276);
                                                }
                                                throw th;
                                            }
                                        }
                                    } finally {
                                        c1ye.A00();
                                    }
                                } else {
                                    ((C0NX) c88914Co2.A04.A00.get()).ACl("offline_thread_id_is_null", 561978283).report();
                                }
                            } else if (str4 != null) {
                                try {
                                    long j4 = Long.parseLong(str4);
                                    if (((UserFlowLogger) c88914Co2.A05.A00.get()).isOngoingFlow(j4) && Long.valueOf(j4) != null) {
                                        UserFlowLogger userFlowLogger = (UserFlowLogger) c88914Co2.A05.A00.get();
                                        BT1 bt12 = AbstractC92344Tl.A04;
                                        userFlowLogger.flowMarkPoint(j4, bt12.A01);
                                        ((UserFlowLogger) c88914Co2.A05.A00.get()).flowAnnotateWithCrucialData(j4, "c", bt12.A00);
                                        ((UserFlowLogger) c88914Co2.A05.A00.get()).flowAnnotate(j4, TraceFieldType.NetworkType, ((C126315ww) c88914Co2.A03.A00.get()).A01());
                                        ((UserFlowLogger) c88914Co2.A05.A00.get()).flowAnnotate(j4, "is_connection_slow", ((C126315ww) c88914Co2.A03.A00.get()).A02());
                                    }
                                } catch (NumberFormatException unused) {
                                }
                            }
                        }
                        AbstractC31411Sq.A00().CI1(str5, (int) c4kgB2S.A01);
                    }
                    ((C1ZI) c2w72.A0A.getValue()).Bet("notif_processing", AbstractC10760Rg.A0V("App layer received notification from ACT, silent_push_enabled:false, notification_count:", c49t.mResultSet.getCount()));
                    ((C89764Gp) C273418w.A0D(c2w72.A06)).A02(c4jv, i, z, z2);
                }
            }
        };
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C56241Ryq(0, mailboxFeature, mailboxFutureImpl, lA0h, c17700kr))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }

    @Override // p000X.InterfaceC76223ei
    public void CXC(Set set) {
        C24750yX.A0G(set, 0);
        if (set.contains("not_presented_client_notifications")) {
            AbstractC31411Sq.A00().CHm();
            if (!((C40351pV) C273418w.A0D(this.A02)).A05(this.A00)) {
                A00(this, 2, false, false);
                return;
            }
            GBG gbg = (GBG) C273418w.A0D(this.A01);
            SettableFuture settableFutureA0f = C18N.A0f();
            if (gbg.A07.booleanValue()) {
                settableFutureA0f.set(Integer.valueOf(gbg.A00));
            } else {
                C24750yX.A0F(((CBP) C273418w.A0D(gbg.A02)).A00(new ECY(settableFutureA0f, gbg, 4)));
            }
            C273418w.A0J(this.A05, new C62922t0(this, 4), settableFutureA0f);
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
    public void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) {
        C24750yX.A0G(str, 0);
        if ("MEMOfflineHandlingPreviewNotification".equals(str) || "MEMOfflineHandlingCompletionNotification".equals(str)) {
            ((C1ZI) this.A0A.getValue()).Bet("notif_processing", str);
        }
    }
}
