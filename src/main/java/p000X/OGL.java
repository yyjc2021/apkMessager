package p000X;

import android.app.NotificationManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.crossapp.reliablemedia.ReliableMediaMonitor;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.acra.criticaldata.CriticalAppData;
import com.facebook.acradi.criticaldata.setter.AcraCriticalDataController;
import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.conditionalworker.ConditionalWorkerManager;
import com.facebook.crypto.module.LoggedInUserCrypto;
import com.facebook.inject.FbInjector;
import com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.database.threads.switchaccountcacher.ThreadsDbCacherCryptoHelper;
import com.facebook.messaging.database.threads.switchaccountcacher.ThreadsDbCacherDEKConfigureSetter;
import com.facebook.messaging.montage.gating.MontageTabGatingUtil;
import com.facebook.messaging.notify.channel.MessengerNotificationChannelInitializer;
import com.facebook.messenger.app.accountcustomdata.MessengerAccountCustomDataListener;
import com.facebook.messenger.crashloop.CriticalAuthDataSetter;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.init.MobileConfigInit;
import com.facebook.notifications.channels.NotificationChannelsManager;
import com.facebook.papaya.mldw.Manager;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.init.PushInitializer;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rti.orca.FbnsLiteInitializer;
import com.facebook.tigon.reliablemedia.FBReliableMediaMonitor;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.service.ZeroInterstitialEligibilityManager;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.meta.common.appcontext.AppContext;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class OGL implements Runnable {
    public static final String __redex_internal_original_name = "AuthOperationRunnable";
    public final int A00;
    public final C273418w A01;
    public final QuickPerformanceLogger A02;
    public final String A03;
    public final String A04;
    public final AtomicInteger A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;

    public OGL(Class cls, String str, String str2, String str3) {
        this(null, cls, str, str2, str3, null, null, -1, false);
    }

    public static AccountSwitchPerfLogger A00(N1A n1a) {
        return (AccountSwitchPerfLogger) n1a.A03.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:977:0x163c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01() throws Exception {
        AccountSwitchPerfLogger accountSwitchPerfLoggerA00;
        String str;
        int i;
        int i2;
        C48453N5t c48453N5t;
        N1J n1j;
        ThreadsDbCacherDEKConfigureSetter threadsDbCacherDEKConfigureSetter;
        SettableFuture settableFuture;
        boolean z;
        byte[] bArrA05;
        byte[] bArrA052;
        C1B0 c1b0A01;
        User userA0Y;
        Bundle bundleA0G;
        int i3;
        C58632jz c58632jz;
        C48453N5t c48453N5t2;
        boolean z2;
        boolean z3;
        if (this instanceof C45142LQi) {
            C45142LQi c45142LQi = (C45142LQi) this;
            N1A n1a = c45142LQi.A00;
            C18N.A0V(n1a.A0u).markerAnnotate(9699343, c45142LQi.A01.get(), "isProfileSwitch", c45142LQi.A02);
            n1a.A0b.get();
            C18P.A0W().AFq(new SingletonImmutableSet(C117645fy.A00));
            return;
        }
        if (this instanceof C45141LQh) {
            C45141LQh c45141LQh = (C45141LQh) this;
            N1A n1a2 = c45141LQh.A00;
            C18N.A0V(n1a2.A0u).markerAnnotate(9699343, c45141LQh.A01.get(), "isProfileSwitch", c45141LQh.A02);
            n1a2.A0q.get();
            C1BN.A09();
            return;
        }
        if (this instanceof C45140LQg) {
            C45140LQg c45140LQg = (C45140LQg) this;
            N1A n1a3 = c45140LQg.A00;
            QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(n1a3.A0u);
            int i4 = c45140LQg.A01.get();
            boolean z4 = c45140LQg.A02;
            quickPerformanceLoggerA0V.markerAnnotate(9699343, i4, "isProfileSwitch", z4);
            NLW nlw = (NLW) n1a3.A0M.get();
            FbUserSession fbUserSessionA03 = C1BN.A03();
            if (z4) {
                C0M4 c0m4 = nlw.A03.A00;
                if (((C84003vK) c0m4.get()).A00 || ((C84003vK) c0m4.get()).A02) {
                    return;
                }
            }
            nlw.A01(null, fbUserSessionA03, z4);
            return;
        }
        if (this instanceof LQ5) {
            LQ5 lq5 = (LQ5) this;
            C41771sF c41771sF = (C41771sF) lq5.A00.A0S.get();
            boolean z5 = lq5.A01;
            int i5 = C41771sF.A0O.get();
            C0M4 c0m42 = c41771sF.A08;
            C18N.A0V(c0m42).markerPoint(238955085, i5, AbstractC47397MhS.A00(C0RG.A1G));
            try {
                if ((C3MS.A00() == 3 && !z5) || C3MS.A00() == 1 || C3MS.A00() == 2) {
                    ((C41791sH) c41771sF.A0B.get()).A01();
                    C41771sF.A08(C1BN.A01(), c41771sF, ZeroToken.A0N.A05);
                    C41771sF.A0A(c41771sF, null, null);
                }
            } catch (RuntimeException e) {
                C41771sF.A09(c41771sF, e, AbstractC47397MhS.A00(C0RG.A1O), i5);
            }
            C18N.A0V(c0m42).markerPoint(238955085, i5, AbstractC47397MhS.A00(C0RG.A02));
            C18N.A0V(c0m42).markerEnd(238955085, i5, (short) 2);
            return;
        }
        if (this instanceof LPV) {
            ((C48027MsL) ((LPV) this).A00.A0d.get()).A00 = false;
            return;
        }
        if (this instanceof LPU) {
            ((C80983pT) ((LPU) this).A00.A0V.get()).A01 = null;
            return;
        }
        if (this instanceof LQ4) {
            LQ4 lq4 = (LQ4) this;
            C31951Xi c31951Xi = (C31951Xi) lq4.A00.A0r.get();
            if (lq4.A01) {
                return;
            }
            c31951Xi.A00 = null;
            c31951Xi.A01 = false;
            return;
        }
        if (this instanceof LPT) {
            C48034MsU c48034MsU = (C48034MsU) ((LPT) this).A00.A0h.get();
            if (c48034MsU.A00.A6g) {
                FbUserSession fbUserSession = C19p.A07;
                AbstractC93754aD.A1E(c48034MsU.A01);
                c48034MsU.A02.A02();
                return;
            }
            return;
        }
        if (!(this instanceof LPS)) {
            if (this instanceof LQ3) {
                LQ3 lq3 = (LQ3) this;
                AcraCriticalDataController acraCriticalDataController = (AcraCriticalDataController) lq3.A00.A05.get();
                if (lq3.A01) {
                    return;
                }
                Context context = acraCriticalDataController.A00;
                C24750yX.A0B(context);
                CriticalAppData.setUserId(context, "", "");
                return;
            }
            if (this instanceof LQ2) {
                LQ2 lq2 = (LQ2) this;
                AccountSwitchPerfLogger accountSwitchPerfLoggerA002 = A00(lq2.A00);
                if (lq2.A01) {
                    return;
                }
                AccountSwitchPerfLogger.A01(accountSwitchPerfLoggerA002, "Logout_end");
                AccountSwitchPerfLogger.A00(accountSwitchPerfLoggerA002).endAllInstancesOfMarker(2299785, (short) 2);
                return;
            }
            if (this instanceof LPR) {
                FbnsLiteInitializer fbnsLiteInitializer = (FbnsLiteInitializer) ((LPR) this).A00.A0T.get();
                if (fbnsLiteInitializer.A04.A03()) {
                    C1BN.A0B();
                    FbnsLiteInitializer.A07(fbnsLiteInitializer);
                    return;
                }
                return;
            }
            if (this instanceof LPQ) {
                MessengerAccountCustomDataListener messengerAccountCustomDataListener = (MessengerAccountCustomDataListener) ((LPQ) this).A00.A0c.get();
                synchronized (messengerAccountCustomDataListener) {
                    MessengerAccountCustomDataListener.A00(messengerAccountCustomDataListener);
                }
                return;
            }
            if (this instanceof LPP) {
                LoggedInUserCrypto.AuthListener authListener = (LoggedInUserCrypto.AuthListener) ((LPP) this).A00.A09.get();
                LoggedInUserCrypto loggedInUserCrypto = authListener.A03;
                String str2 = authListener.A00;
                if (Platform.stringIsNullOrEmpty(str2) || str2.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                    z3 = false;
                } else {
                    DeviceBasedLoginSessionPersister deviceBasedLoginSessionPersister = authListener.A01;
                    if (deviceBasedLoginSessionPersister.A06(str2) && deviceBasedLoginSessionPersister.A07(str2)) {
                        z3 = true;
                    }
                }
                LoggedInUserCrypto.A01(loggedInUserCrypto, z3);
                LoggedInUserCrypto.A06 = C18N.A0f();
                return;
            }
            if (this instanceof LPO) {
                ConditionalWorkerManager conditionalWorkerManager = (ConditionalWorkerManager) ((LPO) this).A00.A0G.get();
                conditionalWorkerManager.A03.execute(new RunnableC49991O7l(conditionalWorkerManager));
                return;
            }
            if (this instanceof LQ1) {
                LQ1 lq1 = (LQ1) this;
                lq1.A00.A0O.get();
                boolean z6 = lq1.A01;
                C1B0 c1b0A012 = AbstractC98824jb.A01((MobileConfigUnsafeContext) C272118f.A01(16391));
                if (c1b0A012 != null) {
                    c1b0A012.A0M();
                }
                c1b0A01 = AbstractC98824jb.A01((MobileConfigUnsafeContext) C272118f.A01(65775));
                if (c1b0A01 == null || z6) {
                    return;
                }
            } else {
                if (this instanceof LPN) {
                    C47930Mqf c47930Mqf = (C47930Mqf) ((LPN) this).A00.A13.get();
                    C0M4 c0m43 = c47930Mqf.A01.A00;
                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(((C118965iu) c0m43.get()).A01);
                    C28061Ce c28061Ce = AbstractC118975iv.A00;
                    Set setAvC = fbSharedPreferencesA0B.AvC(c28061Ce);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    Iterator it = setAvC.iterator();
                    while (it.hasNext()) {
                        String strA02 = ((C4JC) it.next()).A02(c28061Ce);
                        C24750yX.A0C(strA02);
                        hashSetA0x.add(C24750yX.A05(strA02, 0, AbstractC18130li.A04(strA02, '/', 0)));
                    }
                    Set setA0w = AbstractC12100Xa.A0w(hashSetA0x);
                    if (setA0w.isEmpty()) {
                        return;
                    }
                    Iterator it2 = ((InterfaceC36412HRm) C273418w.A0D(c47930Mqf.A00)).AX6().iterator();
                    while (it2.hasNext()) {
                        C07260Aa.A00(setA0w).remove(((MessengerAccountInfo) it2.next()).A0A);
                    }
                    Iterator it3 = setA0w.iterator();
                    while (it3.hasNext()) {
                        ((C118965iu) c0m43.get()).A02(AnonymousClass001.A0h(it3));
                    }
                    return;
                }
                if (this instanceof LPM) {
                    C47929Mqe c47929Mqe = (C47929Mqe) ((LPM) this).A00.A0s.get();
                    C0M4 c0m44 = c47929Mqe.A01.A00;
                    FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(((C118945is) c0m44.get()).A01);
                    C28051Cd c28051Cd = AbstractC118955it.A00;
                    Set setAvC2 = fbSharedPreferencesA0B2.AvC(c28051Cd);
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    Iterator it4 = setAvC2.iterator();
                    while (it4.hasNext()) {
                        String strA022 = ((C4JC) it4.next()).A02(c28051Cd);
                        C24750yX.A0C(strA022);
                        hashSetA0x2.add(C24750yX.A05(strA022, 0, AbstractC18130li.A04(strA022, '/', 0)));
                    }
                    Set setA0w2 = AbstractC12100Xa.A0w(hashSetA0x2);
                    if (setA0w2.isEmpty()) {
                        return;
                    }
                    Iterator it5 = ((InterfaceC36412HRm) C273418w.A0D(c47929Mqe.A00)).AX6().iterator();
                    while (it5.hasNext()) {
                        C07260Aa.A00(setA0w2).remove(((MessengerAccountInfo) it5.next()).A0A);
                    }
                    Iterator it6 = setA0w2.iterator();
                    while (it6.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it6);
                        C118945is c118945is = (C118945is) c0m44.get();
                        C24750yX.A0G(strA0h, 0);
                        C48c c48cA0A = C273418w.A0A(c118945is.A01);
                        c48cA0A.Cph(C18O.A0K(c28051Cd, strA0h));
                        c48cA0A.commit();
                    }
                    return;
                }
                if (this instanceof LQ0) {
                    LQ0 lq0 = (LQ0) this;
                    lq0.A00.A0R.get();
                    if (lq0.A01) {
                        return;
                    }
                    C19p c19pA0L = AbstractC165627oS.A0L();
                    ConcurrentHashMap concurrentHashMap = c19pA0L.A02.A01;
                    if (concurrentHashMap.size() == 1 && concurrentHashMap.containsKey(((FbUserSessionImpl) c19pA0L.A05).A02)) {
                        return;
                    }
                    concurrentHashMap.clear();
                    AnonymousClass473 anonymousClass473 = c19pA0L.A05;
                    String str3 = ((FbUserSessionImpl) anonymousClass473).A02;
                    C24750yX.A0G(anonymousClass473, 1);
                    concurrentHashMap.put(str3, AbstractC93734aB.A1C(anonymousClass473));
                    return;
                }
                if (this instanceof LPL) {
                    accountSwitchPerfLoggerA00 = A00(((LPL) this).A00);
                    str = "ClearUserData_start";
                } else {
                    if (!(this instanceof C45133LPz)) {
                        if (this instanceof C45132LPy) {
                            C41771sF c41771sF2 = (C41771sF) ((C45132LPy) this).A00.A0S.get();
                            int iIncrementAndGet = C41771sF.A0O.incrementAndGet();
                            C0M4 c0m45 = c41771sF2.A08;
                            C18N.A0V(c0m45).markerStart(238955085, iIncrementAndGet);
                            try {
                                C18N.A0V(c0m45).markerAnnotate(238955085, iIncrementAndGet, "client_id", AbstractC44810L6p.A0j((C30851Pw) C272118f.A01(114698)));
                                C18N.A0V(c0m45).markerPoint(238955085, iIncrementAndGet, AbstractC47397MhS.A00(C0RG.A00));
                                try {
                                    C3MS.A00();
                                    C3MS.A00();
                                    C3MS.A00();
                                } catch (RuntimeException e2) {
                                    C41771sF.A09(c41771sF2, e2, AbstractC47397MhS.A00(C0RG.A01), iIncrementAndGet);
                                }
                                FbUserSession fbUserSessionA01 = C1BN.A01();
                                ((C41791sH) c41771sF2.A0B.get()).A01();
                                C1O2 c1o2 = C1O2.DIALTONE;
                                ZeroToken zeroToken = ZeroToken.A0N;
                                C41771sF.A06(fbUserSessionA01, zeroToken, c1o2, c41771sF2);
                                C18N.A0V(c0m45).markerPoint(238955085, iIncrementAndGet, AbstractC47397MhS.A00(C0RG.A0C));
                                try {
                                    if (C3MS.A00() != 1) {
                                        C41771sF.A08(fbUserSessionA01, c41771sF2, zeroToken.A05);
                                        C41771sF.A0A(c41771sF2, null, null);
                                    }
                                } catch (RuntimeException e3) {
                                    C41771sF.A09(c41771sF2, e3, AbstractC47397MhS.A00(C0RG.A0N), iIncrementAndGet);
                                }
                                C18N.A0V(c0m45).markerPoint(238955085, iIncrementAndGet, AbstractC47397MhS.A00(C0RG.A0Y));
                                return;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (this instanceof C45131LPx) {
                            MRF mrf = (MRF) ((C45131LPx) this).A00.A0P.get();
                            ((C4HM) mrf.A01.get()).Afp().Cd5();
                            C18N.A0V(mrf.A00).markEvent(46333953, "afterUserLogout", 7);
                            return;
                        }
                        if (this instanceof C45130LPw) {
                            final C1Z9 c1z9 = (C1Z9) ((C45130LPw) this).A00.A0k.get();
                            final FbUserSession fbUserSessionA012 = C1BN.A01();
                            c1z9.A0L = true;
                            AbstractC93734aB.A0I(c1z9.A07).post(new Runnable() { // from class: X.OBy
                                public static final String __redex_internal_original_name = "MqttPushServiceManager$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1Z9.A06(c1z9, false);
                                }
                            });
                            return;
                        }
                        if (this instanceof C45129LPv) {
                            C33986FzP c33986FzP = (C33986FzP) ((C45129LPv) this).A00.A0m.get();
                            AbstractC93764aE.A0i();
                            c33986FzP.A00.A0A("Logout");
                            return;
                        }
                        if (this instanceof C45128LPu) {
                            C48027MsL c48027MsL = (C48027MsL) ((C45128LPu) this).A00.A0d.get();
                            c48027MsL.A00 = c48027MsL.A02.A0G(null, C1BN.A01());
                            return;
                        }
                        if (this instanceof C45127LPt) {
                            ((LoggedInUserCrypto.AuthListener) ((C45127LPt) this).A00.A09.get()).A00 = ((FbUserSessionImpl) C1BN.A01()).A00;
                            return;
                        }
                        if (this instanceof C45126LPs) {
                            final C467323u c467323u = ((C3GG) ((C45126LPs) this).A00.A0Z.get()).A00;
                            if (c467323u != null) {
                                final boolean z7 = false;
                                C18N.A14(c467323u.A00.A05).execute(new L7C() { // from class: X.30j
                                    public static final String __redex_internal_original_name = "JobOrchestratorImpl$1$1";

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super("JobOrchestratorManagementThread", "LoginLogoutUpdateMgmtJob");
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        boolean z8 = z7;
                                        C02M.A07("JobOrchestrator/mgmt/LoginLogoutUpdate/[%b]", Boolean.valueOf(z8), -1089293522);
                                        try {
                                            C467223t c467223t = c467323u.A00;
                                            ((AnonymousClass241) c467223t.A02.A07.get()).A00.set(z8);
                                            ((AnonymousClass241) c467223t.A01.A07.get()).A00.set(z8);
                                            C02M.A00(404318697);
                                        } catch (Throwable th2) {
                                            C02M.A00(-482384092);
                                            throw th2;
                                        }
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        if (this instanceof C45125LPr) {
                            C461020s c461020s = (C461020s) ((C45125LPr) this).A00.A14.get();
                            C461020s.A00(c461020s, 2, C18P.A0D(c461020s.A02));
                            return;
                        }
                        if (this instanceof C45124LPq) {
                            C46824MRo c46824MRo = (C46824MRo) ((C45124LPq) this).A00.A04.get();
                            FbUserSession fbUserSessionA0F = ECI.A0F(c46824MRo.A01);
                            InterfaceC76673fl interfaceC76673fl = c46824MRo.A01;
                            String str4 = (String) (AbstractC272018e.A09(interfaceC76673fl, 66266) == null ? c46824MRo.A02.get() : AbstractC272018e.A09(interfaceC76673fl, 66266));
                            C0M4 c0m46 = c46824MRo.A00;
                            c0m46.get();
                            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA0F;
                            String str5 = fbUserSessionImpl.A00;
                            if (!fbUserSessionImpl.A04) {
                                z2 = str5.equals(str4);
                            }
                            DeviceBasedLoginSessionPersister deviceBasedLoginSessionPersister2 = (DeviceBasedLoginSessionPersister) c0m46.get();
                            if (!z2) {
                                deviceBasedLoginSessionPersister2.A05(str4);
                                return;
                            }
                            if (deviceBasedLoginSessionPersister2.A06(str4) && deviceBasedLoginSessionPersister2.A07(str4)) {
                                ((C103824tL) deviceBasedLoginSessionPersister2.A04.get()).A01(((InterfaceC76423fI) deviceBasedLoginSessionPersister2.A03.get()).Csg(str4), DeviceBasedLoginSessionPersister.A00(deviceBasedLoginSessionPersister2, str4));
                                C06F c06fA0E = C18O.A0E((C056302e) deviceBasedLoginSessionPersister2.A08.get(), AbstractC10760Rg.A0Z(C18M.A00(1204), str4));
                                c06fA0E.A09("persisted_ts", C18P.A0D(deviceBasedLoginSessionPersister2.A02));
                                c06fA0E.A0D();
                                return;
                            }
                            return;
                        }
                        if (!(this instanceof C45123LPp)) {
                            if (this instanceof C45122LPo) {
                                C45122LPo c45122LPo = (C45122LPo) this;
                                MUV muv = (MUV) c45122LPo.A00.A0p.get();
                                C48087MtP c48087MtP = c45122LPo.A01;
                                FbUserSession fbUserSession2 = C19p.A07;
                                FbUserSession fbUserSessionA04 = C273418w.A04(muv.A04);
                                if (C18N.A1X(C1CO.A03(), 72340026801655878L)) {
                                    if (!C18O.A1Y(C273418w.A0D(muv.A01), true)) {
                                        new RunnableC50084OBw(c48087MtP, fbUserSessionA04).run();
                                        return;
                                    } else {
                                        if (C273418w.A0K(muv.A02)) {
                                            ((MZQ) C273418w.A0D(muv.A03)).A00(fbUserSessionA04, new C49528Nq2(2, fbUserSessionA04, c48087MtP, muv), 1000L, false);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            if (this instanceof C45139LQf) {
                                C45139LQf c45139LQf = (C45139LQf) this;
                                C45143LQj c45143LQj = (C45143LQj) c45139LQf.A00.A0i.get();
                                boolean z8 = c45139LQf.A02;
                                InterfaceC90144Im interfaceC90144ImAxm = ((C49Q) c45143LQj.A07.get()).Axm();
                                MobileConfigInit mobileConfigInit = (MobileConfigInit) c45143LQj.A04.get();
                                interfaceC90144ImAxm.deleteOldUserData(5);
                                mobileConfigInit.logout(z8);
                                C1B0 c1b0A013 = AbstractC98824jb.A01((MobileConfigUnsafeContext) C272118f.A01(16391));
                                if (c1b0A013 != null) {
                                    c1b0A013.A0M();
                                }
                                Map map = ((C49072Ej) c45143LQj.A00.get()).A00;
                                synchronized (map) {
                                    map.clear();
                                }
                                return;
                            }
                            if (this instanceof C45121LPn) {
                                NLa nLa = (NLa) ((C45121LPn) this).A00.A0o.get();
                                synchronized (nLa) {
                                    try {
                                        if (nLa.A0E == null && nLa.A0D == null && nLa.A0C == null) {
                                            c58632jz = nLa;
                                        } else {
                                            nLa.A0G = true;
                                            if (NLa.A02(nLa)) {
                                                nLa.A03();
                                            }
                                            ListenableFuture listenableFuture = nLa.A0C;
                                            if (listenableFuture != null) {
                                                try {
                                                    listenableFuture.get();
                                                } catch (InterruptedException | ExecutionException unused) {
                                                }
                                            }
                                            ListenableFuture listenableFuture2 = nLa.A0D;
                                            if (listenableFuture2 != null) {
                                                try {
                                                    listenableFuture2.get();
                                                } catch (InterruptedException | ExecutionException unused2) {
                                                }
                                            }
                                            nLa.A0G = false;
                                            c58632jz = nLa;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            } else {
                                if (this instanceof C45120LPm) {
                                    C45120LPm c45120LPm = (C45120LPm) this;
                                    C48034MsU c48034MsU2 = (C48034MsU) c45120LPm.A00.A0h.get();
                                    C48087MtP c48087MtP2 = c45120LPm.A01;
                                    if (c48087MtP2 != null) {
                                        String str6 = c48087MtP2.A00;
                                        if ("auth_messenger_page_account_switch".equals(str6) || "auth_messenger_page_to_admin_account_switch".equals(str6)) {
                                            return;
                                        }
                                    }
                                    if (c48034MsU2.A00.A6g) {
                                        return;
                                    }
                                    FbUserSession fbUserSession3 = C19p.A07;
                                    AbstractC93754aD.A1E(c48034MsU2.A01);
                                    c48034MsU2.A02.A02();
                                    return;
                                }
                                if (this instanceof C45119LPl) {
                                    ((C5V4) C273418w.A0D(((MessengerNotificationChannelInitializer) ((C45119LPl) this).A00.A0g.get()).A06)).A00().AAk(C18P.A0K());
                                    return;
                                }
                                if (this instanceof C45118LPk) {
                                    C45118LPk c45118LPk = (C45118LPk) this;
                                    c45118LPk.A00.A0D.get();
                                    C48087MtP c48087MtP3 = c45118LPk.A01;
                                    C272118f.A01(66068);
                                    if (c48087MtP3 != null) {
                                        String str7 = c48087MtP3.A00;
                                        if (C24750yX.areEqual(str7, "auth_messenger_page_account_switch") || C24750yX.areEqual(str7, "auth_messenger_page_to_admin_account_switch")) {
                                            return;
                                        }
                                    }
                                    Context contextA00 = FbInjector.A00();
                                    ArrayList arrayListA02 = C118905io.A02(contextA00);
                                    if (arrayListA02.isEmpty()) {
                                        return;
                                    }
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    Iterator it7 = arrayListA02.iterator();
                                    while (it7.hasNext()) {
                                        C122045os c122045os = (C122045os) it7.next();
                                        String str8 = c122045os.A0D;
                                        C24750yX.A0C(str8);
                                        if (C24750yX.A0W(AbstractC76793hO.A00(386), 1, str8)) {
                                            String str9 = c122045os.A0D;
                                            C24750yX.A0C(str9);
                                            arrayListA0t.add(str9);
                                        }
                                    }
                                    if (arrayListA0t.isEmpty()) {
                                        return;
                                    }
                                    C118905io.A07(contextA00, arrayListA0t);
                                    return;
                                }
                                if (this instanceof C45117LPj) {
                                    C45117LPj c45117LPj = (C45117LPj) this;
                                    C101684om c101684om = (C101684om) c45117LPj.A00.A0C.get();
                                    C48087MtP c48087MtP4 = c45117LPj.A01;
                                    if ("auth_messenger_page_to_admin_account_switch".equals(c48087MtP4 != null ? c48087MtP4.A00 : null)) {
                                        return;
                                    }
                                    if ("auth_messenger_page_account_switch".equals(c48087MtP4 != null ? c48087MtP4.A00 : null)) {
                                        return;
                                    }
                                    c101684om.A00 = null;
                                    return;
                                }
                                if (this instanceof C45116LPi) {
                                    MontageTabGatingUtil.A00((MontageTabGatingUtil) ((C45116LPi) this).A00.A0j.get());
                                    return;
                                }
                                if (this instanceof C45115LPh) {
                                    FbUserSession fbUserSession4 = ((C46766MOy) ((C45115LPh) this).A00.A0e.get()).A00;
                                    if (!C18N.A1X(C1CO.A08(), 36326489792207993L)) {
                                        return;
                                    }
                                    TS7 ts7 = (TS7) AbstractC29061Hl.A06(fbUserSession4, 131464);
                                    synchronized (ts7) {
                                        C02M.A05("MessengerMDCoreBootstrap.shutdownSync", -1943569065);
                                        try {
                                            if (C18P.A1Z(ts7.A06)) {
                                                C57213Siw c57213Siw = ts7.A04;
                                                if (c57213Siw != null) {
                                                    MDCoreDeltaHandlingOrchestrator.A04(c57213Siw.A05, OOV.A00);
                                                }
                                                C57213Siw c57213Siw2 = ts7.A03;
                                                if (c57213Siw2 != null) {
                                                    MDCoreDeltaHandlingOrchestrator.A04(c57213Siw2.A05, OOV.A00);
                                                }
                                                C57213Siw c57213Siw3 = ts7.A02;
                                                if (c57213Siw3 != null) {
                                                    MDCoreDeltaHandlingOrchestrator.A04(c57213Siw3.A05, OOV.A00);
                                                }
                                                i3 = 1331782175;
                                            } else {
                                                i3 = -2099742065;
                                            }
                                            C02M.A00(i3);
                                            c58632jz = ts7;
                                        } catch (Throwable th3) {
                                            C02M.A00(-1527780263);
                                            throw th3;
                                        }
                                    }
                                } else {
                                    if (this instanceof C45114LPg) {
                                        C110175Ei c110175Ei = (C110175Ei) ((C45114LPg) this).A00.A0z.get();
                                        String str10 = ((FbUserSessionImpl) c110175Ei.A00).A00;
                                        c110175Ei.A05.get();
                                        C06F c06fAQD = C29101Hq.A00(AppContext.A01()).AQD();
                                        c06fAQD.A0C(AbstractC10760Rg.A0Z("ShouldCacheThreadsDB", str10), false);
                                        c06fAQD.A05();
                                        return;
                                    }
                                    if (this instanceof C45113LPf) {
                                        C5RF c5rf = (C5RF) ((C45113LPf) this).A00.A0B.get();
                                        C1BN.A09();
                                        if (((C48202Ak) C273418w.A0D(c5rf.A03)).A01()) {
                                            c5rf.A0C.BUX();
                                            c5rf.A0D.BUX();
                                            C5RF.A06(c5rf);
                                            c5rf.A01 = null;
                                            c5rf.A00 = null;
                                            return;
                                        }
                                        return;
                                    }
                                    if (this instanceof C45112LPe) {
                                        InspirationSproutSurfaceDiskStorage inspirationSproutSurfaceDiskStorage = (InspirationSproutSurfaceDiskStorage) ((C45112LPe) this).A00.A0X.get();
                                        synchronized (inspirationSproutSurfaceDiskStorage) {
                                            if (inspirationSproutSurfaceDiskStorage.A03 != null) {
                                                InspirationSproutSurfaceDiskStorage.A02(inspirationSproutSurfaceDiskStorage).shutdown();
                                                try {
                                                } catch (InterruptedException unused3) {
                                                } catch (Throwable th4) {
                                                    inspirationSproutSurfaceDiskStorage.A03 = null;
                                                    inspirationSproutSurfaceDiskStorage.A01 = null;
                                                    throw th4;
                                                }
                                                if (InspirationSproutSurfaceDiskStorage.A02(inspirationSproutSurfaceDiskStorage).awaitTermination(2L, TimeUnit.SECONDS)) {
                                                    inspirationSproutSurfaceDiskStorage.A03 = null;
                                                    inspirationSproutSurfaceDiskStorage.A01 = null;
                                                } else {
                                                    inspirationSproutSurfaceDiskStorage.A03 = null;
                                                    inspirationSproutSurfaceDiskStorage.A01 = null;
                                                }
                                            }
                                        }
                                        return;
                                    }
                                    if (this instanceof C45111LPd) {
                                        NjH njH = (NjH) ((C45111LPd) this).A00.A0W.get();
                                        njH.A02 = null;
                                        njH.A00 = null;
                                        njH.A01 = null;
                                        njH.A03 = null;
                                        return;
                                    }
                                    if (this instanceof C45110LPc) {
                                        C45110LPc c45110LPc = (C45110LPc) this;
                                        MUH muh = (MUH) c45110LPc.A00.A0F.get();
                                        C48087MtP c48087MtP5 = c45110LPc.A01;
                                        FbUserSession fbUserSession5 = C19p.A07;
                                        FbUserSession fbUserSessionA042 = C273418w.A04(muh.A04);
                                        Object objA0D = C273418w.A0D(muh.A01);
                                        Boolean boolA0K = AnonymousClass001.A0K();
                                        if (!C24750yX.areEqual(objA0D, boolA0K)) {
                                            new OB0(c48087MtP5, fbUserSessionA042).run();
                                            return;
                                        } else {
                                            if (C24750yX.areEqual(C273418w.A0D(muh.A02), boolA0K)) {
                                                ((MZQ) C273418w.A0D(muh.A03)).A00(fbUserSessionA042, new C49528Nq2(0, fbUserSessionA042, c48087MtP5, muh), 1000L, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    if (this instanceof C45109LPb) {
                                        ((C45109LPb) this).A00.A02.get();
                                        C1Y5.A00++;
                                        return;
                                    }
                                    if (this instanceof C45138LQe) {
                                        C45138LQe c45138LQe = (C45138LQe) this;
                                        accountSwitchPerfLoggerA00 = A00(c45138LQe.A00);
                                        if (c45138LQe.A02) {
                                            return;
                                        } else {
                                            str = "Logout_start";
                                        }
                                    } else {
                                        if (this instanceof LPH) {
                                            PushInitializer pushInitializer = (PushInitializer) ((LPH) this).A00.A0t.get();
                                            if (pushInitializer.A01 == C02P.A0X) {
                                                C02M.A05("PushInitializer.onAfterLogin", 1559437990);
                                                try {
                                                    pushInitializer.A03("PushInitializer.onLogin");
                                                    PushInitializer.A00(C1BN.A06(C18Q.A09()), pushInitializer);
                                                    i2 = 2121270015;
                                                    C02M.A00(i2);
                                                    return;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    i = -1981702409;
                                                    C02M.A00(i);
                                                    throw th;
                                                }
                                            }
                                            return;
                                        }
                                        if (this instanceof LPG) {
                                            ((LPG) this).A00.A10.get();
                                            return;
                                        }
                                        if (this instanceof LPF) {
                                            FbUserSession fbUserSession6 = ((C46766MOy) ((LPF) this).A00.A0e.get()).A00;
                                            if (C18N.A1X(C1CO.A08(), 36326489792207993L) && C18N.A1X(C1CO.A08(), 36326489792601214L)) {
                                                ((TS7) AbstractC29061Hl.A06(fbUserSession6, 131464)).A03();
                                                return;
                                            }
                                            return;
                                        }
                                        if (this instanceof LPB) {
                                            accountSwitchPerfLoggerA00 = A00(((LPB) this).A00);
                                            str = "UnregisterPushToken_start";
                                        } else {
                                            if (this instanceof LPA) {
                                                C48027MsL c48027MsL2 = (C48027MsL) ((LPA) this).A00.A0d.get();
                                                if (c48027MsL2.A00) {
                                                    AbstractC93764aE.A0i();
                                                    if (C18N.A1X(C1CO.A08(), 36310576966468208L)) {
                                                        bundleA0G = C18N.A0G();
                                                        bundleA0G.putBoolean("EXTRA_ASYNC_DELETE", true);
                                                    } else {
                                                        bundleA0G = null;
                                                    }
                                                    N4N.A00(c48027MsL2.A01, bundleA0G, "ACTION_CLEAR_DATA", false);
                                                    return;
                                                }
                                                return;
                                            }
                                            if (this instanceof LP9) {
                                                C43W c43w = (C43W) ((LP9) this).A00.A0y.get();
                                                AbstractC93764aE.A0i();
                                                CookieSyncManager cookieSyncManagerCreateInstance = CookieSyncManager.createInstance(c43w.A00.A00);
                                                CookieManager.getInstance().removeAllCookie();
                                                cookieSyncManagerCreateInstance.sync();
                                                return;
                                            }
                                            if (this instanceof LP8) {
                                                C47749MnY c47749MnY = (C47749MnY) ((LP8) this).A00.A0n.get();
                                                int i6 = 0;
                                                C28051Cd[] c28051CdArr = {C1DM.A47, C18N.A0S(AbstractC28041Cc.A00, "app_info/"), C1DM.A46, C24N.A02, JK3.A03, AbstractC106674zi.A09, AbstractC870243a.A00, AbstractC870243a.A04, AbstractC870243a.A02, AbstractC870243a.A01};
                                                C48c c48cEdit = c47749MnY.A00.edit();
                                                do {
                                                    c48cEdit.Cph(c28051CdArr[i6]);
                                                    i6++;
                                                } while (i6 < 10);
                                                c48cEdit.commit();
                                                return;
                                            }
                                            if (this instanceof LP7) {
                                                C3I5 c3i5 = (C3I5) ((LP7) this).A00.A0q.get();
                                                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                                                hashSetA0x3.addAll(c3i5.A03);
                                                C0M4 c0m47 = c3i5.A02.A00;
                                                hashSetA0x3.addAll(((C104854vj) c0m47.get()).A00);
                                                ((C104854vj) c0m47.get()).A00.clear();
                                                C273418w.A0B(c3i5.A01).AFq(hashSetA0x3);
                                                return;
                                            }
                                            if (this instanceof LP6) {
                                                accountSwitchPerfLoggerA00 = A00(((LP6) this).A00);
                                                str = "ClearPrivacyCriticalKeys_end";
                                            } else if (this instanceof LP5) {
                                                accountSwitchPerfLoggerA00 = A00(((LP5) this).A00);
                                                str = "ClearPrivacyCriticalKeys_start";
                                            } else if (this instanceof LQD) {
                                                LQD lqd = (LQD) this;
                                                N1A n1a4 = lqd.A00;
                                                C18N.A0V(n1a4.A0u).markerAnnotate(9699343, lqd.A01.get(), "isProfileSwitch", lqd.A02);
                                                ZeroInterstitialEligibilityManager zeroInterstitialEligibilityManager = (ZeroInterstitialEligibilityManager) n1a4.A16.get();
                                                String str11 = ZeroInterstitialEligibilityManager.A0J;
                                                synchronized (zeroInterstitialEligibilityManager) {
                                                    ListenableFuture listenableFuture3 = zeroInterstitialEligibilityManager.A00;
                                                    c58632jz = zeroInterstitialEligibilityManager;
                                                    if (listenableFuture3 != null) {
                                                        listenableFuture3.cancel(true);
                                                        c58632jz = zeroInterstitialEligibilityManager;
                                                    }
                                                }
                                            } else {
                                                if (this instanceof LQC) {
                                                    LQC lqc = (LQC) this;
                                                    N1A n1a5 = lqc.A00;
                                                    QuickPerformanceLogger quickPerformanceLoggerA0V2 = C18N.A0V(n1a5.A0u);
                                                    int i7 = lqc.A01.get();
                                                    boolean z9 = lqc.A02;
                                                    quickPerformanceLoggerA0V2.markerAnnotate(9699343, i7, "isProfileSwitch", z9);
                                                    C47D c47d = (C47D) n1a5.A0N.get();
                                                    if (z9) {
                                                        return;
                                                    }
                                                    C47D.A01(new O0P(c47d), c47d);
                                                    return;
                                                }
                                                if (this instanceof LQB) {
                                                    LQB lqb = (LQB) this;
                                                    N1A n1a6 = lqb.A00;
                                                    QuickPerformanceLogger quickPerformanceLoggerA0V3 = C18N.A0V(n1a6.A0u);
                                                    int i8 = lqb.A01.get();
                                                    boolean z10 = lqb.A02;
                                                    quickPerformanceLoggerA0V3.markerAnnotate(9699343, i8, "isProfileSwitch", z10);
                                                    C47852MpN c47852MpN = (C47852MpN) n1a6.A0Q.get();
                                                    if (z10) {
                                                        return;
                                                    }
                                                    C48c c48cA0A2 = C273418w.A0A(c47852MpN.A00);
                                                    c48cA0A2.Cph(C4DT.A01);
                                                    c48cA0A2.Cph(C4DT.A00);
                                                    c48cA0A2.commit();
                                                    return;
                                                }
                                                if (this instanceof LQA) {
                                                    LQA lqa = (LQA) this;
                                                    N1A n1a7 = lqa.A00;
                                                    QuickPerformanceLogger quickPerformanceLoggerA0V4 = C18N.A0V(n1a7.A0u);
                                                    int i9 = lqa.A01.get();
                                                    boolean z11 = lqa.A02;
                                                    quickPerformanceLoggerA0V4.markerAnnotate(9699343, i9, "isProfileSwitch", z11);
                                                    final C47D c47d2 = (C47D) n1a7.A0J.get();
                                                    if (z11) {
                                                        C47D.A01(new O0Q(c47d2, new HashSet() { // from class: X.3bf
                                                            {
                                                                add(C1S3.A05);
                                                                add(C1S3.A06);
                                                                add(C1S3.A07);
                                                                add(C1S3.A09);
                                                                add(C1S3.A08);
                                                                add(C1S3.A0B);
                                                            }
                                                        }), c47d2);
                                                        return;
                                                    } else {
                                                        c47d2.A04(null);
                                                        return;
                                                    }
                                                }
                                                if (this instanceof LQ9) {
                                                    LQ9 lq9 = (LQ9) this;
                                                    N1A n1a8 = lq9.A00;
                                                    QuickPerformanceLogger quickPerformanceLoggerA0V5 = C18N.A0V(n1a8.A0u);
                                                    int i10 = lq9.A01.get();
                                                    boolean z12 = lq9.A02;
                                                    quickPerformanceLoggerA0V5.markerAnnotate(9699343, i10, "isProfileSwitch", z12);
                                                    final C50732Lk c50732Lk = (C50732Lk) n1a8.A0L.get();
                                                    if (!z12) {
                                                        c50732Lk.A04(null);
                                                        return;
                                                    }
                                                    String strA00 = AbstractC93724aA.A00(450);
                                                    String strA002 = C18M.A00(1438);
                                                    String strA003 = C18M.A00(1437);
                                                    try {
                                                        C50732Lk.A00(c50732Lk).markerStart(38469646);
                                                        long jA01 = C47D.A01(new O0Q(c50732Lk, new HashSet() { // from class: X.3bf
                                                            {
                                                                add(C1S3.A05);
                                                                add(C1S3.A06);
                                                                add(C1S3.A07);
                                                                add(C1S3.A09);
                                                                add(C1S3.A08);
                                                                add(C1S3.A0B);
                                                            }
                                                        }), c50732Lk);
                                                        C50732Lk.A00(c50732Lk).markerAnnotate(38469646, strA003, false);
                                                        C50732Lk.A00(c50732Lk).markerAnnotate(38469646, strA002, false);
                                                        C50732Lk.A00(c50732Lk).markerAnnotate(38469646, "isSessionSwitch", true);
                                                        C50732Lk.A00(c50732Lk).markerAnnotate(38469646, strA00, jA01);
                                                        C50732Lk.A00(c50732Lk).markerEnd(38469646, (short) 2);
                                                        return;
                                                    } catch (Throwable th6) {
                                                        C50732Lk.A00(c50732Lk).markerAnnotate(38469646, strA003, false);
                                                        C50732Lk.A00(c50732Lk).markerAnnotate(38469646, strA002, false);
                                                        C50732Lk.A00(c50732Lk).markerAnnotate(38469646, "isSessionSwitch", true);
                                                        C50732Lk.A00(c50732Lk).markerAnnotate(38469646, strA00, 0L);
                                                        C50732Lk.A00(c50732Lk).markerEnd(38469646, (short) 2);
                                                        throw th6;
                                                    }
                                                }
                                                if (this instanceof LQ8) {
                                                    LQ8 lq8 = (LQ8) this;
                                                    N1A n1a9 = lq8.A00;
                                                    C18N.A0V(n1a9.A0u).markerAnnotate(9699343, lq8.A01.get(), "isProfileSwitch", lq8.A02);
                                                    n1a9.A0a.get();
                                                    if (Manager.getHost(8) != null) {
                                                        Manager.unregisterHost(8);
                                                    }
                                                    if (Manager.getHost(6) != null) {
                                                        Manager.unregisterHost(6);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (this instanceof LQ7) {
                                                    LQ7 lq7 = (LQ7) this;
                                                    N1A n1a10 = lq7.A00;
                                                    C18N.A0V(n1a10.A0u).markerAnnotate(9699343, lq7.A01.get(), "isProfileSwitch", lq7.A02);
                                                    NotificationChannelsManager notificationChannelsManager = (NotificationChannelsManager) n1a10.A0l.get();
                                                    C1BN.A09();
                                                    if (C273418w.A0D(notificationChannelsManager.A04) == C02P.A0D) {
                                                        Context context2 = notificationChannelsManager.A00;
                                                        if (context2.getApplicationInfo().targetSdkVersion < 26 || (userA0Y = C18P.A0Y()) == null) {
                                                            return;
                                                        }
                                                        InterfaceC76423fI interfaceC76423fI = (InterfaceC76423fI) C273418w.A0D(notificationChannelsManager.A01);
                                                        String str12 = userA0Y.A17;
                                                        if (interfaceC76423fI.Csg(str12) == null) {
                                                            C24750yX.A0C(str12);
                                                            NotificationManager notificationManager = (NotificationManager) context2.getSystemService(NotificationManager.class);
                                                            if (notificationManager == null) {
                                                                throw AnonymousClass001.A0O();
                                                            }
                                                            notificationManager.deleteNotificationChannelGroup(str12);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (this instanceof LQ6) {
                                                    LQ6 lq6 = (LQ6) this;
                                                    N1A n1a11 = lq6.A00;
                                                    QuickPerformanceLogger quickPerformanceLoggerA0V6 = C18N.A0V(n1a11.A0u);
                                                    int i11 = lq6.A01.get();
                                                    boolean z13 = lq6.A02;
                                                    quickPerformanceLoggerA0V6.markerAnnotate(9699343, i11, "isProfileSwitch", z13);
                                                    n1a11.A0i.get();
                                                    if (z13 || (c1b0A01 = AbstractC98824jb.A01((MobileConfigUnsafeContext) C272118f.A01(65775))) == null) {
                                                        return;
                                                    }
                                                } else {
                                                    if (this instanceof LPW) {
                                                        AccountSwitchPerfLogger accountSwitchPerfLoggerA003 = A00(((LPW) this).A00);
                                                        AccountSwitchPerfLogger.A01(accountSwitchPerfLoggerA003, "Auth_start");
                                                        if (accountSwitchPerfLoggerA003.A06()) {
                                                            AccountSwitchPerfLogger.A00(accountSwitchPerfLoggerA003).markerStart(2305672);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (this instanceof C45137LQd) {
                                                        FbnsLiteInitializer fbnsLiteInitializer2 = (FbnsLiteInitializer) ((C45137LQd) this).A01.A0T.get();
                                                        if (fbnsLiteInitializer2.A04.A03()) {
                                                            fbnsLiteInitializer2.A08(C18O.A0C().A02());
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (this instanceof C45136LQc) {
                                                        ((C4HM) ((MRF) ((C45136LQc) this).A01.A0P.get()).A01.get()).Afp().Cct();
                                                        return;
                                                    }
                                                    if (this instanceof C45135LQb) {
                                                        final C1Z9 c1z92 = (C1Z9) ((C45135LQb) this).A01.A0k.get();
                                                        c1z92.A0L = false;
                                                        final FbUserSession fbUserSessionA013 = C1BN.A01();
                                                        AbstractC93734aB.A0I(c1z92.A07).post(new Runnable() { // from class: X.OBz
                                                            public static final String __redex_internal_original_name = "MqttPushServiceManager$$ExternalSyntheticLambda4";

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                C1Z9.A06(c1z92, true);
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    if (this instanceof C45134LQa) {
                                                        PushInitializer pushInitializer2 = (PushInitializer) ((C45134LQa) this).A01.A0t.get();
                                                        if (pushInitializer2.A01 != C02P.A0X) {
                                                            C02M.A05("PushInitializer.authComplete", 505503887);
                                                            try {
                                                                pushInitializer2.A03("PushInitializer.onLogin");
                                                                PushInitializer.A00(C1BN.A06(C18Q.A09()), pushInitializer2);
                                                                i2 = 501281572;
                                                                C02M.A00(i2);
                                                                return;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                i = -110917973;
                                                                C02M.A00(i);
                                                                throw th;
                                                            }
                                                        }
                                                        return;
                                                    }
                                                    if (this instanceof LQZ) {
                                                        C48104Mtn c48104Mtn = (C48104Mtn) ((LQZ) this).A01.A0U.get();
                                                        try {
                                                            Context context3 = c48104Mtn.A00;
                                                            context3.getPackageManager().getPackageInfo("com.facebook.appmanager", 0);
                                                            C48314Mz8 c48314Mz8 = c48104Mtn.A03;
                                                            C18N.A0Q(c48104Mtn.A01).BGI(AbstractC40583JJz.A01, null);
                                                            c48314Mz8.A00(context3, c48104Mtn.A02.A01());
                                                            return;
                                                        } catch (PackageManager.NameNotFoundException unused4) {
                                                            return;
                                                        }
                                                    }
                                                    if (this instanceof LQY) {
                                                        C58632jz c58632jz2 = ((C47786MoE) ((LQY) this).A01.A11.get()).A00;
                                                        synchronized (c58632jz2) {
                                                            c58632jz2.A04 = true;
                                                            c58632jz = c58632jz2;
                                                        }
                                                    } else {
                                                        if (this instanceof LQX) {
                                                            MessengerAccountCustomDataListener messengerAccountCustomDataListener2 = (MessengerAccountCustomDataListener) ((LQX) this).A01.A0c.get();
                                                            synchronized (messengerAccountCustomDataListener2) {
                                                                C18N.A0Q(messengerAccountCustomDataListener2.A04).CmX(messengerAccountCustomDataListener2.A06, C1DM.A7S);
                                                                MessengerAccountCustomDataListener.A00(messengerAccountCustomDataListener2);
                                                            }
                                                            return;
                                                        }
                                                        if (this instanceof LQW) {
                                                            LQW lqw = (LQW) this;
                                                            C43W c43w2 = (C43W) lqw.A01.A0y.get();
                                                            AuthenticationResult authenticationResult = lqw.A00;
                                                            if (authenticationResult != null) {
                                                                String str13 = ((AuthenticationResultImpl) authenticationResult).A00.A03;
                                                                AbstractC93764aE.A0i();
                                                                c43w2.A00.A00(str13);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (this instanceof LQV) {
                                                            LQV lqv = (LQV) this;
                                                            LoggedInUserCrypto.AuthListener authListener2 = (LoggedInUserCrypto.AuthListener) lqv.A01.A09.get();
                                                            AuthenticationResult authenticationResult2 = lqv.A00;
                                                            if (authenticationResult2 == null) {
                                                                authListener2.A02.DBI("com.facebook.crypto.module.LoggedInUserCrypto$AuthListener", "AuthenticationResult is null");
                                                                z = false;
                                                                LoggedInUserCrypto.A01(authListener2.A03, false);
                                                                settableFuture = LoggedInUserCrypto.A06;
                                                            } else {
                                                                LoggedInUserCrypto loggedInUserCrypto2 = authListener2.A03;
                                                                AbstractC29151Hw abstractC29151Hw = LoggedInUserCrypto.A07;
                                                                synchronized (loggedInUserCrypto2) {
                                                                    AuthenticationResultImpl authenticationResultImpl = (AuthenticationResultImpl) authenticationResult2;
                                                                    String str14 = authenticationResultImpl.A05;
                                                                    String str15 = authenticationResultImpl.A06;
                                                                    if (str15 == null) {
                                                                        str15 = "";
                                                                    }
                                                                    String str16 = authenticationResultImpl.A07;
                                                                    if (str16 == null) {
                                                                        str16 = "";
                                                                    }
                                                                    try {
                                                                        try {
                                                                            LoggedInUserCrypto.A00(AbstractC22358AkJ.A0N(FbInjector.A00()), loggedInUserCrypto2, str14);
                                                                            InterfaceC89464Fh interfaceC89464Fh = loggedInUserCrypto2.A00;
                                                                            if (TextUtils.isEmpty(str15)) {
                                                                                bArrA05 = null;
                                                                            } else {
                                                                                try {
                                                                                    bArrA05 = LoggedInUserCrypto.A07.A05(str15);
                                                                                } catch (IllegalArgumentException e4) {
                                                                                    throw new MLV("Incorrect key, invalid hex", e4);
                                                                                }
                                                                            }
                                                                            if (TextUtils.isEmpty(str16)) {
                                                                                bArrA052 = null;
                                                                            } else {
                                                                                try {
                                                                                    bArrA052 = LoggedInUserCrypto.A07.A05(str16);
                                                                                } catch (IllegalArgumentException e5) {
                                                                                    throw new MLV("Incorrect key, invalid hex", e5);
                                                                                }
                                                                            }
                                                                            interfaceC89464Fh.Bhv(str14, bArrA05, bArrA052);
                                                                        } catch (C39U e6) {
                                                                            loggedInUserCrypto2.A02.softReport("com.facebook.crypto.module.LoggedInUserCrypto", "Cannot enable encryption for user", e6);
                                                                        } catch (MLV e7) {
                                                                            loggedInUserCrypto2.A02.softReport("com.facebook.crypto.module.LoggedInUserCrypto", "Cannot enable encryption for user", e7);
                                                                        }
                                                                    } catch (Exception e8) {
                                                                        loggedInUserCrypto2.A02.softReport("com.facebook.crypto.module.LoggedInUserCrypto", "Unexpected error configuring encryption", e8);
                                                                    }
                                                                }
                                                                settableFuture = LoggedInUserCrypto.A06;
                                                                z = true;
                                                            }
                                                            ECG.A1S(settableFuture, z);
                                                            return;
                                                        }
                                                        if (this instanceof LQU) {
                                                            ConditionalWorkerManager conditionalWorkerManager2 = (ConditionalWorkerManager) ((LQU) this).A01.A0G.get();
                                                            conditionalWorkerManager2.A03.execute(new RunnableC49990O7k(conditionalWorkerManager2));
                                                            return;
                                                        }
                                                        if (this instanceof LQT) {
                                                            final C467323u c467323u2 = ((C3GG) ((LQT) this).A01.A0Z.get()).A00;
                                                            if (c467323u2 != null) {
                                                                final boolean z14 = true;
                                                                C18N.A14(c467323u2.A00.A05).execute(new L7C() { // from class: X.30j
                                                                    public static final String __redex_internal_original_name = "JobOrchestratorImpl$1$1";

                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    {
                                                                        super("JobOrchestratorManagementThread", "LoginLogoutUpdateMgmtJob");
                                                                    }

                                                                    @Override // java.lang.Runnable
                                                                    public void run() {
                                                                        boolean z82 = z14;
                                                                        C02M.A07("JobOrchestrator/mgmt/LoginLogoutUpdate/[%b]", Boolean.valueOf(z82), -1089293522);
                                                                        try {
                                                                            C467223t c467223t = c467323u2.A00;
                                                                            ((AnonymousClass241) c467223t.A02.A07.get()).A00.set(z82);
                                                                            ((AnonymousClass241) c467223t.A01.A07.get()).A00.set(z82);
                                                                            C02M.A00(404318697);
                                                                        } catch (Throwable th22) {
                                                                            C02M.A00(-482384092);
                                                                            throw th22;
                                                                        }
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (this instanceof LQS) {
                                                            C461020s c461020s2 = (C461020s) ((LQS) this).A01.A14.get();
                                                            C461020s.A00(c461020s2, 5, C18P.A0D(c461020s2.A02));
                                                            return;
                                                        }
                                                        if (this instanceof LQR) {
                                                            ((C80983pT) ((LQR) this).A01.A0V.get()).A01 = null;
                                                            return;
                                                        }
                                                        if (this instanceof LQQ) {
                                                            FBReliableMediaMonitor fBReliableMediaMonitor = (FBReliableMediaMonitor) ((LQQ) this).A01.A0K.get();
                                                            synchronized (fBReliableMediaMonitor) {
                                                                ((ReliableMediaMonitor) fBReliableMediaMonitor.A05.getValue()).login();
                                                                c48453N5t2 = fBReliableMediaMonitor;
                                                            }
                                                        } else {
                                                            if (this instanceof LQP) {
                                                                C31951Xi c31951Xi2 = (C31951Xi) ((LQP) this).A01.A0r.get();
                                                                c31951Xi2.A00 = null;
                                                                c31951Xi2.A01 = false;
                                                                return;
                                                            }
                                                            if (this instanceof LQO) {
                                                                LQO lqo = (LQO) this;
                                                                MUV muv2 = (MUV) lqo.A01.A0p.get();
                                                                AuthenticationResult authenticationResult3 = lqo.A00;
                                                                C48087MtP c48087MtP6 = lqo.A02;
                                                                if (!C18O.A1Y(C273418w.A0D(muv2.A01), true)) {
                                                                    new RunnableC50083OBv(authenticationResult3, c48087MtP6).run();
                                                                    return;
                                                                } else {
                                                                    if (C273418w.A0K(muv2.A02)) {
                                                                        FbUserSession fbUserSession7 = C19p.A07;
                                                                        ((MZQ) C273418w.A0D(muv2.A03)).A00(C273418w.A04(muv2.A04), new C49528Nq2(1, authenticationResult3, c48087MtP6, muv2), 1000L, false);
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                            }
                                                            if (this instanceof LQN) {
                                                                ((NotificationChannelsManager) ((LQN) this).A01.A0l.get()).A02();
                                                                return;
                                                            }
                                                            if (this instanceof LQM) {
                                                                LQM lqm = (LQM) this;
                                                                final C3I3 c3i3 = (C3I3) lqm.A01.A0f.get();
                                                                if (lqm.A00 == null) {
                                                                    C18960nH.A0E(C3I3.A03, "authenticationResult is null");
                                                                    return;
                                                                } else {
                                                                    C29131Ht.A00((C29131Ht) C272118f.A01(16545), "msys_auth_complete");
                                                                    ((AnonymousClass194) ((AnonymousClass497) C273418w.A0D(c3i3.A01))).A0E.add(new Runnable() { // from class: X.3Wt
                                                                        public static final String __redex_internal_original_name = "MessengerMsysLoginLifecycleManager$onAuthComplete$1";

                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            C3I3 c3i32 = c3i3;
                                                                            try {
                                                                                ((C1GI) C273418w.A0D(c3i32.A02)).A00(c3i32.A00);
                                                                            } catch (Exception e9) {
                                                                                C18960nH.A0H(C3I3.A03, "Exception during MSYS Bootstrap", e9);
                                                                            }
                                                                        }
                                                                    });
                                                                    return;
                                                                }
                                                            }
                                                            if (this instanceof LQL) {
                                                                CriticalAuthDataSetter.A00((CriticalAuthDataSetter) ((LQL) this).A01.A0H.get());
                                                                return;
                                                            }
                                                            if (this instanceof LQK) {
                                                                LQK lqk = (LQK) this;
                                                                C48034MsU c48034MsU3 = (C48034MsU) lqk.A01.A0h.get();
                                                                AuthenticationResult authenticationResult4 = lqk.A00;
                                                                C48087MtP c48087MtP7 = lqk.A02;
                                                                if (c48087MtP7 != null) {
                                                                    String str17 = c48087MtP7.A00;
                                                                    if ("auth_messenger_page_account_switch".equals(str17) || "auth_messenger_page_to_admin_account_switch".equals(str17)) {
                                                                        return;
                                                                    }
                                                                }
                                                                if (authenticationResult4 != null) {
                                                                    FbUserSession fbUserSession8 = C19p.A07;
                                                                    c48034MsU3.A02.A03(C273418w.A04(c48034MsU3.A01));
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (this instanceof LQJ) {
                                                                MessengerNotificationChannelInitializer messengerNotificationChannelInitializer = (MessengerNotificationChannelInitializer) ((LQJ) this).A01.A0g.get();
                                                                messengerNotificationChannelInitializer.A00 = false;
                                                                messengerNotificationChannelInitializer.A08.schedule(new RunnableC114655aF(C18P.A0K(), messengerNotificationChannelInitializer), 3200L, TimeUnit.MILLISECONDS);
                                                                return;
                                                            }
                                                            if (this instanceof LQI) {
                                                                LQI lqi = (LQI) this;
                                                                C101684om c101684om2 = (C101684om) lqi.A01.A0C.get();
                                                                AuthenticationResult authenticationResult5 = lqi.A00;
                                                                C48087MtP c48087MtP8 = lqi.A02;
                                                                if (!"auth_messenger_page_to_admin_account_switch".equals(c48087MtP8 != null ? c48087MtP8.A00 : null)) {
                                                                    if (!"auth_messenger_page_account_switch".equals(c48087MtP8 != null ? c48087MtP8.A00 : null)) {
                                                                        return;
                                                                    }
                                                                }
                                                                c101684om2.A00 = authenticationResult5 != null ? ((AuthenticationResultImpl) authenticationResult5).A06 : null;
                                                                return;
                                                            }
                                                            if (this instanceof LQH) {
                                                                LQH lqh = (LQH) this;
                                                                C110175Ei c110175Ei2 = (C110175Ei) lqh.A01.A0z.get();
                                                                AuthenticationResult authenticationResult6 = lqh.A00;
                                                                C24750yX.A0F(authenticationResult6);
                                                                String str18 = ((AuthenticationResultImpl) authenticationResult6).A05;
                                                                C24750yX.A0F(str18);
                                                                if (!C29101Hq.A00(AppContext.A01()).getBoolean(AbstractC10760Rg.A0Z("ShouldCacheThreadsDB", str18), false)) {
                                                                    return;
                                                                }
                                                                File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0m(c110175Ei2.A06, str18, ".enc", '-'));
                                                                if (fileA0G.exists()) {
                                                                    C273418w c273418w = c110175Ei2.A03;
                                                                    try {
                                                                        LoggedInUserCrypto loggedInUserCrypto3 = (LoggedInUserCrypto) C273418w.A0D(((ThreadsDbCacherCryptoHelper) C273418w.A0D(c273418w)).A00);
                                                                        synchronized (ThreadsDbCacherDEKConfigureSetter.A02) {
                                                                            threadsDbCacherDEKConfigureSetter = ThreadsDbCacherDEKConfigureSetter.A00;
                                                                            if (threadsDbCacherDEKConfigureSetter == null) {
                                                                                threadsDbCacherDEKConfigureSetter = new ThreadsDbCacherDEKConfigureSetter();
                                                                                ThreadsDbCacherDEKConfigureSetter.A00 = threadsDbCacherDEKConfigureSetter;
                                                                            }
                                                                        }
                                                                        loggedInUserCrypto3.A02(threadsDbCacherDEKConfigureSetter);
                                                                    } catch (Exception e9) {
                                                                        if (!(e9 instanceof C79153m3) && !(e9 instanceof C79163m4)) {
                                                                            throw e9;
                                                                        }
                                                                        C18960nH.A0Q("ThreadsDbCacherCryptoHelper", e9, "Cannot configure DEK!");
                                                                    }
                                                                    try {
                                                                        C0M4 c0m48 = c273418w.A00;
                                                                        byte[] andDecryptStoredThreadsDbCacherKey = ((ThreadsDbCacherCryptoHelper) c0m48.get()).getAndDecryptStoredThreadsDbCacherKey(str18);
                                                                        try {
                                                                            File fileA0G2 = AnonymousClass001.A0G(c110175Ei2.A06);
                                                                            ThreadsDbCacherCryptoHelper threadsDbCacherCryptoHelper = (ThreadsDbCacherCryptoHelper) c0m48.get();
                                                                            synchronized (threadsDbCacherCryptoHelper) {
                                                                                C1NW c1nw = new C1NW();
                                                                                Integer num = C0RG.A01;
                                                                                AbstractC272018e.A0F((HTL) C273418w.A0D(threadsDbCacherCryptoHelper.A01));
                                                                                try {
                                                                                    C49292NlS c49292NlS = new C49292NlS();
                                                                                    c49292NlS.A01 = andDecryptStoredThreadsDbCacherKey;
                                                                                    c49292NlS.A00 = C273318u.A00(131250);
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    AbstractC272018e.A0D();
                                                                                    C30691Pd c30691Pd = new C30691Pd(c49292NlS, c1nw, num);
                                                                                    FileInputStream fileInputStream = new FileInputStream(fileA0G);
                                                                                    try {
                                                                                        FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0G2);
                                                                                        try {
                                                                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) fileA0G.length());
                                                                                            try {
                                                                                                C46544MEr c46544MErA00 = c30691Pd.A00(ThreadsDbCacherCryptoHelper.A02, fileInputStream);
                                                                                                try {
                                                                                                    n1j = ThreadsDbCacherCryptoHelper.A03;
                                                                                                    C24750yX.A0F(c46544MErA00);
                                                                                                    synchronized (n1j) {
                                                                                                        byte[] bArr = new byte[131072];
                                                                                                        while (true) {
                                                                                                            int i12 = c46544MErA00.read(bArr);
                                                                                                            if (i12 == -1) {
                                                                                                                break;
                                                                                                            } else {
                                                                                                                byteArrayOutputStream.write(bArr, 0, i12);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    fileOutputStreamA0b.write(byteArrayOutputStream.toByteArray());
                                                                                                    c46544MErA00.close();
                                                                                                    byteArrayOutputStream.close();
                                                                                                    fileOutputStreamA0b.close();
                                                                                                    fileInputStream.close();
                                                                                                } finally {
                                                                                                }
                                                                                            } finally {
                                                                                            }
                                                                                        } finally {
                                                                                        }
                                                                                    } catch (Throwable th8) {
                                                                                        try {
                                                                                            throw th8;
                                                                                        } catch (Throwable th9) {
                                                                                            C0GM.A00(fileInputStream, th8);
                                                                                            throw th9;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th10) {
                                                                                    AbstractC272018e.A0D();
                                                                                    throw th10;
                                                                                }
                                                                            }
                                                                            if (fileA0G2.length() > 0) {
                                                                                byte[] bArrA00 = n1j.A00(str18, "sequence_id", andDecryptStoredThreadsDbCacherKey);
                                                                                long jA00 = bArrA00 != null ? C2L7.A00(bArrA00) : -1L;
                                                                                byte[] bArrA002 = n1j.A00(str18, "sync_token", andDecryptStoredThreadsDbCacherKey);
                                                                                String strA0v = bArrA002 != null ? AbstractC44810L6p.A0v(bArrA002) : null;
                                                                                byte[] bArrA003 = n1j.A00(str18, AbstractC93724aA.A00(1275), andDecryptStoredThreadsDbCacherKey);
                                                                                long jA002 = bArrA003 != null ? C2L7.A00(bArrA003) : -1L;
                                                                                byte[] bArrA004 = n1j.A00(str18, AbstractC93724aA.A00(1259), andDecryptStoredThreadsDbCacherKey);
                                                                                boolean z15 = true;
                                                                                if (bArrA004 != null && bArrA004.length == 1 && bArrA004[0] != 1) {
                                                                                    z15 = false;
                                                                                }
                                                                                if (jA00 != -1 && strA0v != null && jA002 != -1) {
                                                                                    ((C32972FgO) c110175Ei2.A02.get()).A01(jA00);
                                                                                    GE5 ge5 = (GE5) c110175Ei2.A01.get();
                                                                                    Pair pairA0e = AbstractC36435HSq.A0e(AbstractC101554oX.A08, strA0v);
                                                                                    EnumC28011By enumC28011By = EnumC28011By.A0M;
                                                                                    Pair pairA0e2 = AbstractC36435HSq.A0e(AbstractC101554oX.A01(enumC28011By), String.valueOf(jA002));
                                                                                    Pair pairA0e3 = AbstractC36435HSq.A0e(AbstractC101554oX.A00(enumC28011By), String.valueOf(z15));
                                                                                    if (((C34101G5h) C273418w.A0D(c110175Ei2.A05)).A00) {
                                                                                        ImmutableList immutableListM413of = ImmutableList.m413of((Object) pairA0e, (Object) pairA0e2, (Object) pairA0e3);
                                                                                        ContentValues[] contentValuesArr = new ContentValues[immutableListM413of.size()];
                                                                                        for (int i13 = 0; i13 < immutableListM413of.size(); i13++) {
                                                                                            ContentValues contentValues = new ContentValues();
                                                                                            contentValuesArr[i13] = contentValues;
                                                                                            contentValues.put("key", ((C4JC) ((Pair) immutableListM413of.get(i13)).first).A01());
                                                                                            contentValuesArr[i13].put("value", (String) ((Pair) immutableListM413of.get(i13)).second);
                                                                                        }
                                                                                        ge5.A00.bulkInsert(ge5.A01, contentValuesArr);
                                                                                    } else {
                                                                                        ge5.A03((C4JC) pairA0e.first, (String) pairA0e.second);
                                                                                        ge5.A03((C4JC) pairA0e2.first, (String) pairA0e2.second);
                                                                                        ge5.A03((C4JC) pairA0e3.first, (String) pairA0e3.second);
                                                                                    }
                                                                                }
                                                                                ((C1OF) C273418w.A0D(c110175Ei2.A04)).A0N(false);
                                                                            }
                                                                        } catch (C79173m6 | IOException e10) {
                                                                            C18960nH.A0Q("SwitchAccountThreadsDbCacher", e10, "Cannot decrypt and restore threads db! ");
                                                                        }
                                                                        fileA0G.delete();
                                                                        c110175Ei2.A03.get();
                                                                        N1J n1j2 = ThreadsDbCacherCryptoHelper.A03;
                                                                        c48453N5t = ThreadsDbCacherDEKConfigureSetter.A02;
                                                                        synchronized (c48453N5t) {
                                                                            C48453N5t.A00(c48453N5t);
                                                                            ThreadsDbCacherDEKConfigureSetter.A00 = null;
                                                                            c48453N5t2 = c48453N5t;
                                                                        }
                                                                    } catch (ThreadsDbCacherCryptoHelper.DEKNotAvailableException | ThreadsDbCacherCryptoHelper.ThreadsDbCacherKeyNotAvailableException e11) {
                                                                        C18960nH.A0Q("SwitchAccountThreadsDbCacher", e11, "Cannot get crypto key!");
                                                                        c273418w.get();
                                                                        N1J n1j3 = ThreadsDbCacherCryptoHelper.A03;
                                                                        C48453N5t c48453N5t3 = ThreadsDbCacherDEKConfigureSetter.A02;
                                                                        synchronized (c48453N5t3) {
                                                                            C48453N5t.A00(c48453N5t3);
                                                                            ThreadsDbCacherDEKConfigureSetter.A00 = null;
                                                                            c48453N5t2 = c48453N5t3;
                                                                        }
                                                                    }
                                                                } else {
                                                                    fileA0G.delete();
                                                                    c110175Ei2.A03.get();
                                                                    N1J n1j22 = ThreadsDbCacherCryptoHelper.A03;
                                                                    c48453N5t = ThreadsDbCacherDEKConfigureSetter.A02;
                                                                    synchronized (c48453N5t) {
                                                                    }
                                                                }
                                                            } else {
                                                                if (this instanceof LQG) {
                                                                    ((C105064wO) C273418w.A0D(((C47917MqS) ((LQG) this).A01.A08.get()).A01)).A00();
                                                                    return;
                                                                }
                                                                if (this instanceof LQF) {
                                                                    LQF lqf = (LQF) this;
                                                                    AcraCriticalDataController acraCriticalDataController2 = (AcraCriticalDataController) lqf.A01.A05.get();
                                                                    AuthenticationResult authenticationResult7 = lqf.A00;
                                                                    if (authenticationResult7 != null) {
                                                                        String str19 = (String) acraCriticalDataController2.A04.get();
                                                                        Context context4 = acraCriticalDataController2.A00;
                                                                        C24750yX.A0B(context4);
                                                                        String str20 = ((AuthenticationResultImpl) authenticationResult7).A05;
                                                                        if (str19 == null) {
                                                                            str19 = "-4";
                                                                        }
                                                                        CriticalAppData.setUserId(context4, str20, str19);
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                if (this instanceof LQE) {
                                                                    accountSwitchPerfLoggerA00 = A00(((LQE) this).A01);
                                                                    str = "Auth_end";
                                                                } else if (this instanceof LPK) {
                                                                    accountSwitchPerfLoggerA00 = A00(((LPK) this).A00);
                                                                    str = "AlternativeTokenFetch_end";
                                                                } else if (this instanceof LPJ) {
                                                                    accountSwitchPerfLoggerA00 = A00(((LPJ) this).A00);
                                                                    str = "AlternativeTokenFetch_start";
                                                                } else if (this instanceof LPI) {
                                                                    accountSwitchPerfLoggerA00 = A00(((LPI) this).A00);
                                                                    str = "SSOAuth_end";
                                                                } else if (this instanceof LPE) {
                                                                    accountSwitchPerfLoggerA00 = A00(((LPE) this).A00);
                                                                    str = "SSOAuth_start";
                                                                } else if (this instanceof LPY) {
                                                                    LPY lpy = (LPY) this;
                                                                    accountSwitchPerfLoggerA00 = A00(lpy.A00);
                                                                    AccountSwitchPerfLogger.A00(accountSwitchPerfLoggerA00).markerAnnotate(2293791, "is_local_auth", lpy.A01.booleanValue());
                                                                    str = "FetchCredentials_end";
                                                                } else if (this instanceof LPD) {
                                                                    accountSwitchPerfLoggerA00 = A00(((LPD) this).A00);
                                                                    str = "FetchCredentials_start";
                                                                } else {
                                                                    if (this instanceof C45108LPa) {
                                                                        C48034MsU c48034MsU4 = (C48034MsU) ((C45108LPa) this).A00.A0h.get();
                                                                        FbUserSession fbUserSession9 = C19p.A07;
                                                                        AbstractC93754aD.A1E(c48034MsU4.A01);
                                                                        c48034MsU4.A02.A02();
                                                                        return;
                                                                    }
                                                                    if (this instanceof LPZ) {
                                                                        AccountSwitchPerfLogger accountSwitchPerfLoggerA004 = A00(((LPZ) this).A00);
                                                                        if (accountSwitchPerfLoggerA004.A06()) {
                                                                            AccountSwitchPerfLogger.A00(accountSwitchPerfLoggerA004).markerEnd(2293791, (short) 3);
                                                                            AccountSwitchPerfLogger.A00(accountSwitchPerfLoggerA004).markerEnd(2305672, (short) 3);
                                                                            accountSwitchPerfLoggerA004.A04.A00();
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    if (this instanceof LPX) {
                                                                        LPX lpx = (LPX) this;
                                                                        PushInitializer pushInitializer3 = (PushInitializer) lpx.A00.A0t.get();
                                                                        boolean z16 = lpx.A01;
                                                                        C02M.A05("PushInitializer.unregisterPushToken", -1009668307);
                                                                        try {
                                                                            for (InterfaceC164867mt interfaceC164867mt : pushInitializer3.A03) {
                                                                                C02M.A05(AnonymousClass001.A0Y(interfaceC164867mt), -778441243);
                                                                                try {
                                                                                    interfaceC164867mt.DH5("MAGIC_LOGOUT_TAG", z16);
                                                                                    C02M.A00(-1762145086);
                                                                                } catch (Throwable th11) {
                                                                                    C02M.A00(2041742605);
                                                                                    throw th11;
                                                                                }
                                                                            }
                                                                            i2 = -1708161397;
                                                                            C02M.A00(i2);
                                                                            return;
                                                                        } catch (Throwable th12) {
                                                                            th = th12;
                                                                            i = -376232048;
                                                                            C02M.A00(i);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    accountSwitchPerfLoggerA00 = A00(((LPC) this).A00);
                                                                    str = "UnregisterPushToken_end";
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return;
                        }
                        FBReliableMediaMonitor fBReliableMediaMonitor2 = (FBReliableMediaMonitor) ((C45123LPp) this).A00.A0K.get();
                        synchronized (fBReliableMediaMonitor2) {
                            ((ReliableMediaMonitor) fBReliableMediaMonitor2.A05.getValue()).logout();
                            c48453N5t2 = fBReliableMediaMonitor2;
                        }
                        return;
                    }
                    C45133LPz c45133LPz = (C45133LPz) this;
                    accountSwitchPerfLoggerA00 = A00(c45133LPz.A00);
                    if (c45133LPz.A01) {
                        return;
                    } else {
                        str = "AfterLogout";
                    }
                }
            }
            c1b0A01.A0M();
            return;
        }
        accountSwitchPerfLoggerA00 = A00(((LPS) this).A00);
        str = "ClearUserData_end";
        AccountSwitchPerfLogger.A01(accountSwitchPerfLoggerA00, str);
    }

    @Override // java.lang.Runnable
    public void run() {
        String simpleName;
        Class<?> cls;
        int i;
        String str = this.A07;
        String str2 = this.A08;
        C02M.A05(AbstractC10760Rg.A0b(str, str2, '.'), -783148024);
        try {
            try {
                QuickPerformanceLogger quickPerformanceLogger = this.A02;
                if (quickPerformanceLogger != null) {
                    AtomicInteger atomicInteger = this.A05;
                    if (atomicInteger == null) {
                        throw AnonymousClass001.A0O();
                    }
                    int iIncrementAndGet = atomicInteger.incrementAndGet();
                    try {
                        int i2 = this.A00;
                        quickPerformanceLogger.markerStart(i2, iIncrementAndGet, this.A03, this.A04);
                        A01();
                        quickPerformanceLogger.markerEnd(i2, iIncrementAndGet, (short) 2);
                    } catch (Exception e) {
                        quickPerformanceLogger.markerEnd(this.A00, iIncrementAndGet, (short) 3);
                        throw e;
                    }
                } else {
                    A01();
                }
            } catch (Exception e2) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                String str3 = this.A06;
                sbA0k.append(str3);
                sbA0k.append("Exception:");
                sbA0k.append(str);
                sbA0k.append(':');
                String strA0e = AnonymousClass001.A0e(str2, sbA0k);
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("There was a crash running AuthOperationListener ");
                sbA0k2.append(str);
                sbA0k2.append('.');
                sbA0k2.append(str2);
                String strA0n = C18P.A0n(AbstractC165597oP.A00(113), str3, sbA0k2);
                if (this.A09) {
                    Throwable cause = e2.getCause();
                    if (cause == null || (cls = cause.getClass()) == null || (simpleName = cls.getSimpleName()) == null) {
                        simpleName = "";
                    }
                    String message = e2.getMessage();
                    C18960nH.A0N("CollectiveAuthOperationListenerImpl", "OnBeforeLogout exception while calling it on %s, cause is %s, message is %s", "{{shortName}}", simpleName, message);
                    i = (message != null && AbstractC18130li.A0V(AbstractC76803hP.A0I(message), "bind", false)) ? -394422983 : 288090413;
                }
                C273418w.A06(this.A01).softReport(strA0e, strA0n, e2);
                throw e2;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(726040627);
            throw th;
        }
    }

    public OGL(Class cls, String str, String str2) {
        this(null, cls, "AuthComplete", str, str2, null, null, -1, true);
    }

    public OGL(QuickPerformanceLogger quickPerformanceLogger, Class cls, String str, String str2, String str3, String str4, AtomicInteger atomicInteger, int i, boolean z) {
        this.A06 = str;
        this.A07 = str2;
        this.A08 = str3;
        this.A02 = quickPerformanceLogger;
        this.A00 = i;
        this.A05 = atomicInteger;
        this.A03 = str4;
        this.A09 = z;
        if (cls != null) {
            this.A04 = AbstractC34521e6.A00(cls);
            this.A01 = AbstractC165607oQ.A0O();
            return;
        }
        throw AnonymousClass001.A0O();
    }
}
