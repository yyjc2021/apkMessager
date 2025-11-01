package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.os.Binder;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.prefs.notifications.NotificationPrefsSyncService;
import com.facebook.messaging.universallinks.receiver.InstallReferrerFetchJobIntentService;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.adm.ADMService;
import com.facebook.push.fcm.FcmRegistrarFbJobIntentService;
import com.facebook.push.negativefeedback.PushNegativeFeedbackFbJobIntentService;
import com.facebook.push.registration.RegistrarHelperService;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.L7e */
/* loaded from: classes9.dex */
public abstract class AbstractServiceC44822L7e extends AbstractServiceC21140rA implements InterfaceC058803j, C1Ee {
    public QuickPerformanceLogger A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final AnonymousClass071 A04;
    public final C0M4 A05;

    public AbstractServiceC44822L7e(String str) {
        C24750yX.A0G(str, 1);
        this.A04 = new AnonymousClass071();
        this.A01 = C273318u.A00(101356);
        this.A03 = AbstractC36436HSr.A0f(this);
        C18U c18u = FbInjector.A00;
        C24750yX.A0C(c18u);
        this.A05 = c18u;
        this.A02 = AbstractC165607oQ.A0O();
    }

    @Override // p000X.C0T4
    public boolean A06() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x003f A[Catch: Exception -> 0x0042, all -> 0x0069, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0042, blocks: (B:45:0x0026, B:48:0x003f), top: B:72:0x0026, outer: #3 }] */
    @Override // p000X.AbstractServiceC21140rA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(Intent intent) {
        InterfaceC90984Mo interfaceC90984MoCjs;
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(43712513, "handle-intent");
        }
        C02M.A07("FbJobIntentService[%s].onSecuredHandleIntent", AnonymousClass001.A0X(this), -700529636);
        try {
            AbstractC13400bm.A00(EnumC275419y.A06.androidThreadPriority, 2033683618);
            if (intent != null) {
                try {
                    if (intent.hasExtra("overridden_viewer_context")) {
                        interfaceC90984MoCjs = ((InterfaceC90234Iy) C273418w.A0D(this.A03)).Cjs((ViewerContext) intent.getParcelableExtra("overridden_viewer_context"));
                    } else {
                        interfaceC90984MoCjs = InterfaceC90984Mo.A01;
                    }
                } catch (Exception e) {
                    C273418w.A06(this.A02).softReport("cant_get_overriden_viewer_context", e);
                    interfaceC90984MoCjs = InterfaceC90984Mo.A01;
                }
            }
            try {
                A09(intent);
            } finally {
                try {
                    interfaceC90984MoCjs.close();
                    C02M.A00(1431465546);
                } finally {
                }
            }
            interfaceC90984MoCjs.close();
            C02M.A00(1431465546);
        } catch (Throwable th) {
            C02M.A00(-1808913681);
            throw th;
        }
    }

    public void A08() {
        if (this instanceof InstallReferrerFetchJobIntentService) {
            InstallReferrerFetchJobIntentService installReferrerFetchJobIntentService = (InstallReferrerFetchJobIntentService) this;
            installReferrerFetchJobIntentService.A01 = C18N.A0L();
            installReferrerFetchJobIntentService.A02 = (C47781Mo9) AbstractC272018e.A05(132557);
        } else {
            if (this instanceof RegistrarHelperService) {
                AbstractC33001b8.A00(this);
                return;
            }
            if (this instanceof NotificationPrefsSyncService) {
                return;
            }
            if (this instanceof PushNegativeFeedbackFbJobIntentService) {
                PushNegativeFeedbackFbJobIntentService pushNegativeFeedbackFbJobIntentService = (PushNegativeFeedbackFbJobIntentService) this;
                pushNegativeFeedbackFbJobIntentService.A00 = AbstractC44811L6q.A0D();
                pushNegativeFeedbackFbJobIntentService.A01 = AbstractC22352AkD.A0J(pushNegativeFeedbackFbJobIntentService, 131436);
            } else {
                if (this instanceof FcmRegistrarFbJobIntentService) {
                    return;
                }
                ADMService aDMService = (ADMService) this;
                aDMService.A00 = ((C32141Yf) aDMService.A02.get()).A01(EnumC32161Yh.ADM);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:498:0x04ed A[Catch: all -> 0x0506, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0506, blocks: (B:390:0x029e, B:392:0x02a4, B:394:0x02ac, B:396:0x02ba, B:398:0x02e3, B:400:0x02e9, B:402:0x0305, B:403:0x0308, B:498:0x04ed, B:406:0x0338, B:404:0x031c), top: B:516:0x029e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(Intent intent) throws PackageManager.NameNotFoundException {
        C0M4 c0m4;
        StringBuilder sbA0n;
        String str;
        C47781Mo9 c47781Mo9;
        ServiceInfo serviceInfo;
        String str2;
        Class<RegistrarHelperService> cls;
        String strA00;
        if (this instanceof RegistrarHelperService) {
            RegistrarHelperService registrarHelperService = (RegistrarHelperService) this;
            if (intent == null) {
                cls = RegistrarHelperService.class;
                strA00 = AbstractC22351AkC.A00(567);
            } else {
                String stringExtra = intent.getStringExtra("serviceType");
                if (stringExtra != null) {
                    try {
                        EnumC32161Yh enumC32161YhValueOf = EnumC32161Yh.valueOf(stringExtra);
                        if (((C83233tX) registrarHelperService.A00.get()).A05(enumC32161YhValueOf)) {
                            InterfaceC50539OXn interfaceC50539OXnA00 = ((L8V) registrarHelperService.A01.get()).A00(enumC32161YhValueOf);
                            if (interfaceC50539OXnA00 == null) {
                                throw AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("Illegal ServiceType %s", enumC32161YhValueOf));
                            }
                            interfaceC50539OXnA00.Cm4(AbstractC93754aD.A0N(registrarHelperService));
                            return;
                        }
                        return;
                    } catch (IllegalArgumentException e) {
                        C18960nH.A08(RegistrarHelperService.class, "Failed to convert serviceType=%s", e, stringExtra);
                        return;
                    }
                }
                cls = RegistrarHelperService.class;
                strA00 = "serviceTypeString is null";
            }
            C18960nH.A02(cls, strA00);
            return;
        }
        if (this instanceof InstallReferrerFetchJobIntentService) {
            InstallReferrerFetchJobIntentService installReferrerFetchJobIntentService = (InstallReferrerFetchJobIntentService) this;
            C24750yX.A0F(intent);
            Parcelable parcelableExtra = intent.getParcelableExtra("extra_result_receiver");
            if (parcelableExtra == null) {
                throw AnonymousClass001.A0O();
            }
            installReferrerFetchJobIntentService.A00 = (ResultReceiver) parcelableExtra;
            FbUserSession fbUserSessionA0K = C18P.A0K();
            C47781Mo9 c47781Mo92 = installReferrerFetchJobIntentService.A02;
            if (c47781Mo92 == null) {
                throw AnonymousClass001.A0O();
            }
            C273418w.A0C(c47781Mo92.A00).markerStart(22749031);
            C48081MtI c48081MtI = new C48081MtI();
            c48081MtI.A00 = 0;
            c48081MtI.A01 = installReferrerFetchJobIntentService.getApplicationContext();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            try {
                C48344Mzh c48344Mzh = new C48344Mzh(c48081MtI, fbUserSessionA0K, installReferrerFetchJobIntentService);
                int i = c48081MtI.A00;
                if (i == 2 && c48081MtI.A03 != null && c48081MtI.A02 != null) {
                    c48344Mzh.A00();
                    return;
                }
                if (i == 1) {
                    str2 = "Client is already in the process of connecting to the service.";
                } else {
                    if (i != 3) {
                        c48081MtI.A02 = new NR5(c48081MtI, c48344Mzh);
                        Intent intentA08 = AnonymousClass001.A08("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                        AbstractC44811L6q.A0u(intentA08, "com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService");
                        Context context = c48081MtI.A01;
                        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intentA08, 0);
                        if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty() && (serviceInfo = listQueryIntentServices.get(0).serviceInfo) != null) {
                            String str3 = ((PackageItemInfo) serviceInfo).packageName;
                            String str4 = ((PackageItemInfo) serviceInfo).name;
                            if ("com.android.vending".equals(str3) && str4 != null) {
                                try {
                                    if (c48081MtI.A01.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                                        if (context.bindService(new Intent(intentA08), c48081MtI.A02, 1)) {
                                            return;
                                        }
                                        AbstractC44813L6s.A1A("Connection to service is blocked.");
                                        c48081MtI.A00 = 0;
                                        return;
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                            }
                            AbstractC44813L6s.A1A("Play Store missing or incompatible. Version 8.3.73 or later required.");
                        }
                        c48081MtI.A00 = 0;
                        InstallReferrerFetchJobIntentService.A03(c48344Mzh.A02);
                        return;
                    }
                    str2 = "Client was already closed and can't be reused. Please create another instance.";
                }
                AbstractC44813L6s.A1A(str2);
                return;
            } catch (SecurityException e2) {
                InstallReferrerFetchJobIntentService.A03(installReferrerFetchJobIntentService);
                C18960nH.A0H("InstallReferrerFetchJobIntentService", "SecurityException thrown when binding to Play Store", e2);
                PackageManager packageManager = installReferrerFetchJobIntentService.getApplicationContext().getPackageManager();
                try {
                    if (packageManager == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    PackageInfo packageInfo = packageManager.getPackageInfo("com.android.vending", 128);
                    C47781Mo9 c47781Mo93 = installReferrerFetchJobIntentService.A02;
                    if (c47781Mo93 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C24750yX.A0F(packageInfo);
                    C273418w.A0C(c47781Mo93.A00).markerEnd(22749031, (short) 3);
                    return;
                } catch (PackageManager.NameNotFoundException e3) {
                    C18960nH.A0H("InstallReferrerFetchJobIntentService", "Play Store Package Not Found, should never happen", e3);
                    c47781Mo9 = installReferrerFetchJobIntentService.A02;
                    if (c47781Mo9 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C273418w.A0C(c47781Mo9.A00).markerEnd(22749031, (short) 3);
                    return;
                }
            } catch (RuntimeException unused2) {
                InstallReferrerFetchJobIntentService.A03(installReferrerFetchJobIntentService);
                c47781Mo9 = installReferrerFetchJobIntentService.A02;
                if (c47781Mo9 == null) {
                    throw AnonymousClass001.A0O();
                }
                C273418w.A0C(c47781Mo9.A00).markerEnd(22749031, (short) 3);
                return;
            }
        }
        if (this instanceof NotificationPrefsSyncService) {
            NotificationPrefsSyncService notificationPrefsSyncService = (NotificationPrefsSyncService) this;
            if (intent == null) {
                C18960nH.A0E("NotificationPrefsSyncService", "Received a null intent");
                return;
            }
            String action = intent.getAction();
            FbUserSession fbUserSessionA0K2 = C18P.A0K();
            Object objA06 = AbstractC29061Hl.A06(fbUserSessionA0K2, 131439);
            NLa nLa = (NLa) objA06;
            boolean zEquals = "NotificationsPrefsService.SYNC_THREAD_FROM_CLIENT".equals(action);
            String strA002 = AbstractC93724aA.A00(860);
            if (zEquals) {
                ThreadKey threadKeyA0T = ECG.A0T(intent.getStringExtra(strA002));
                if (threadKeyA0T != null) {
                    AbstractC22360AkL.A1B(notificationPrefsSyncService.A02, fbUserSessionA0K2);
                    threadKeyA0T.toString();
                    if (AbstractC93734aB.A11() != C02P.A0X) {
                        C1C7.A02(null, fbUserSessionA0K2, 131441);
                        return;
                    }
                    return;
                }
                sbA0n = AnonymousClass001.A0n("threadKey was ");
                sbA0n.append(intent.getStringExtra(strA002));
                str = " from intent when trying synchronizeThreadAfterClientChange";
            } else {
                if (!AbstractC93724aA.A00(810).equals(action)) {
                    if ("NotificationsPrefsService.SYNC_GLOBAL_FROM_CLIENT".equals(action)) {
                        C273418w.A0G(notificationPrefsSyncService.A01);
                        if (C40351pV.A01(fbUserSessionA0K2)) {
                            return;
                        }
                        C48693NKv c48693NKv = (C48693NKv) C273418w.A0D(notificationPrefsSyncService.A00);
                        C24750yX.A0G(fbUserSessionA0K2, 0);
                        if (c48693NKv.A05.BYw()) {
                            FbSharedPreferences fbSharedPreferences = c48693NKv.A0B.A01;
                            C28051Cd c28051Cd = C1DM.A3I;
                            NotificationSetting notificationSettingA00 = C2MM.A00(fbSharedPreferences.AxM(c28051Cd, 0L));
                            NotificationSetting notificationSettingA002 = C2MM.A00(fbSharedPreferences.AxM(C1DM.A4a, 0L));
                            synchronized (c48693NKv) {
                                if (c48693NKv.A04 == null && notificationSettingA00.A00() == notificationSettingA002.A00()) {
                                    return;
                                }
                                long jAxM = C273418w.A0B(c48693NKv.A07).AxM(c28051Cd, 0L);
                                NotificationSetting notificationSettingA003 = C2MM.A00(jAxM);
                                synchronized (c48693NKv) {
                                    if (c48693NKv.A04 == null) {
                                        c48693NKv.A04 = new C47935Mqm();
                                        c48693NKv.A01 = 4000L;
                                        AbstractC93754aD.A0z(c48693NKv.A09).schedule(new RunnableC50069OBh(fbUserSessionA0K2, c48693NKv), c48693NKv.A01, TimeUnit.MILLISECONDS);
                                    }
                                    C47935Mqm c47935Mqm = c48693NKv.A04;
                                    C24750yX.A0F(c47935Mqm);
                                    c47935Mqm.A01 = true;
                                    c47935Mqm.A00 = notificationSettingA003;
                                }
                                ((GQR) C273418w.A0D(c48693NKv.A08)).A02(fbUserSessionA0K2, jAxM);
                                return;
                            }
                        }
                        return;
                    }
                    if ("NotificationsPrefsService.SYNC_GLOBAL_FROM_SERVER".equals(action)) {
                        C273418w.A0G(notificationPrefsSyncService.A01);
                        if (C40351pV.A01(fbUserSessionA0K2)) {
                            return;
                        }
                        C48693NKv c48693NKv2 = (C48693NKv) C273418w.A0D(notificationPrefsSyncService.A00);
                        C24750yX.A0G(fbUserSessionA0K2, 0);
                        FbSharedPreferences fbSharedPreferences2 = c48693NKv2.A0B.A01;
                        C28051Cd c28051Cd2 = C1DM.A3I;
                        NotificationSetting notificationSettingA004 = C2MM.A00(fbSharedPreferences2.AxM(c28051Cd2, 0L));
                        NotificationSetting notificationSettingA005 = C2MM.A00(fbSharedPreferences2.AxM(C1DM.A4a, 0L));
                        long jA00 = notificationSettingA004.A00();
                        long jA002 = notificationSettingA005.A00();
                        if (jA00 != jA002) {
                            synchronized (c48693NKv2) {
                                if (c48693NKv2.A03 == null && c48693NKv2.A04 == null) {
                                    C48c c48cA0A = C273418w.A0A(c48693NKv2.A07);
                                    c48cA0A.CkB(c28051Cd2, jA002);
                                    c48cA0A.commit();
                                    ((GQR) C273418w.A0D(c48693NKv2.A08)).A03(fbUserSessionA0K2, jA002);
                                }
                            }
                            return;
                        }
                        return;
                    }
                    if ("NotificationsPrefsService.ACTION_SYNC_GLOBAL_FROM_PAGE_CLIENT_FOR_GLOBAL_MUTE".equals(action)) {
                        if (((C4BJ) C273418w.A0D(nLa.A04)).BYw()) {
                            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(nLa.A05);
                            C28051Cd c28051Cd3 = C1DM.A3O;
                            if (fbSharedPreferencesA0B.AxM(c28051Cd3, 0L) != -10000) {
                                nLa.A09 = C2MM.A00(C273418w.A0B(nLa.A05).AxM(c28051Cd3, 0L));
                                synchronized (objA06) {
                                    if (nLa.A0B == null) {
                                        nLa.A0B = new C47935Mqm();
                                        nLa.A01 = 4000L;
                                        NLa.A01(nLa);
                                    }
                                    C47935Mqm c47935Mqm2 = nLa.A0B;
                                    C24750yX.A0F(c47935Mqm2);
                                    c47935Mqm2.A01 = true;
                                    NotificationSetting notificationSetting = nLa.A09;
                                    C24750yX.A0F(notificationSetting);
                                    c47935Mqm2.A00 = notificationSetting;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!"NotificationsPrefsService.ACTION_SYNC_GLOBAL_FROM_PAGE_CLIENT_FOR_NOTIF_DOT".equals(action)) {
                        return;
                    }
                    synchronized (objA06) {
                        if (C18O.A06(C273418w.A0B(nLa.A05), C1DM.A3O) != -10000) {
                            nLa.A0F = true;
                            if (NLa.A02(nLa)) {
                                nLa.A03();
                            } else {
                                NLa.A00(nLa);
                            }
                        }
                    }
                    return;
                }
                ThreadKey threadKeyA0T2 = ECG.A0T(intent.getStringExtra(strA002));
                if (threadKeyA0T2 != null) {
                    C273418w.A0G(notificationPrefsSyncService.A02);
                    threadKeyA0T2.toString();
                    if (AbstractC93734aB.A11() != C02P.A0X) {
                        AbstractC29061Hl.A06(AbstractC44810L6p.A0A(AbstractC272018e.A05(65552)), 131441);
                        return;
                    }
                    return;
                }
                sbA0n = AnonymousClass001.A0n("threadKey was ");
                sbA0n.append(intent.getStringExtra(strA002));
                str = " from intent when trying synchronizeThreadAfterServerChange";
            }
            C18960nH.A0G("NotificationPrefsSyncService", AnonymousClass001.A0e(str, sbA0n));
            return;
        }
        if (this instanceof PushNegativeFeedbackFbJobIntentService) {
            PushNegativeFeedbackFbJobIntentService pushNegativeFeedbackFbJobIntentService = (PushNegativeFeedbackFbJobIntentService) this;
            if (intent != null) {
                ((Executor) ECG.A0t(pushNegativeFeedbackFbJobIntentService.A00)).execute(new OC0(C18O.A0C().A02(), pushNegativeFeedbackFbJobIntentService));
                return;
            }
            return;
        }
        if (!(this instanceof FcmRegistrarFbJobIntentService)) {
            ADMService aDMService = (ADMService) this;
            AbstractC33001b8.A00(aDMService);
            if (intent == null || intent.getAction() == null) {
                return;
            }
            aDMService.A00.A06();
            ((LX4) aDMService.A01.get()).A05(C18O.A0C().A02(), intent);
            aDMService.A00.A04();
            aDMService.A00.A05();
            return;
        }
        FcmRegistrarFbJobIntentService fcmRegistrarFbJobIntentService = (FcmRegistrarFbJobIntentService) this;
        AbstractC33001b8.A00(fcmRegistrarFbJobIntentService);
        if (intent == null) {
            return;
        }
        try {
            String action2 = intent.getAction();
            if (action2 != null && "register".equals(action2) && ((C5JC) C273418w.A0D(fcmRegistrarFbJobIntentService.A01)).BbZ()) {
                String strA0i = AbstractC44814L6t.A0i(intent, "reason");
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                Long.valueOf(jClearCallingIdentity);
                C0K4 c0k4 = fcmRegistrarFbJobIntentService.A04;
                ((C5JF) c0k4.getValue()).A06();
                boolean zA1P = AnonymousClass001.A1P(intent.getIntExtra("jobid", R.id.jobscheduler_push_fcm_registrar_get_fcm_token_service), R.id.jobscheduler_push_fcm_registrar_refresh_fcm_token_service);
                FbUserSession fbUserSessionA0K3 = C18P.A0K();
                if (zA1P) {
                    c0m4 = fcmRegistrarFbJobIntentService.A02.A00;
                    C5JD c5jd = (C5JD) c0m4.get();
                    C24750yX.A0G(fbUserSessionA0K3, 0);
                    if (!((C4FF) C273418w.A0D(c5jd.A03)).Cpf(strA0i)) {
                        c5jd.A04(fbUserSessionA0K3, strA0i);
                        ((C5JF) c0k4.getValue()).A04();
                        ((C5JF) c0k4.getValue()).A05();
                        if (!zA1P) {
                            ((C5JA) C273418w.A0D(fcmRegistrarFbJobIntentService.A00)).A09(fbUserSessionA0K3, ((C5JD) c0m4.get()).A07, EnumC32161Yh.FCM);
                        }
                    }
                    ((C5JF) c0k4.getValue()).A07();
                } else {
                    c0m4 = fcmRegistrarFbJobIntentService.A02.A00;
                    C5JD c5jd2 = (C5JD) c0m4.get();
                    C24750yX.A0G(fbUserSessionA0K3, 0);
                    if (((C4FF) C273418w.A0D(c5jd2.A03)).Bn1(fbUserSessionA0K3, strA0i)) {
                        ((C5JF) c0k4.getValue()).A07();
                    } else {
                        ((C5JF) c0k4.getValue()).A04();
                        ((C5JF) c0k4.getValue()).A05();
                        if (!zA1P) {
                        }
                    }
                }
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } finally {
        }
    }

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A04.A00(obj);
    }

    @Override // p000X.C1Ee
    public void CmF(C4J4 c4j4) {
        C24750yX.A0G(c4j4, 0);
        ((C84163ve) C273418w.A0D(this.A01)).A01(c4j4);
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0I(obj, obj2);
        this.A04.A01(obj, obj2);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        C0M4 c0m4 = this.A05;
        Context contextA05 = AbstractC44810L6p.A05(c0m4);
        Resources resources = (contextA05 == null || contextA05.getResources() == null) ? super.getResources() : ECK.A0C(c0m4);
        C24750yX.A0C(resources);
        return resources;
    }

    @Override // p000X.C0T3, android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1986654877);
        int iA04 = C0DX.A04(1940574473);
        AbstractC33001b8.A00(this);
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        this.A00 = qPLInstance;
        if (qPLInstance != null) {
            qPLInstance.markerStart(43712513, "class-name", AnonymousClass001.A0X(this));
            qPLInstance.markerPoint(43712513, "on-create");
        }
        C02M.A07("FbJobIntentService[%s].onCreate", AnonymousClass001.A0X(this), -2067494897);
        try {
            super.onCreate();
            A08();
            C02M.A00(-1781428929);
            C0DX.A0A(1221521793, iA04);
            AbstractC07770Ce.A02(623090789, iA00);
        } catch (Throwable th) {
            C02M.A00(-1602049205);
            C0DX.A0A(126595181, iA04);
            AbstractC07770Ce.A02(-463832924, iA00);
            throw th;
        }
    }

    @Override // p000X.C0T3, android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-1956591881);
        super.onDestroy();
        ((C84163ve) C273418w.A0D(this.A01)).A00();
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(43712513, (short) 2);
        }
        C0DX.A0A(-98453509, iA04);
        AbstractC058102y.A00(this);
    }
}
