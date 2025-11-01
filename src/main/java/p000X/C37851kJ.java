package p000X;

import android.content.Context;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.bugreporter.plugins.inbox.lifecycle.InboxLifecycleImplementation;
import com.facebook.messaging.inbox.loader.event.OnInboxDataChanged;
import com.facebook.messaging.integrity.threadlimits.plugins.core.inboxlifecyclesuspense.ThreadLimitsInboxLifecycleSuspenseListenerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.notify.permissions.plugins.inbox.inboxlifecycle.InboxLifecycleNotificationsPermissionImplementation;
import com.facebook.messaging.prefetcher.plugins.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.featurelimit.inboxlifecyclesuspense.FeatureLimitsInboxLifecycleSuspenseListener;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1kJ */
/* loaded from: classes2.dex */
public final class C37851kJ {
    public C37891kN A00;
    public InterfaceC875945w A01;
    public final C34631eO A02 = new C34631eO(200);
    public final C4GK A03 = new C2uF(this, 0);
    public final InterfaceC878747m A04 = new C62212rr(this, 1);

    @NeverInline
    public final void A00() {
        C37891kN c37891kN = this.A00;
        if (c37891kN == null) {
            C24750yX.A0O("lifecycleInterface");
            throw C0RU.createAndThrow();
        }
        C37881kM c37881kM = c37891kN.A00.A00;
        C18N.A19();
        C1YE c1ye = c37881kM.A0c;
        c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onFirstDrawCompletedNoTimeout");
        c1ye.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x010c A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #1 {all -> 0x0241, blocks: (B:143:0x0021, B:145:0x0027, B:150:0x0070, B:152:0x0078, B:246:0x022e, B:249:0x0239, B:250:0x023c, B:153:0x007e, B:155:0x0083, B:188:0x00f8, B:190:0x0100, B:185:0x00ee, B:191:0x0106, B:193:0x010c, B:195:0x0145, B:197:0x014d, B:198:0x0153, B:200:0x0157, B:233:0x01cb, B:235:0x01d3, B:230:0x01bf, B:236:0x01d9, B:238:0x01dd, B:240:0x021c, B:242:0x0224, B:156:0x008d, B:158:0x0095, B:174:0x00ce, B:175:0x00dd, B:173:0x00cb, B:159:0x009a, B:161:0x00a0, B:163:0x00a4, B:164:0x00a9, B:170:0x00c2, B:167:0x00af, B:169:0x00bf, B:179:0x00e3, B:180:0x00e6, B:182:0x00e8, B:183:0x00ec, B:146:0x002f, B:148:0x0041, B:149:0x006d, B:244:0x022c, B:194:0x0114, B:239:0x01e5, B:201:0x0161, B:203:0x0169, B:219:0x01a1, B:220:0x01b0, B:204:0x016e, B:206:0x0174, B:208:0x0178, B:209:0x017d, B:215:0x0196, B:212:0x0183, B:214:0x0193, B:224:0x01b6, B:225:0x01b9, B:227:0x01bb, B:228:0x01bd), top: B:258:0x0021, inners: #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x01dd A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #1 {all -> 0x0241, blocks: (B:143:0x0021, B:145:0x0027, B:150:0x0070, B:152:0x0078, B:246:0x022e, B:249:0x0239, B:250:0x023c, B:153:0x007e, B:155:0x0083, B:188:0x00f8, B:190:0x0100, B:185:0x00ee, B:191:0x0106, B:193:0x010c, B:195:0x0145, B:197:0x014d, B:198:0x0153, B:200:0x0157, B:233:0x01cb, B:235:0x01d3, B:230:0x01bf, B:236:0x01d9, B:238:0x01dd, B:240:0x021c, B:242:0x0224, B:156:0x008d, B:158:0x0095, B:174:0x00ce, B:175:0x00dd, B:173:0x00cb, B:159:0x009a, B:161:0x00a0, B:163:0x00a4, B:164:0x00a9, B:170:0x00c2, B:167:0x00af, B:169:0x00bf, B:179:0x00e3, B:180:0x00e6, B:182:0x00e8, B:183:0x00ec, B:146:0x002f, B:148:0x0041, B:149:0x006d, B:244:0x022c, B:194:0x0114, B:239:0x01e5, B:201:0x0161, B:203:0x0169, B:219:0x01a1, B:220:0x01b0, B:204:0x016e, B:206:0x0174, B:208:0x0178, B:209:0x017d, B:215:0x0196, B:212:0x0183, B:214:0x0193, B:224:0x01b6, B:225:0x01b9, B:227:0x01bb, B:228:0x01bd), top: B:258:0x0021, inners: #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01() {
        long j;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        int i;
        Object obj2;
        Object obj3;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj4;
        boolean zA0F;
        C37891kN c37891kN = this.A00;
        if (c37891kN == null) {
            C24750yX.A0O("lifecycleInterface");
            throw C0RU.createAndThrow();
        }
        C37881kM c37881kM = c37891kN.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c37881kM.A0c;
        c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onInitialRenderCompleted");
        try {
            if (C37881kM.A04(c37881kM)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.notify.permissions.inbox.inboxlifecycle.InboxLifecycleNotificationsPermissionImplementation", "onInitialRenderCompleted");
                try {
                    try {
                        final InboxLifecycleNotificationsPermissionImplementation inboxLifecycleNotificationsPermissionImplementation = c37881kM.A09;
                        if (((InterfaceC879447u) inboxLifecycleNotificationsPermissionImplementation.A09.A00.get()).D8T()) {
                            inboxLifecycleNotificationsPermissionImplementation.A00 = ((ScheduledExecutorService) C273418w.A0D(inboxLifecycleNotificationsPermissionImplementation.A08)).schedule(new Runnable() { // from class: X.3Wk
                                public static final String __redex_internal_original_name = "InboxLifecycleNotificationsPermissionImplementation$onInitialRenderCompleted$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InboxLifecycleNotificationsPermissionImplementation inboxLifecycleNotificationsPermissionImplementation2 = inboxLifecycleNotificationsPermissionImplementation;
                                    ((InterfaceC879447u) C273418w.A0D(inboxLifecycleNotificationsPermissionImplementation2.A09)).CrR(inboxLifecycleNotificationsPermissionImplementation2.A03);
                                }
                            }, C18N.A0A(C1DO.A07, C273418w.A09(inboxLifecycleNotificationsPermissionImplementation.A06), 36603287549713105L), TimeUnit.MILLISECONDS);
                            AbstractC119845kv.A00(C0RG.A00);
                        } else {
                            InboxLifecycleNotificationsPermissionImplementation.A00(inboxLifecycleNotificationsPermissionImplementation);
                        }
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (!zA0F) {
                            throw th;
                        }
                        i = 820237276;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (c37881kM.A0P != null) {
                obj2 = c37881kM.A0P;
                obj3 = C1Y5.A03;
                if (obj2 != obj3) {
                }
                if (c37881kM.A0K == null) {
                }
                if (c37881kM.A0K != obj3) {
                }
                return;
            }
            try {
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.wellbeing.reportingenforcement.featurelimit.inboxlifecyclesuspense.FeatureLimitsInboxLifecycleSuspenseListener");
                try {
                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.wellbeing.reportingenforcement.plugins.featurelimit.WellbeingReportingenforcementFeaturelimitKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        int i3 = AbstractC119905l1.A00;
                        if (i3 != i2 || (bool = AbstractC119905l1.A01) == null) {
                            if (AbstractC119905l1.A01 == null || i3 != i2) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.wellbeing.reportingenforcement.featurelimit.WellbeingReportingenforcementFeaturelimitKillSwitch");
                                try {
                                    try {
                                        AbstractC119905l1.A01 = true;
                                        AbstractC119905l1.A00 = i2;
                                    } finally {
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            }
                            zBooleanValue = AbstractC119905l1.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c37881kM.A0G = new FeatureLimitsInboxLifecycleSuspenseListener(c37881kM.A0Y, c37881kM.A0Z, c37881kM.A0a);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c37881kM.A0P = obj;
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, -1763805368);
                    }
                    obj2 = c37881kM.A0P;
                    obj3 = C1Y5.A03;
                    if (obj2 != obj3) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.wellbeing.reportingenforcement.featurelimit.inboxlifecyclesuspense.FeatureLimitsInboxLifecycleSuspenseListener", "onInitialRenderCompleted");
                        FeatureLimitsInboxLifecycleSuspenseListener featureLimitsInboxLifecycleSuspenseListener = c37881kM.A0G;
                        InterfaceC17500kW interfaceC17500kWA00 = C5U6.A00((C4GJ) AbstractC29061Hl.A06(featureLimitsInboxLifecycleSuspenseListener.A01, 16585), "ActiveReadOnlyFeatureLimit");
                        LifecycleOwner lifecycleOwner = featureLimitsInboxLifecycleSuspenseListener.A00;
                        AbstractC119865kx.A00(new C186478q6(featureLimitsInboxLifecycleSuspenseListener, null, 10), AbstractC43061un.A00(lifecycleOwner, AbstractC43031uk.A04(false)), FlowExtKt.flowWithLifecycle(interfaceC17500kWA00, lifecycleOwner.getLifecycle(), Lifecycle.State.STARTED));
                        long j4 = c1ye.A00;
                        if (Systrace.A0F(j4)) {
                            C0CT.A00(j4, 820237276);
                        }
                    }
                    if (c37881kM.A0K == null) {
                        try {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.integrity.threadlimits.core.inboxlifecyclesuspense.ThreadLimitsInboxLifecycleSuspenseListenerImplementation");
                            try {
                                Boolean boolBZU2 = c37881kM.A0b.BZU("com.facebook.messaging.integrity.threadlimits.plugins.core.IntegrityThreadlimitsCoreKillSwitch");
                                if (boolBZU2 != null) {
                                    zBooleanValue2 = boolBZU2.booleanValue();
                                } else {
                                    int i4 = C1Y5.A00;
                                    int i5 = AbstractC119915l3.A00;
                                    if (i5 != i4 || (bool2 = AbstractC119915l3.A01) == null) {
                                        if (AbstractC119915l3.A01 == null || i5 != i4) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A03("messaging.integrity.threadlimits.core.IntegrityThreadlimitsCoreKillSwitch");
                                            try {
                                                try {
                                                    AbstractC119915l3.A01 = true;
                                                    AbstractC119915l3.A00 = i4;
                                                } catch (Exception e3) {
                                                    throw e3;
                                                }
                                            } finally {
                                            }
                                        }
                                        zBooleanValue2 = AbstractC119915l3.A01.booleanValue();
                                    } else {
                                        zBooleanValue2 = bool2.booleanValue();
                                    }
                                }
                                if (zBooleanValue2) {
                                    c37881kM.A05 = new ThreadLimitsInboxLifecycleSuspenseListenerImplementation(c37881kM.A0Y, c37881kM.A0Z, c37881kM.A0a);
                                    obj4 = C1Y5.A02;
                                } else {
                                    obj4 = obj3;
                                }
                                c37881kM.A0K = obj4;
                                long j5 = c1ye.A00;
                                if (Systrace.A0F(j5)) {
                                    C0CT.A00(j5, -1763805368);
                                }
                            } catch (Exception e4) {
                                c37881kM.A0K = obj3;
                                throw e4;
                            }
                        } finally {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                            }
                            i = -1763805368;
                            C0CT.A00(j, i);
                            throw th;
                        }
                    }
                    if (c37881kM.A0K != obj3) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.integrity.threadlimits.core.inboxlifecyclesuspense.ThreadLimitsInboxLifecycleSuspenseListenerImplementation", "onInitialRenderCompleted");
                        ThreadLimitsInboxLifecycleSuspenseListenerImplementation threadLimitsInboxLifecycleSuspenseListenerImplementation = c37881kM.A05;
                        C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(threadLimitsInboxLifecycleSuspenseListenerImplementation.A01, 16585);
                        C273418w c273418wA00 = C273318u.A00(67959);
                        InterfaceC17500kW interfaceC17500kWA002 = C5U6.A00(c4gj, "ActiveThreadLimits");
                        LifecycleOwner lifecycleOwner2 = threadLimitsInboxLifecycleSuspenseListenerImplementation.A00;
                        AbstractC119865kx.A00(new C186478q6(threadLimitsInboxLifecycleSuspenseListenerImplementation, c273418wA00, null, 8), AbstractC43061un.A00(lifecycleOwner2, AbstractC43031uk.A04(true)), FlowExtKt.flowWithLifecycle(interfaceC17500kWA002, lifecycleOwner2.getLifecycle(), Lifecycle.State.RESUMED));
                        long j6 = c1ye.A00;
                        if (Systrace.A0F(j6)) {
                            C0CT.A00(j6, 820237276);
                        }
                    }
                    return;
                } catch (Exception e5) {
                    c37881kM.A0P = C1Y5.A03;
                    throw e5;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    public final void A02(Context context, FbUserSession fbUserSession, C62082rd c62082rd, AbstractC90674Kz abstractC90674Kz, C4B2 c4b2, InterfaceC875945w interfaceC875945w) {
        C24750yX.A0G(abstractC90674Kz, 2);
        this.A01 = interfaceC875945w;
        this.A00 = new C37891kN((C37871kL) C1Y5.A00("com_facebook_messaging_inbox_plugins_interfaces_fragment_lifecycle_FragmentLifecycleInterfaceSpec", "All", new Object[]{context, abstractC90674Kz, c62082rd.mFragmentManager, AbstractC35081fI.A00(c62082rd, this.A04), c4b2, fbUserSession, c62082rd}));
        c62082rd.A1T(this.A03);
    }

    public final void A03(C35581gE c35581gE) {
        long j;
        int i;
        String str;
        boolean z;
        final ImmutableList immutableListBuild;
        boolean zA00;
        Boolean bool;
        Object obj;
        C37891kN c37891kN = this.A00;
        if (c37891kN == null) {
            str = "lifecycleInterface";
        } else {
            C37881kM c37881kM = c37891kN.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onDataChanged");
            try {
                if (c37881kM.A0H == null) {
                    atomicInteger.getAndIncrement();
                    c1ye.A02("messaging.bugreporter.inbox.lifecycle.InboxLifecycleImplementation");
                    try {
                        try {
                            Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.bugreporter.plugins.inbox.BugreporterInboxKillSwitch");
                            if (boolBZU != null) {
                                zA00 = boolBZU.booleanValue();
                            } else {
                                int i2 = C1Y5.A00;
                                zA00 = (AbstractC480829u.A00 != i2 || (bool = AbstractC480829u.A01) == null) ? AbstractC480829u.A00(c1ye, atomicInteger, i2) : bool.booleanValue();
                            }
                            if (zA00) {
                                c37881kM.A01 = new InboxLifecycleImplementation(c37881kM.A0a, c37881kM.A0Y);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c37881kM.A0H = obj;
                            long j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, -1763805368);
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = -1763805368;
                            C0CT.A00(j, i);
                            throw th;
                        }
                    } catch (Exception e) {
                        c37881kM.A0H = C1Y5.A03;
                        throw e;
                    }
                }
                try {
                    if (c37881kM.A0H != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.bugreporter.inbox.lifecycle.InboxLifecycleImplementation", "onDataChanged");
                        try {
                            C481029x c481029x = (C481029x) AbstractC29061Hl.A06(c37881kM.A01.A00, 16757);
                            C33901cz c33901cz = c35581gE.A00;
                            Object obj2 = C37091iv.A04;
                            Object objA02 = c33901cz.A02(null, C37091iv.class);
                            if (objA02 != null) {
                                obj2 = objA02;
                            }
                            c481029x.A00 = (C37091iv) obj2;
                            long j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    }
                    if (C37881kM.A06(c37881kM)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.prefetcher.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher", "onDataChanged");
                        InboxLifecycleMessagesPrefetcher inboxLifecycleMessagesPrefetcher = c37881kM.A0C;
                        ReqContext reqContextA04 = C03H.A04("InboxLifecycleMessagesPrefetcher", 0);
                        try {
                            if (!c35581gE.A00().isEmpty()) {
                                final C21O c21o = (C21O) AbstractC29061Hl.A06(inboxLifecycleMessagesPrefetcher.A00, 66002);
                                C0M4 c0m4 = c21o.A06;
                                C21S c21s = (C21S) c0m4.get();
                                if (!c21s.A06.get()) {
                                    C29321Iv c29321Iv = (C29321Iv) c21s.A01.A00.get();
                                    synchronized (c29321Iv.A09) {
                                        z = c29321Iv.A02.indexOfKey(5505032) >= 0;
                                    }
                                    if (!z && !((StartupStateMachine) c21s.A05.A00.get()).A03() && (!c21s.A07.get())) {
                                        ThreadsCollection threadsCollectionA06 = ((C36611i3) c21o.A05.get()).A06(c21o.A03, EnumC28011By.A0M, EnumC28201Db.A02);
                                        C24750yX.A0C(threadsCollectionA06);
                                        c0m4.get();
                                        ImmutableList immutableListA00 = threadsCollectionA06.A00();
                                        if (immutableListA00.isEmpty()) {
                                            immutableListBuild = ImmutableList.m410of();
                                        } else {
                                            ImmutableList.Builder builder = ImmutableList.builder();
                                            C4GG c4ggA0e = C18N.A0e(immutableListA00);
                                            boolean z2 = false;
                                            while (c4ggA0e.hasNext()) {
                                                ThreadKey threadKey = (ThreadKey) c4ggA0e.next();
                                                if (z2) {
                                                    break;
                                                }
                                                if (threadKey.A15() || C18N.A1X(C1CO.A08(), 36319897018384151L)) {
                                                    builder.add((Object) threadKey);
                                                    z2 = true;
                                                }
                                            }
                                            immutableListBuild = builder.build();
                                        }
                                        C24750yX.A0C(immutableListBuild);
                                        if (!immutableListBuild.isEmpty()) {
                                            Runnable runnable = new Runnable() { // from class: X.5lM
                                                public static final String __redex_internal_original_name = "ForegroundThreadMessagesPrefetcher$prefetchThreadsWhenUiIdle$preFetchRunnable$1";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C02M.A07("ForegroundThreadMessagesPrefetcher.prefetchThreadsWhenUiIdle %s", "TopThreads", -1824479986);
                                                    try {
                                                        C21O c21o2 = c21o;
                                                        ((C21S) c21o2.A06.get()).A01(c21o2.A00, immutableListBuild);
                                                        C02M.A00(313498176);
                                                    } catch (Throwable th2) {
                                                        C02M.A00(-734436522);
                                                        throw th2;
                                                    }
                                                }
                                            };
                                            C1I7 c1i7A0M = C18P.A0M();
                                            c1i7A0M.A01 = runnable;
                                            c1i7A0M.A03("ForegroundPrefetchThreads");
                                            c1i7A0M.A04 = immutableListBuild.toString();
                                            c1i7A0M.A02("Foreground");
                                            C273418w.A0F(c1i7A0M.A01(), c21o.A07);
                                        }
                                    }
                                }
                                c21o.A09.A00.get();
                            }
                            if (reqContextA04 != null) {
                                reqContextA04.close();
                            }
                            long j4 = c1ye.A00;
                            if (Systrace.A0F(j4)) {
                                C0CT.A00(j4, 820237276);
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                C0GM.A00(reqContextA04, th2);
                                throw th3;
                            }
                        }
                    }
                    if (C37881kM.A02(c37881kM)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.inbox.fragment.core.markfolderseen.InboxMarkFolderSeenImplementation", "onDataChanged");
                        c37881kM.A03.A00 = (EnumC28011By) c35581gE.A00.A02(null, EnumC28011By.class);
                        long j5 = c1ye.A00;
                        if (Systrace.A0F(j5)) {
                            C0CT.A00(j5, 820237276);
                        }
                    }
                    c1ye.A00();
                    InterfaceC875945w interfaceC875945w = this.A01;
                    if (interfaceC875945w != null) {
                        interfaceC875945w.Cjl(new OnInboxDataChanged(c35581gE));
                        return;
                    }
                    str = "publisher";
                } catch (Throwable th4) {
                    th = th4;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = 820237276;
                    C0CT.A00(j, i);
                    throw th;
                }
            } catch (Throwable th5) {
                c1ye.A00();
                throw th5;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
