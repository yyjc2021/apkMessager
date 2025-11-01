package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.advancedcryptotransport.PlatformStorageProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.mediaplatform.lifecycle.plugins.messenger.MessengerMediaPlatformLifecycleListener;
import com.facebook.mediasendstate.MediaSendStateNotifier;
import com.facebook.messaging.library.PandoBlobCache;
import com.facebook.messaging.media.mediasendmonitor.plugins.lifecycle.MediaSendMonitorMsysLifecyclePluginImpl;
import com.facebook.messaging.messengerprefs.notif.NotifSettingsUpdateHandler;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.encryptedbackups.EncryptedBackupsTraceConfigPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.errorhandling.ErrorHandlingImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.supervision.SupervisionEdgeMailboxLifecycleListener;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.inboxtray.closeconnections.CloseConnectionsLoaderPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.notifications.MsysNotificationHandlerPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.pageadminnotifications.MsysPageAdminNotificationHandlerPluginImplementation;
import com.facebook.messaging.msys.pushnotifications.plugins.notifications.lifecycle.MsysPushNotificationHandlerPluginImplementation;
import com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.cmcdperiodicdataloading.CMCDPeriodicDataUpdateImplementation;
import com.facebook.messaging.quickpromotion.filter.QPFilterDispatcher;
import com.facebook.messenger.msys.filemanager.implementations.FileEncryptionProviderImpl;
import com.facebook.messenger.msys.provider.MessengerMsysMailbox;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.messenger.platform_logger.mplsyncmonitor.MPLSyncMonitor;
import com.facebook.messenger.tal.applifetime.AppLifetime;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.System;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.SessionedNotificationCenter;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.systrace.Systrace;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1GI */
/* loaded from: classes2.dex */
public final class C1GI {
    public final Context A00;
    public final C0M4 A02;
    public final C0M4 A04;
    public final C0M4 A06;
    public final C0M4 A0A;
    public final InterfaceC884049y A0B;
    public final InterfaceC12750aj A0C;
    public final InterfaceC12750aj A0D;
    public final C0M4 A0E;
    public volatile SettableFuture A0F;
    public volatile SettableFuture A0G;
    public final C0M4 A07 = new C271818c(16597);
    public final C0M4 A08 = new C271818c(67340);
    public final C0M4 A01 = new C271818c(16545);
    public final C0M4 A05 = new C271818c(65978);
    public final C0M4 A03 = new C271818c(67424);
    public final C0M4 A09 = new C271918d(67523);

    public C1GI() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A06 = new C271818c(65728);
        this.A0B = (InterfaceC884049y) C272118f.A01(131136);
        this.A0A = new C271818c(66011);
        this.A0E = new C271918d(66057);
        this.A04 = new C271818c(65663);
        this.A02 = new C271818c(16683);
        this.A0C = new C62752sj(2);
        this.A0D = new C62752sj(3);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x012e A[Catch: IOException -> 0x0170, all -> 0x0197, TryCatch #3 {IOException -> 0x0170, blocks: (B:129:0x0108, B:131:0x0117, B:133:0x011d, B:135:0x0123, B:137:0x012e, B:138:0x0132, B:140:0x0169, B:141:0x016d, B:134:0x0120), top: B:168:0x0108, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0169 A[Catch: IOException -> 0x0170, all -> 0x0197, TryCatch #3 {IOException -> 0x0170, blocks: (B:129:0x0108, B:131:0x0117, B:133:0x011d, B:135:0x0123, B:137:0x012e, B:138:0x0132, B:140:0x0169, B:141:0x016d, B:134:0x0120), top: B:168:0x0108, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x016d A[Catch: IOException -> 0x0170, all -> 0x0197, TRY_LEAVE, TryCatch #3 {IOException -> 0x0170, blocks: (B:129:0x0108, B:131:0x0117, B:133:0x011d, B:135:0x0123, B:137:0x012e, B:138:0x0132, B:140:0x0169, B:141:0x016d, B:134:0x0120), top: B:168:0x0108, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A00(FbUserSession fbUserSession) {
        int i;
        String canonicalPath;
        Long lValueOf;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImpl;
        Context context = this.A00;
        C1HM c1hm = new C1HM(context);
        synchronized (C1HP.class) {
            try {
                if (C1HP.A00 == null) {
                    C1HP.A00 = c1hm;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0M4 c0m4 = this.A0E;
        boolean z = ((C19B) c0m4.get()).A00.A70;
        synchronized (C1HP.class) {
            try {
                C1HM c1hm2 = C1HP.A00;
                if (c1hm2 == null) {
                    throw AnonymousClass001.A0T("MCPExperimentSharedPreferences is not initialized.");
                }
                c1hm2.A00.edit().putBoolean("messenger_proxy_first_round", z).apply();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        boolean z2 = ((C19B) c0m4.get()).A00.A5c;
        synchronized (C1HP.class) {
            try {
                C1HM c1hm3 = C1HP.A00;
                if (c1hm3 == null) {
                    throw AnonymousClass001.A0T("MCPExperimentSharedPreferences is not initialized.");
                }
                c1hm3.A00.edit().putBoolean("messenger_proxy_second_round", z2).apply();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 66264);
        if (viewerContext == null) {
            throw new AWN("Null ViewerContext in getMailboxProvider");
        }
        if (this.A0F == null) {
            this.A0F = new SettableFuture();
            PlatformStorageProvider.initialize(context);
            C29131Ht.A00((C29131Ht) this.A01.get(), "msys_bootstrap_start");
            C02M.A05("MessengerMsysBootstrap.fullBootstrap", 227630261);
            try {
                ((FileEncryptionProviderImpl) this.A05.get()).initialize(fbUserSession);
                final FbUserSession fbUserSessionA06 = ((C19p) this.A0A.get()).A06(viewerContext);
                ((MessengerMsysMailbox) this.A07.get()).A03(fbUserSessionA06, new MailboxCallback() { // from class: X.3kv
                    public static void A00(FbUserSession fbUserSession2, C2VR c2vr, C1YE c1ye, C1GI c1gi, final Mailbox mailbox, Object obj, AbstractCollection abstractCollection, AtomicInteger atomicInteger, int i2) throws ExecutionException, InterruptedException {
                        int i3;
                        SessionedNotificationCenter sessionedNotificationCenter;
                        Handler handler;
                        Runnable c3wj;
                        try {
                            try {
                                if (C2VR.A08(c2vr)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04(C18M.A00(1589), "onMailboxBootstrapCompletion");
                                    try {
                                        ((InterfaceC88614Az) C272118f.A01(147528)).DDo(C0RG.A0N, C0RG.A01, new RunnableC21500APc(c2vr.A07), "FETCHING_SCHEDULED_BREAKS_DATA");
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                if (C2VR.A0D(c2vr)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.msys.lifecycle.lifecycle.pageadminnotifications.MsysPageAdminNotificationHandlerPluginImplementation", "onMailboxBootstrapCompletion");
                                    MsysPageAdminNotificationHandlerPluginImplementation msysPageAdminNotificationHandlerPluginImplementation = c2vr.A0C;
                                    ((C23K) msysPageAdminNotificationHandlerPluginImplementation.A01.A00.get()).A00(msysPageAdminNotificationHandlerPluginImplementation.A02);
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                }
                                if (C2VR.A0A(c2vr)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04(C18M.A00(1590), "onMailboxBootstrapCompletion");
                                    SupervisionEdgeMailboxLifecycleListener supervisionEdgeMailboxLifecycleListener = c2vr.A09;
                                    ((C23K) C273418w.A0D(supervisionEdgeMailboxLifecycleListener.A01)).A00(supervisionEdgeMailboxLifecycleListener.A02);
                                    SupervisionEdgeMailboxLifecycleListener.A00(supervisionEdgeMailboxLifecycleListener);
                                }
                                if (C2VR.A01(c2vr)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("mediaplatform.lifecycle.messenger.MessengerMediaPlatformLifecycleListener", "onMailboxBootstrapCompletion");
                                    MessengerMediaPlatformLifecycleListener messengerMediaPlatformLifecycleListener = c2vr.A00;
                                    boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322495472815006L);
                                    C2X6 c2x6 = (C2X6) messengerMediaPlatformLifecycleListener.A00.A00.get();
                                    if (zAc4) {
                                        c2x6.A03 = false;
                                        c2x6.A02 = false;
                                        c2x6.A00 = -1L;
                                        handler = new Handler(Looper.getMainLooper());
                                        c3wj = new Runnable() { // from class: X.2X7
                                            public static final String __redex_internal_original_name = "MediaBankStorageManagement$register$1";

                                            public C2X7() {
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                ProcessLifecycleOwner.newInstance.getLifecycle().addObserver(c2x6);
                                            }
                                        };
                                    } else {
                                        handler = new Handler(Looper.getMainLooper());
                                        c3wj = new C3WJ(c2x6);
                                    }
                                    handler.post(c3wj);
                                    long j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                if (C2VR.A04(c2vr)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.media.upload.act.lifecycle.MediaUploadProgressMsysLifecyclePluginImpl", "onMailboxBootstrapCompletion");
                                    C2X9 c2x9 = (C2X9) c2vr.A03.A00.A00.get();
                                    AccountSession accountSession = mailbox.getAccountSession();
                                    if (accountSession != null && (sessionedNotificationCenter = accountSession.getSessionedNotificationCenter()) != null) {
                                        c2x9.A00 = sessionedNotificationCenter;
                                        C4BH c4bh = c2x9.A01;
                                        sessionedNotificationCenter.addObserver(c4bh, "MCAMailboxTransportAttachmentTranscodeStartNotification", 1, null);
                                        sessionedNotificationCenter.addObserver(c4bh, "MCAMailboxTransportAttachmentUploadStartNotification", 1, null);
                                        sessionedNotificationCenter.addObserver(c4bh, "MCAMailboxTransportAttachmentUploadProgressNotification", 1, null);
                                        sessionedNotificationCenter.addObserver(c4bh, "MCAMailboxTransportAttachmentUploadCompleteNotification", 1, null);
                                    }
                                    long j3 = c1ye.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, 820237276);
                                    }
                                }
                                if (C2VR.A03(c2vr)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04(C18M.A00(1588), "onMailboxBootstrapCompletion");
                                    MediaSendMonitorMsysLifecyclePluginImpl mediaSendMonitorMsysLifecyclePluginImpl = c2vr.A02;
                                    synchronized (mediaSendMonitorMsysLifecyclePluginImpl) {
                                        mediaSendMonitorMsysLifecyclePluginImpl.A00 = mailbox;
                                        if (C18N.A1X(C273418w.A09(mediaSendMonitorMsysLifecyclePluginImpl.A03), 36326223504497659L)) {
                                            Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.9TP
                                                public static final String __redex_internal_original_name = "MediaSendMonitorMsysLifecyclePluginImpl$onMailboxBootstrapCompletion$1";

                                                {
                                                    super("MediaSendNotifierStart");
                                                }

                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    MediaSendStateNotifier.mediaSendStateNotifierStart(mailbox);
                                                }
                                            }, 0, 0L, true);
                                        }
                                    }
                                    C18P.A18(c1ye);
                                }
                                c1ye.A00();
                                ArrayList arrayList = new ArrayList();
                                Iterator it = abstractCollection.iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    if (next != null) {
                                        arrayList.add(next);
                                    }
                                }
                                try {
                                    C1E6.A00(arrayList).get();
                                    C2XD c2xd = (C2XD) c1gi.A0C.get();
                                    SessionedNotificationCenter sessionedNotificationCenter2 = mailbox.getAccountSession().getSessionedNotificationCenter();
                                    if (sessionedNotificationCenter2 == null) {
                                        AnonymousClass066.A00(sessionedNotificationCenter2);
                                        throw C0RU.createAndThrow();
                                    }
                                    synchronized (c2xd) {
                                        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) c2xd.A03;
                                        if (!fbUserSessionImpl.A04) {
                                            c2xd.A02 = fbUserSessionImpl.A00;
                                            c2xd.A01 = sessionedNotificationCenter2;
                                            C2XE c2xe = new C2XE(c2xd);
                                            c2xd.A00 = c2xe;
                                            sessionedNotificationCenter2.addObserver(c2xe, "MCIDatabaseCommitNotificationV1", 1, null);
                                        }
                                    }
                                    C0M4 c0m42 = c1gi.A03;
                                    c0m42.get();
                                    C2XF c2xf = (C2XF) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 98783);
                                    C24750yX.A0G(fbUserSession2, 1);
                                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                    if (AbstractC27921Bn.A00() && ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36315885527771494L)) {
                                        C61922rM c61922rM = new C61922rM(1, fbUserSession2, mailbox, c2xf);
                                        C1IT c1it = (C1IT) C272118f.A01(67028);
                                        C1I7 c1i7 = (C1I7) AbstractC272018e.A09(c2xf.A00.A00.A00, 67032);
                                        c1i7.A01 = new Runnable() { // from class: X.2XH
                                            public static final String __redex_internal_original_name = "NotificationEngineMsysOpenPathIntegrator$sam$java_lang_Runnable$0";

                                            public C2XH() {
                                            }

                                            @Override // java.lang.Runnable
                                            public final /* synthetic */ void run() {
                                                function0.invoke();
                                            }
                                        };
                                        c1i7.A03("NotificationEnginerMsysOpenPathIntegratorStart");
                                        c1i7.A02("Foreground");
                                        c1it.A03(c1i7.A01(), "KeepExisting");
                                    } else {
                                        C2XF.A00(fbUserSession2, c2xf, mailbox);
                                    }
                                    C2XI c2xi = (C2XI) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 115605);
                                    MailboxFeature mailboxFeature = (MailboxFeature) c2xi.A00.A00.get();
                                    PrivacyContext privacyContextA00 = ((C48272Au) c2xi.A01.A00.get()).A00("461672704902838");
                                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                                    MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                                    if (!interfaceExecutorC879147rARm2.CtE(new HT7(0, mailboxFeature, mailboxFutureImpl2, privacyContextA00))) {
                                        mailboxFutureImpl2.cancel(false);
                                    }
                                    C2N7 c2n7 = (C2N7) C1C7.A04(fbUserSession2, 66053);
                                    ((C23K) c2n7.A01.A00.get()).A00(c2n7.A03);
                                    C2N7.A00(c2n7);
                                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) obj;
                                    TraceLogger.addConfig(400, (int) mobileConfigUnsafeContext.AxI(36598657575162490L), 1, 0);
                                    TraceLogger.addConfig(401, (int) mobileConfigUnsafeContext.AxI(36598657575359101L), 1, 0);
                                    TraceLogger.addConfig(402, (int) mobileConfigUnsafeContext.AxI(36598657575228027L), 1, 0);
                                    TraceLogger.addConfig(403, (int) mobileConfigUnsafeContext.AxI(36598657575293564L), 1, 0);
                                    TraceLogger.addConfig(406, (int) mobileConfigUnsafeContext.AxI(36598657575424638L), 1, 0);
                                    C2WJ.A00((C2WJ) ((C2WI) AbstractC272018e.A05(65882)).A00.A00.get());
                                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159096595360282L)) {
                                        AbstractC272018e.A05(66788);
                                        C2XP c2xp = new C2XP();
                                        boolean z3 = QPFilterDispatcher.initialized;
                                        synchronized (QPFilterDispatcher.class) {
                                            AbstractC11170Te.A02("QPFilterDispatcher.initialize", 1039049737);
                                            try {
                                                if (QPFilterDispatcher.initialized) {
                                                    i3 = 57978138;
                                                } else {
                                                    QPFilterDispatcher.nativeInitialize();
                                                    QPFilterDispatcher.initialized = true;
                                                    QPFilterDispatcher.qpFilterHandler = new C2XT(c2xp);
                                                    i3 = 2078779786;
                                                }
                                                AbstractC11170Te.A00(i3);
                                            } catch (Throwable th4) {
                                                AbstractC11170Te.A00(1741705703);
                                                throw th4;
                                            }
                                        }
                                        List listA1H = AbstractC16250gj.A1H((C4ED) AbstractC272018e.A05(66787), (C4ED) AbstractC272018e.A05(66773), (C4ED) AbstractC272018e.A05(66774), (C4ED) AbstractC272018e.A05(66779), (C4ED) AbstractC272018e.A05(66783), (C4ED) AbstractC272018e.A05(66782), (C4ED) AbstractC272018e.A05(66784), (C4ED) AbstractC272018e.A05(66775), (C4ED) AbstractC272018e.A05(66780), (C4ED) AbstractC272018e.A05(66785), (C4ED) AbstractC272018e.A05(66776), (C4ED) AbstractC272018e.A05(66777), (C4ED) AbstractC272018e.A05(66786), (C4ED) AbstractC272018e.A05(66778), (C4ED) AbstractC272018e.A05(66781));
                                        int iA00 = C03S.A00(AnonymousClass177.A1Q(listA1H, 10));
                                        if (iA00 < 16) {
                                            iA00 = 16;
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
                                        for (Object obj2 : listA1H) {
                                            linkedHashMap.put(((C4ED) obj2).A00(), obj2);
                                        }
                                        QPFilterDispatcher.externalFilters = linkedHashMap;
                                        AbstractC272018e.A05(115546);
                                        Context context2 = c1gi.A00;
                                        C24750yX.A0G(context2, 1);
                                        float f = context2.getApplicationContext().getResources().getDisplayMetrics().density;
                                        L7B l7b = C479629e.A00;
                                        C479629e c479629e = new C479629e(new C2SA(mailbox));
                                        List listA1H2 = AbstractC16250gj.A1H(10438, 11154, 10694, 11152, 11501, 10944, 11155, 12114, 12115, 12511, 12512, 12856, 12858);
                                        Integer numValueOf = Integer.valueOf((int) (54.0f * f));
                                        InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = c479629e.mMailboxApiHandleMetaProvider.ARm(0);
                                        MailboxFutureImpl mailboxFutureImpl3 = new MailboxFutureImpl(interfaceExecutorC879147rARm3);
                                        if (!interfaceExecutorC879147rARm3.CtE(new L7Q(mailboxFutureImpl3, c479629e, numValueOf, numValueOf, listA1H2))) {
                                            mailboxFutureImpl3.cancel(false);
                                        }
                                    }
                                    if (i2 == 0) {
                                        ((MessengerMsysMailbox) c1gi.A07.get()).A02(fbUserSession2);
                                    }
                                    if (!((C50332Jo) C1C7.A04(fbUserSession2, 68384)).A00().isEmpty()) {
                                        ((Executor) c1gi.A06.get()).execute(new Runnable() { // from class: X.2Xn
                                            public static final String __redex_internal_original_name = "MessengerMsysBootstrap$$ExternalSyntheticLambda1";

                                            public /* synthetic */ RunnableC52902Xn() {
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                final Mailbox mailbox2 = mailbox;
                                                Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.4jy
                                                    public static final String __redex_internal_original_name = "Mailbox$12";

                                                    {
                                                        super("startAllSyncDelayedSyncGroups");
                                                    }

                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        mailbox2.startAllDelayedSyncGroupsNative();
                                                    }
                                                }, 0, 0L, false);
                                            }
                                        });
                                    }
                                    c0m42.get();
                                    if (!((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                                        ((Executor) c1gi.A06.get()).execute(new Runnable() { // from class: X.2Xo
                                            public static final String __redex_internal_original_name = "MessengerMsysBootstrap$$ExternalSyntheticLambda2";

                                            public /* synthetic */ RunnableC52912Xo() {
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                ((C44A) c1gi.A0D.get()).A00.AFI();
                                            }
                                        });
                                    }
                                    c0m42.get();
                                    C24620yF c24620yF = BackgroundStartupDetector.Companion;
                                    if (!c24620yF.A07() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320738831057673L)) {
                                        ((Executor) c1gi.A06.get()).execute(new Runnable() { // from class: X.4Xi
                                            public static final String __redex_internal_original_name = "MessengerMsysBootstrap$$ExternalSyntheticLambda3";

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                mailbox.enableTaskProcessingForNonCriticalTasks();
                                            }
                                        });
                                    }
                                    c0m42.get();
                                    if (!c24620yF.A07() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320738830992136L)) {
                                        RunnableC52922Xp runnableC52922Xp = new Runnable() { // from class: X.2Xp
                                            public static final String __redex_internal_original_name = "MessengerMsysBootstrap$$ExternalSyntheticLambda4";

                                            public /* synthetic */ RunnableC52922Xp() {
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                final Mailbox mailbox2 = mailbox;
                                                Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.4bA
                                                    public static final String __redex_internal_original_name = "Mailbox$14";

                                                    {
                                                        super("scheduleTaskProcessingIfNeeded");
                                                    }

                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        mailbox2.scheduleTaskProcessingIfNeededNative();
                                                    }
                                                }, 0, 0L, false);
                                            }
                                        };
                                        C1IT c1it2 = (C1IT) C272118f.A01(67028);
                                        C1I7 c1i72 = (C1I7) AbstractC272018e.A05(67032);
                                        c1i72.A01 = runnableC52922Xp;
                                        c1i72.A03("DelayedTaskProcessingStart");
                                        c1i72.A02(ServerW3CShippingAddressConstants.DEFAULT);
                                        c1it2.A03(c1i72.A01(), "None");
                                    }
                                    PandoBlobCache pandoBlobCache = (PandoBlobCache) AbstractC272018e.A05(16801);
                                    c0m42.get();
                                    pandoBlobCache.initializeWithCapacity(((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36604696298855701L, 50L));
                                } catch (InterruptedException | CancellationException | ExecutionException e2) {
                                    throw new RuntimeException(e2);
                                }
                            } finally {
                                C18P.A18(c1ye);
                            }
                        } catch (Throwable th5) {
                            c1ye.A00();
                            throw th5;
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:104:0x038a A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:111:0x03e0 A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:123:0x0453 A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:130:0x048d A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:135:0x04ab A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:142:0x0545 A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:33:0x00fb A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x013e A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x01bc A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:77:0x0228 A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x02ae A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #5 {all -> 0x05ac, blocks: (B:17:0x009b, B:18:0x00a4, B:20:0x00ae, B:22:0x00bd, B:24:0x00c3, B:30:0x00f2, B:162:0x05a4, B:163:0x05a7, B:31:0x00f5, B:33:0x00fb, B:35:0x012a, B:37:0x0132, B:38:0x0138, B:40:0x013e, B:55:0x01a8, B:57:0x01b0, B:58:0x01b6, B:60:0x01bc, B:72:0x0214, B:74:0x021c, B:75:0x0222, B:77:0x0228, B:83:0x029a, B:85:0x02a2, B:86:0x02a8, B:88:0x02ae, B:99:0x0376, B:101:0x037e, B:102:0x0384, B:104:0x038a, B:106:0x03cc, B:108:0x03d4, B:109:0x03da, B:111:0x03e0, B:118:0x043f, B:120:0x0447, B:121:0x044d, B:123:0x0453, B:125:0x0479, B:127:0x0481, B:128:0x0487, B:130:0x048d, B:132:0x04a2, B:133:0x04a5, B:135:0x04ab, B:137:0x0531, B:139:0x0539, B:140:0x053f, B:142:0x0545, B:152:0x058a, B:154:0x0592, B:25:0x00cb, B:27:0x00e5, B:157:0x059d, B:158:0x05a0, B:160:0x05a2, B:34:0x0103, B:41:0x0146, B:42:0x0153, B:47:0x019f, B:61:0x01c4, B:63:0x01d4, B:65:0x01e4, B:66:0x01ef, B:69:0x01f9, B:71:0x0209, B:78:0x0230, B:80:0x0251, B:82:0x025d, B:89:0x02b6, B:91:0x02d1, B:92:0x02df, B:94:0x02ef, B:95:0x02fd, B:97:0x034f, B:98:0x035e, B:105:0x0392, B:112:0x03e8, B:114:0x0413, B:117:0x042f, B:116:0x041f, B:124:0x045b, B:131:0x0499, B:136:0x04b3, B:143:0x054d, B:151:0x0587), top: B:177:0x009b, inners: #1 }] */
                    @Override // com.facebook.msys.mca.MailboxCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void onCompletion(Object obj) throws ExecutionException, InterruptedException {
                        int i2;
                        int i3;
                        C1GI c1gi = this;
                        FbUserSession fbUserSession2 = fbUserSessionA06;
                        Mailbox mailbox = (Mailbox) obj;
                        if (c1gi.A0F != null) {
                            c1gi.A0F.set(true);
                        }
                        System system = System.getInstance();
                        boolean z3 = AppLifetime.isStarted;
                        C24750yX.A0G(mailbox, 1);
                        if (AppLifetime.isStarted) {
                            AppLifetime.mailboxInitNative(system, mailbox);
                        }
                        C29131Ht.A00((C29131Ht) c1gi.A01.get(), "msys_bootstrap_end");
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L) && !C18N.A1X(C1CO.A08(), 36326489792601214L)) {
                            ((TS7) C1C7.A04(fbUserSession2, 131464)).A03();
                        }
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        boolean zAc4 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36315885528623467L);
                        if (zAc4) {
                            ((MessengerMsysMailbox) c1gi.A07.get()).A02(fbUserSession2);
                        }
                        C2VR c2vr = ((C2VS) C1C7.A04(fbUserSession2, 65721)).A00.A00;
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = c2vr.A0d;
                        c1ye.A05("messaging.msys.lifecycle.lifecycle.MsysLifecyclePluginInterfaceSpec", "onMailboxBootstrapCompletionAsync");
                        try {
                            ArrayList arrayList = new ArrayList(C2VR.A00(c2vr));
                            while (arrayList.size() < C2VR.A00(c2vr)) {
                                arrayList.add(null);
                            }
                            c1ye.A00();
                            atomicInteger.getAndIncrement();
                            c1ye.A05("messaging.msys.lifecycle.lifecycle.MsysLifecyclePluginInterfaceSpec", "onMailboxBootstrapCompletion");
                            try {
                                if (!C2VR.A0B(c2vr)) {
                                    if (C2VR.A0J(c2vr)) {
                                    }
                                    if (C2VR.A0E(c2vr)) {
                                    }
                                    if (C2VR.A0F(c2vr)) {
                                    }
                                    if (C2VR.A0H(c2vr)) {
                                    }
                                    if (C2VR.A0C(c2vr)) {
                                    }
                                    if (C2VR.A0G(c2vr)) {
                                    }
                                    if (C2VR.A07(c2vr)) {
                                    }
                                    if (C2VR.A05(c2vr)) {
                                    }
                                    if (C2VR.A0I(c2vr)) {
                                    }
                                    if (C2VR.A06(c2vr)) {
                                    }
                                    if (C2VR.A02(c2vr)) {
                                    }
                                    A00(fbUserSession2, c2vr, c1ye, c1gi, mailbox, interfaceC90164IoA08, arrayList, atomicInteger, zAc4 ? 1 : 0);
                                    return;
                                }
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.msys.lifecycle.lifecycle.inboxtray.closeconnections.CloseConnectionsLoaderPluginImplementation", "onMailboxBootstrapCompletion");
                                try {
                                    final CloseConnectionsLoaderPluginImplementation closeConnectionsLoaderPluginImplementation = c2vr.A0A;
                                    C02M.A05("CloseConnectionsLoaderPluginImplementation.onMailboxBootstrapCompletion", -1690230115);
                                    try {
                                        ((ExecutorService) C272118f.A01(16414)).execute(new Runnable() { // from class: X.4Xg
                                            public static final String __redex_internal_original_name = "CloseConnectionsLoaderPluginImplementation$onMailboxBootstrapCompletion$1";

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                ((C57072h1) C273418w.A0D(closeConnectionsLoaderPluginImplementation.A00)).A00();
                                            }
                                        });
                                        C02M.A00(-2095632185);
                                        C18P.A18(c1ye);
                                        if (C2VR.A0J(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.tincan.tincanoverwamsys.clearnotification.msysnotificationinboxlifecycle.MsysNotificationInboxLifecycleImplementation", "onMailboxBootstrapCompletion");
                                            C0M4 c0m42 = c2vr.A0I.A01.A00;
                                            ((C52582Vs) c0m42.get()).A01(EnumC52592Vt.A02);
                                            ((C52582Vs) c0m42.get()).A01(EnumC52592Vt.A04);
                                            ((C52582Vs) c0m42.get()).A01(EnumC52592Vt.A03);
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        }
                                        if (C2VR.A0E(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.msys.lifecycle.lifecycle.syncstate.MsysLifecycleSyncStateTrackerPluginImplementation", "onMailboxBootstrapCompletion");
                                            C2Vv c2Vv = (C2Vv) AbstractC29061Hl.A06(c2vr.A0D.A00, 68385);
                                            synchronized (c2Vv) {
                                                try {
                                                    c2Vv.A02.A00.get();
                                                    FbUserSession fbUserSession3 = c2Vv.A01;
                                                    MessengerPerUserMsysMailbox messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) AbstractC29061Hl.A06(fbUserSession3, 16585);
                                                    List listA01 = ((C50332Jo) AbstractC29061Hl.A06(fbUserSession3, 68384)).A01();
                                                    C2Vw c2Vw = (C2Vw) c2Vv.A04.A00.get();
                                                    listA01.contains(1);
                                                    c2Vw.A00.A00.get();
                                                    C2Vx c2Vx = new C2Vx(messengerPerUserMsysMailbox);
                                                    c2Vv.A00 = c2Vx;
                                                    C2Vz c2Vz = new InterfaceC76403fG() { // from class: X.2Vz
                                                        public C2Vz() {
                                                        }

                                                        @Override // p000X.InterfaceC76403fG
                                                        public void BnA(long j2, long j3, long j4, long j5) {
                                                            List list = ((C54142bD) c2Vv.A03.A00.get()).A00;
                                                            synchronized (list) {
                                                                Iterator it = list.iterator();
                                                                while (it.hasNext()) {
                                                                    ((C4M4) it.next()).BnA(j2, j3, j4, j5);
                                                                }
                                                            }
                                                        }

                                                        @Override // p000X.InterfaceC76403fG
                                                        public void BnB() {
                                                            List list = ((C54142bD) c2Vv.A03.A00.get()).A00;
                                                            synchronized (list) {
                                                                Iterator it = list.iterator();
                                                                while (it.hasNext()) {
                                                                    ((C4M4) it.next()).BnB();
                                                                }
                                                            }
                                                        }

                                                        @Override // p000X.InterfaceC76403fG
                                                        public void CZ3(int i4) {
                                                            List list;
                                                            int i5;
                                                            C2Vv c2Vv2 = c2Vv;
                                                            if (i4 == 1) {
                                                                C2Vx c2Vx2 = c2Vv2.A00;
                                                                C2YX c2yxA00 = c2Vx2 != null ? c2Vx2.A00(1) : null;
                                                                int i6 = 0;
                                                                if (c2yxA00 != null) {
                                                                    synchronized (c2yxA00) {
                                                                        i5 = c2yxA00.A00;
                                                                    }
                                                                    synchronized (c2yxA00) {
                                                                        i6 = c2yxA00.A01;
                                                                    }
                                                                } else {
                                                                    i5 = 0;
                                                                }
                                                                ((C2Vw) c2Vv2.A04.A00.get()).A00.A00.get();
                                                                List list2 = ((C54142bD) c2Vv2.A03.A00.get()).A00;
                                                                synchronized (list2) {
                                                                    Iterator it = list2.iterator();
                                                                    while (it.hasNext()) {
                                                                        ((C4M4) it.next()).CDe(i5, i6);
                                                                    }
                                                                }
                                                                C54152bE c54152bE = (C54152bE) c2Vv2.A05.A00.get();
                                                                list = c54152bE.A02;
                                                                synchronized (list) {
                                                                    c54152bE.A00++;
                                                                    Iterator it2 = list.iterator();
                                                                    if (it2.hasNext()) {
                                                                        it2.next();
                                                                        throw AnonymousClass001.A0R("onMailboxSyncCompleted");
                                                                    }
                                                                }
                                                            } else {
                                                                ((C2Vw) c2Vv2.A04.A00.get()).A00.A00.get();
                                                                list = ((C54142bD) c2Vv2.A03.A00.get()).A00;
                                                                synchronized (list) {
                                                                    Iterator it3 = list.iterator();
                                                                    while (it3.hasNext()) {
                                                                        ((C4M4) it3.next()).CHj(i4);
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        @Override // p000X.InterfaceC76403fG
                                                        public void CZ4(int i4, boolean z4) {
                                                            int i5;
                                                            C2YX c2yxA00;
                                                            C2Vv c2Vv2 = c2Vv;
                                                            synchronized (MPLSyncMonitor.class) {
                                                                if (!MPLSyncMonitor.isFirstSyncInitiated) {
                                                                    MPLSyncMonitor.isFirstSyncInitiated = true;
                                                                    List<C3IS> list = MPLSyncMonitor.delayedSyncMonitorRequests;
                                                                    for (C3IS c3is : list) {
                                                                        Integer num = c3is.A02;
                                                                        if (num == null) {
                                                                            MPLSyncMonitor.syncMonitorStartForegroundTTRC(c3is.A01, c3is.A00, c3is.A04, c3is.A03, false);
                                                                        } else {
                                                                            MPLSyncMonitor.syncMonitorStartSingleQueryTTRC(c3is.A01, c3is.A00, num.intValue(), c3is.A04, c3is.A03, false);
                                                                        }
                                                                    }
                                                                    list.clear();
                                                                }
                                                            }
                                                            if (i4 == 1) {
                                                                C273418w.A0G(c2Vv2.A02);
                                                                C2Vx c2Vx2 = c2Vv2.A00;
                                                                if (c2Vx2 == null || (c2yxA00 = c2Vx2.A00(1)) == null) {
                                                                    i5 = 0;
                                                                } else {
                                                                    synchronized (c2yxA00) {
                                                                        i5 = c2yxA00.A02;
                                                                    }
                                                                }
                                                                C273418w.A0G(((C2Vw) C273418w.A0D(c2Vv2.A04)).A00);
                                                                List list2 = ((C54142bD) C273418w.A0D(c2Vv2.A03)).A00;
                                                                synchronized (list2) {
                                                                    Iterator it = list2.iterator();
                                                                    while (it.hasNext()) {
                                                                        ((C4M4) it.next()).CDf(z4, i5);
                                                                    }
                                                                }
                                                                C54152bE c54152bE = (C54152bE) C273418w.A0D(c2Vv2.A05);
                                                                C2Vv.A06.get(Integer.valueOf(i5));
                                                                List list3 = c54152bE.A02;
                                                                synchronized (list3) {
                                                                    c54152bE.A01++;
                                                                    c54152bE.A00 = 0;
                                                                    Iterator it2 = list3.iterator();
                                                                    if (it2.hasNext()) {
                                                                        it2.next();
                                                                        throw AnonymousClass001.A0R("onMailboxSyncStarted");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        @Override // p000X.InterfaceC76403fG
                                                        public void CZ5(int i4) {
                                                        }
                                                    };
                                                    synchronized (c2Vx) {
                                                        c2Vx.A01(c2Vz, mailbox.getAccountSession());
                                                    }
                                                } catch (Throwable th4) {
                                                    throw th4;
                                                }
                                            }
                                            long j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        if (C2VR.A0F(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.msys.lifecycle.lifecycle.transports.TransportTaskDispatcherPluginImplementation", "onMailboxBootstrapCompletion");
                                            C2W3 c2w3 = (C2W3) AbstractC29061Hl.A06(c2vr.A0E.A00, 16798);
                                            if (!c2w3.A00) {
                                                Iterator it = AbstractC272018e.A0A(16457).iterator();
                                                if (it.hasNext()) {
                                                    it.next();
                                                    throw AnonymousClass001.A0R("isEnabled");
                                                }
                                                HashMap map = c2w3.A02;
                                                c2w3.A00 = map.size() > 0;
                                                Iterator it2 = map.values().iterator();
                                                if (it2.hasNext()) {
                                                    it2.next();
                                                    throw AnonymousClass001.A0R("initialize");
                                                }
                                            }
                                            long j3 = c1ye.A00;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, 820237276);
                                            }
                                        }
                                        if (C2VR.A0H(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.msys.pushnotifications.notifications.lifecycle.MsysPushNotificationHandlerPluginImplementation", "onMailboxBootstrapCompletion");
                                            MsysPushNotificationHandlerPluginImplementation msysPushNotificationHandlerPluginImplementation = c2vr.A0G;
                                            C272118f.A01(67387);
                                            C271918d c271918d = new C271918d(67523);
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159148134705733L) || ((C30341Nf) c271918d.get()).A0E()) {
                                                C23K c23k = (C23K) msysPushNotificationHandlerPluginImplementation.A01.A00.get();
                                                C0M4 c0m43 = msysPushNotificationHandlerPluginImplementation.A02.A00;
                                                c23k.A00((C2W7) c0m43.get());
                                                mailbox.getAccountSession().getSessionedNotificationCenter().addObserver((C2W7) c0m43.get(), "MEMOfflineHandlingPreviewNotification", 1, null);
                                                mailbox.getAccountSession().getSessionedNotificationCenter().addObserver((C2W7) c0m43.get(), "MEMOfflineHandlingCompletionNotification", 1, null);
                                            }
                                            long j4 = c1ye.A00;
                                            if (Systrace.A0F(j4)) {
                                                C0CT.A00(j4, 820237276);
                                            }
                                        }
                                        if (C2VR.A0C(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.msys.lifecycle.lifecycle.notifications.MsysNotificationHandlerPluginImplementation", "onMailboxBootstrapCompletion");
                                            MsysNotificationHandlerPluginImplementation msysNotificationHandlerPluginImplementation = c2vr.A0B;
                                            AbstractC272018e.A05(131336);
                                            FbUserSession fbUserSession4 = msysNotificationHandlerPluginImplementation.A00;
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314743057556239L)) {
                                                MsysNotificationHandlerPluginImplementation.A00(msysNotificationHandlerPluginImplementation, ((C2W9) AbstractC29061Hl.A06(fbUserSession4, 68008)).A07);
                                            }
                                            C0M4 c0m44 = msysNotificationHandlerPluginImplementation.A04.A00;
                                            if (((NotifSettingsUpdateHandler) c0m44.get()).A01()) {
                                                MsysNotificationHandlerPluginImplementation.A00(msysNotificationHandlerPluginImplementation, new C63712uX(fbUserSession4, (NotifSettingsUpdateHandler) c0m44.get()));
                                            }
                                            MsysNotificationHandlerPluginImplementation.A00(msysNotificationHandlerPluginImplementation, ((C2WD) AbstractC29061Hl.A06(fbUserSession4, 68044)).A04);
                                            MsysNotificationHandlerPluginImplementation.A00(msysNotificationHandlerPluginImplementation, ((C2WE) msysNotificationHandlerPluginImplementation.A01.A00.get()).A0B);
                                            C51482Pr c51482Pr = (C51482Pr) AbstractC29061Hl.A06(fbUserSession4, 16788);
                                            c51482Pr.A02();
                                            InterfaceC76223ei interfaceC76223ei = c51482Pr.A04;
                                            C24750yX.A0C(interfaceC76223ei);
                                            MsysNotificationHandlerPluginImplementation.A00(msysNotificationHandlerPluginImplementation, interfaceC76223ei);
                                            C0M4 c0m45 = msysNotificationHandlerPluginImplementation.A03.A00;
                                            c0m45.get();
                                            MsysNotificationHandlerPluginImplementation.A00(msysNotificationHandlerPluginImplementation, ((C2WG) c0m45.get()).A01);
                                            if (!((C21G) msysNotificationHandlerPluginImplementation.A06.A00.get()).A02()) {
                                                MsysNotificationHandlerPluginImplementation.A00(msysNotificationHandlerPluginImplementation, ((C2OI) msysNotificationHandlerPluginImplementation.A05.A00.get()).A05);
                                            }
                                            MsysNotificationHandlerPluginImplementation.A00(msysNotificationHandlerPluginImplementation, ((C2WJ) ((C2WI) AbstractC272018e.A05(65882)).A00.A00.get()).A05);
                                            long j5 = c1ye.A00;
                                            if (Systrace.A0F(j5)) {
                                                C0CT.A00(j5, 820237276);
                                            }
                                        }
                                        if (C2VR.A0G(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.msys.lifecycle.lifecycle.userprefs.UserPrefsMsysLifecyclePluginImplementation", "onMailboxBootstrapCompletion");
                                            C2Vc c2Vc = c2vr.A0F.A00;
                                            ((C52642Wd) c2Vc.A01.A00.get()).A00();
                                            ((C52662Wf) c2Vc.A00.A00.get()).A00();
                                            ((C52682Wi) c2Vc.A02.A00.get()).A00();
                                            ((C23K) c2Vc.A03.A00.get()).A00(c2Vc.A04);
                                            long j6 = c1ye.A00;
                                            if (Systrace.A0F(j6)) {
                                                C0CT.A00(j6, 820237276);
                                            }
                                        }
                                        if (C2VR.A07(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.msys.lifecycle.lifecycle.errorhandling.ErrorHandlingImplementation", "onMailboxBootstrapCompletion");
                                            ErrorHandlingImplementation errorHandlingImplementation = c2vr.A06;
                                            C272118f.A01(67387);
                                            FbUserSession fbUserSession5 = errorHandlingImplementation.A00;
                                            C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(fbUserSession5, 16585);
                                            C271918d c271918d2 = new C271918d(67523);
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159148134705733L) || ((C30341Nf) c271918d2.get()).A0E()) {
                                                InterfaceC76223ei interfaceC76223ei2 = ((C37761kA) AbstractC29061Hl.A06(fbUserSession5, 16681)).A02;
                                                C24750yX.A0C(interfaceC76223ei2);
                                                AbstractC45281yp.A00(interfaceC76223ei2, c4gj);
                                            }
                                            InterfaceC76223ei interfaceC76223ei3 = ((C52702Wk) AbstractC29061Hl.A06(fbUserSession5, 16799)).A02;
                                            C24750yX.A0C(interfaceC76223ei3);
                                            AbstractC45281yp.A00(interfaceC76223ei3, c4gj);
                                            long j7 = c1ye.A00;
                                            if (Systrace.A0F(j7)) {
                                                C0CT.A00(j7, 820237276);
                                            }
                                        }
                                        if (C2VR.A05(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.msys.lifecycle.lifecycle.communitymessaging.communitycapabilities.CommunityCapabilitiesCheckerPluginImplementation", "onMailboxBootstrapCompletion");
                                            C52712Wn c52712Wn = (C52712Wn) c2vr.A04.A00.A00.get();
                                            ((C52722Wo) c52712Wn.A02.A00.get()).A00(new C52732Wp(c52712Wn));
                                            long j8 = c1ye.A00;
                                            if (Systrace.A0F(j8)) {
                                                C0CT.A00(j8, 820237276);
                                            }
                                        }
                                        if (C2VR.A0I(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04(C18M.A00(1595), "onMailboxBootstrapCompletion");
                                            CMCDPeriodicDataUpdateImplementation cMCDPeriodicDataUpdateImplementation = c2vr.A0H;
                                            cMCDPeriodicDataUpdateImplementation.A00.post(cMCDPeriodicDataUpdateImplementation.A03);
                                        }
                                        if (C2VR.A06(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.msys.lifecycle.lifecycle.encryptedbackups.EncryptedBackupsTraceConfigPluginImplementation", "onMailboxBootstrapCompletion");
                                            EncryptedBackupsTraceConfigPluginImplementation encryptedBackupsTraceConfigPluginImplementation = c2vr.A05;
                                            InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                                            C0M4 c0m46 = encryptedBackupsTraceConfigPluginImplementation.A00.A00;
                                            c0m46.get();
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA082;
                                            TraceLogger.addConfig(72, (int) mobileConfigUnsafeContext.AxI(36598202312102262L), (int) mobileConfigUnsafeContext.AxI(36598202312036725L), (int) mobileConfigUnsafeContext.AxI(36598202312692092L));
                                            c0m46.get();
                                            TraceLogger.addConfig(81, (int) mobileConfigUnsafeContext.AxI(36598202312495481L), (int) mobileConfigUnsafeContext.AxI(36598202312429944L), (int) mobileConfigUnsafeContext.AxI(36598202312364407L));
                                            c0m46.get();
                                            TraceLogger.addConfig(82, (int) mobileConfigUnsafeContext.AxI(36598202312823166L), (int) mobileConfigUnsafeContext.AxI(36598202312888703L), (int) mobileConfigUnsafeContext.AxI(36598202312954240L));
                                            long j9 = c1ye.A00;
                                            if (Systrace.A0F(j9)) {
                                                C0CT.A00(j9, 820237276);
                                            }
                                        }
                                        if (C2VR.A02(c2vr)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.mobileconfig.mcinfra.lifecycleinit.GroupMobileConfigLifecycleInit", "onMailboxBootstrapCompletion");
                                            C2X2 c2x2 = (C2X2) AbstractC29061Hl.A06(c2vr.A01.A00, 67357);
                                            C02M.A05("GroupMCInitObserver.initialize", -311973410);
                                            try {
                                                if (c2x2.A09.getAndSet(true)) {
                                                    i3 = 670683368;
                                                } else {
                                                    c2x2.A03.A00.get();
                                                    if (BackgroundStartupDetector.Companion.A07()) {
                                                        i3 = 2041825087;
                                                    } else {
                                                        c2x2.A01();
                                                        i3 = 1525479086;
                                                    }
                                                }
                                                C02M.A00(i3);
                                                long j10 = c1ye.A00;
                                                if (Systrace.A0F(j10)) {
                                                    C0CT.A00(j10, 820237276);
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                i2 = 367811658;
                                            }
                                        }
                                        A00(fbUserSession2, c2vr, c1ye, c1gi, mailbox, interfaceC90164IoA08, arrayList, atomicInteger, zAc4 ? 1 : 0);
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        i2 = 2049892615;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                                C02M.A00(i2);
                                throw th;
                            } finally {
                                C18P.A18(c1ye);
                            }
                        } catch (Throwable th7) {
                            c1ye.A00();
                            throw th7;
                        }
                    }
                });
                i = -1581342635;
            } catch (IllegalStateException e) {
                C18960nH.A0H("MessengerMsysBootstrap", "cannot bootstrap msys, probably the user is logged-out.", e);
                i = -1499616397;
            }
            C02M.A00(i);
            C1X6 c1x6 = new C1X6((C4GJ) C1C7.A04(fbUserSession, 16585));
            C0M4 c0m42 = this.A09;
            c0m42.get();
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
            FbUserSession fbUserSession2 = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318707312244798L)) {
                try {
                    File fileBOo = this.A0B.BOo(1338086737);
                    if (fileBOo.exists()) {
                        if (!fileBOo.isDirectory()) {
                            fileBOo.delete();
                        }
                        canonicalPath = fileBOo.getCanonicalPath();
                        c0m42.get();
                        Context contextA002 = FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA002);
                        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552));
                        lValueOf = Long.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36600182289011948L));
                        interfaceExecutorC879147rARm = c1x6.mMailboxApiHandleMetaProvider.ARm(0);
                        mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                        if (!interfaceExecutorC879147rARm.CtE(new C56228Ryc(c1x6, lValueOf, mailboxFutureImpl, canonicalPath, 3))) {
                            mailboxFutureImpl.cancel(false);
                        }
                    }
                    fileBOo.mkdirs();
                    canonicalPath = fileBOo.getCanonicalPath();
                    c0m42.get();
                    if (FbInjector.A02 != null) {
                    }
                    C24750yX.A0C(contextA002);
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552));
                    lValueOf = Long.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36600182289011948L));
                    interfaceExecutorC879147rARm = c1x6.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                    if (!interfaceExecutorC879147rARm.CtE(new C56228Ryc(c1x6, lValueOf, mailboxFutureImpl, canonicalPath, 3))) {
                    }
                } catch (IOException e2) {
                    C18960nH.A0H("MessengerMsysBootstrap", "Exception during MailboxSDKTransport setup", e2);
                }
            }
        }
    }

    public boolean A01(FbUserSession fbUserSession) {
        this.A07.get();
        return ((C4GJ) C1C7.A04(fbUserSession, 16585)).A05();
    }
}
