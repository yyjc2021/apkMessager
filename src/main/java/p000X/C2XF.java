package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.FailedToSendMessageNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messenger.notification.engine.MSGNotificationEngineContext;
import com.facebook.messenger.notification.engine.MSGNotificationEngineSyncPathIntegrator;
import com.facebook.messenger.notification.engine.MSGNotificationEngineValueProvider;
import com.facebook.messenger.notification.engine.MSGOpenPathRenderedNotification;
import com.facebook.messenger.notification.engine.NotificationEngineValueProviderGetterCompletionCallback;
import com.facebook.messenger.notification.engine.NotificationEngineValueType;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mci.Execution;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.2XF */
/* loaded from: classes2.dex */
public final class C2XF {
    public final C1Ae A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public MSGNotificationEngineSyncPathIntegrator syncPathIntegrator;

    public C2XF(C1Ae c1Ae) {
        this.A00 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A02 = C273318u.A03(interfaceC76673fl, 82156);
        this.A04 = C273318u.A03(interfaceC76673fl, 82979);
        C273318u.A03(interfaceC76673fl, 98781);
        this.A03 = C273318u.A03(interfaceC76673fl, 81962);
        this.A05 = C273518x.A00(68727);
        this.A01 = C273318u.A03(interfaceC76673fl, 98780);
    }

    public static final void A00(final FbUserSession fbUserSession, final C2XF c2xf, final Mailbox mailbox) {
        int i;
        C02M.A05("NotificationEngineMsysOpenPathIntegrator.startImpl", -1474078703);
        try {
            if (c2xf.syncPathIntegrator != null) {
                i = -1080992364;
            } else {
                final InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.4bC
                    public static final String __redex_internal_original_name = "NotificationEngineMsysOpenPathIntegrator$startImpl$1";

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("Messenger Notification Engine Msys Sync Path Integrator Start");
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                        if (!mobileConfigUnsafeContext.Ac4(36316881952976614L)) {
                            C02M.A05("NotificationEngineOpenPathIntegrator.start", 311237759);
                        }
                        final C2XF c2xf2 = c2xf;
                        C94334bD c94334bD = (C94334bD) c2xf2.A05.A00.get();
                        c94334bD.A00.setEnabled(c94334bD.A01);
                        C94584bh c94584bh = (C94584bh) c2xf2.A03.A00.get();
                        final FbUserSession fbUserSession2 = fbUserSession;
                        MSGNotificationEngineValueProvider mSGNotificationEngineValueProvider = new MSGNotificationEngineValueProvider();
                        List<InterfaceC165377nr> list = c94584bh.A06;
                        List<InterfaceC165387ns> list2 = c94584bh.A07;
                        mSGNotificationEngineValueProvider.registerGetter("context.os", NotificationEngineValueType.NOTIFICATION_ENGINE_VALUE_TYPE_STRING, new MSGNotificationEngineValueProvider.ProviderGetterCallback() { // from class: X.4bv
                            @Override // com.facebook.messenger.notification.engine.MSGNotificationEngineValueProvider.ProviderGetterCallback
                            public final void getValueForKey(MSGNotificationEngineContext mSGNotificationEngineContext, String str, NotificationEngineValueProviderGetterCompletionCallback notificationEngineValueProviderGetterCompletionCallback) {
                                AbstractC93754aD.A1K(mSGNotificationEngineContext, notificationEngineValueProviderGetterCompletionCallback);
                                notificationEngineValueProviderGetterCompletionCallback.success(mSGNotificationEngineContext, "android");
                            }
                        });
                        for (InterfaceC165377nr interfaceC165377nr : list) {
                            mSGNotificationEngineValueProvider.registerGetter(interfaceC165377nr.Av1(), interfaceC165377nr.BMn(), interfaceC165377nr);
                        }
                        for (InterfaceC165387ns interfaceC165387ns : list2) {
                            mSGNotificationEngineValueProvider.registerSetter(interfaceC165387ns.Av1(), NotificationEngineValueType.NOTIFICATION_ENGINE_VALUE_TYPE_STRING, interfaceC165387ns);
                        }
                        MSGNotificationEngineSyncPathIntegrator.MSGNotificationEngineOpenPathIntegratorCallback mSGNotificationEngineOpenPathIntegratorCallback = new MSGNotificationEngineSyncPathIntegrator.MSGNotificationEngineOpenPathIntegratorCallback() { // from class: X.4bw
                            @Override // com.facebook.messenger.notification.engine.MSGNotificationEngineSyncPathIntegrator.MSGNotificationEngineOpenPathIntegratorCallback
                            public void onNotification(final MSGOpenPathRenderedNotification mSGOpenPathRenderedNotification) {
                                C24750yX.A0G(mSGOpenPathRenderedNotification, 0);
                                C272118f.A01(68118);
                                final FbUserSession fbUserSession3 = fbUserSession2;
                                if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession3, 0), 72342062607638711L)) {
                                    c2xf2.A01(fbUserSession3, mSGOpenPathRenderedNotification);
                                    return;
                                }
                                Executor executorA1F = AbstractC93734aB.A1F(16397);
                                final C2XF c2xf3 = c2xf2;
                                executorA1F.execute(new Runnable() { // from class: X.3Z6
                                    public static final String __redex_internal_original_name = "NotificationEngineMsysOpenPathIntegrator$startImpl$1$run$integratorCallback$1$onNotification$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c2xf3.A01(fbUserSession3, mSGOpenPathRenderedNotification);
                                    }
                                });
                            }
                        };
                        c2xf2.A01.A00.get();
                        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36316881957826313L);
                        Mailbox mailbox2 = mailbox;
                        C24750yX.A0G(mailbox2, 4);
                        c2xf2.syncPathIntegrator = new MSGNotificationEngineSyncPathIntegrator(false, false, zAc4, mSGNotificationEngineValueProvider, mailbox2, mSGNotificationEngineOpenPathIntegratorCallback);
                        C0M4 c0m4 = ((C94434bS) c2xf2.A04.A00.get()).A00.A00;
                        c0m4.get();
                        c0m4.get();
                        mSGNotificationEngineValueProvider.registerGetter("context.enableEngineAnnotation", NotificationEngineValueType.NOTIFICATION_ENGINE_VALUE_TYPE_BOOLEAN, (C94654bz) c0m4.get());
                        if (mobileConfigUnsafeContext.Ac4(36316881952976614L)) {
                            return;
                        }
                        C02M.A00(586841702);
                    }
                }, 0, 0L, false);
                i = 345732997;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-2056537938);
            throw th;
        }
    }

    public final void A01(FbUserSession fbUserSession, MSGOpenPathRenderedNotification mSGOpenPathRenderedNotification) {
        C273418w.A0G(this.A02);
        boolean isGroupThread = mSGOpenPathRenderedNotification.getIsGroupThread();
        C94574bg.A00(fbUserSession, mSGOpenPathRenderedNotification.getThreadKey(), mSGOpenPathRenderedNotification.getThreadType(), isGroupThread, mSGOpenPathRenderedNotification.getIsSecureMessage());
        C0M4 c0m4 = this.A03.A00;
        c0m4.get();
        mSGOpenPathRenderedNotification.getNotificationId();
        mSGOpenPathRenderedNotification.getMessageId();
        mSGOpenPathRenderedNotification.getChannelType();
        C94334bD c94334bD = (C94334bD) C273418w.A0D(this.A05);
        String messageId = mSGOpenPathRenderedNotification.getMessageId();
        Long notifType = mSGOpenPathRenderedNotification.getNotifType();
        String notificationId = mSGOpenPathRenderedNotification.getNotificationId();
        if (c94334bD.A01 && messageId != null && messageId.length() != 0 && notifType != null) {
            c94334bD.A00.markSynced(messageId, (int) notifType.longValue(), notificationId);
        }
        C94584bh c94584bh = (C94584bh) c0m4.get();
        Long notifType2 = mSGOpenPathRenderedNotification.getNotifType();
        if (notifType2 == null || notifType2.longValue() != 67) {
            NewMessageNotification newMessageNotificationA00 = c94584bh.A01.A00(mSGOpenPathRenderedNotification);
            C82823sl.A07(c94584bh.A03, ((MessagingNotification) newMessageNotificationA00).A03, "notif_engine_openpath_integrator", null);
            c94584bh.A02.A02(C0RG.A0C, "open_message", mSGOpenPathRenderedNotification.getMessageId(), mSGOpenPathRenderedNotification.getNotificationId(), "Ready to delegate notification client to notify message");
            c94584bh.A05.BmW(newMessageNotificationA00);
            return;
        }
        boolean isGroupThread2 = mSGOpenPathRenderedNotification.getIsGroupThread();
        ThreadKey threadKeyA00 = C94574bg.A00(fbUserSession, mSGOpenPathRenderedNotification.getThreadKey(), C18O.A0Z(), isGroupThread2, mSGOpenPathRenderedNotification.getIsSecureMessage());
        if (threadKeyA00 == null) {
            throw AnonymousClass001.A0O();
        }
        c94584bh.A05.Blq(new FailedToSendMessageNotification(threadKeyA00, C4IE.A06));
    }
}
