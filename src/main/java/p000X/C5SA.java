package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewAdapterCallback;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.5SA */
/* loaded from: classes4.dex */
public final class C5SA {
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
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final Map A0H;
    public final Map A0I;

    static {
        C24750yX.A0C(C5SA.class.getName());
    }

    public C5SA(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 98354);
        this.A0G = AbstractC29061Hl.A02(fbUserSession, 66711);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 65966);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 65965);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 16751);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 68037);
        this.A0F = C273318u.A00(67523);
        this.A01 = C273518x.A00(16661);
        this.A0C = C273518x.A00(67340);
        this.A04 = C273518x.A00(66918);
        this.A0E = C273518x.A00(66917);
        this.A06 = C273518x.A00(66919);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = C273318u.A01(contextA00, 98313);
        this.A0A = C273518x.A00(68032);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 68027);
        this.A02 = C273518x.A00(16413);
        this.A0I = new HashMap();
        this.A0H = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SettableFuture A00(ThreadKey threadKey, C4II c4ii) throws NumberFormatException {
        boolean zContainsKey;
        C24750yX.A0G(threadKey, 0);
        SettableFuture settableFuture = new SettableFuture();
        if (threadKey.A1V()) {
            FetchThreadResult fetchThreadResult = FetchThreadResult.A0C;
            C24750yX.A0D(fetchThreadResult);
            settableFuture.set(fetchThreadResult);
        } else {
            Map map = this.A0I;
            synchronized (map) {
                zContainsKey = map.containsKey(threadKey);
            }
            if (zContainsKey) {
                settableFuture.setException(C18O.A0W("FetchThreadObserver is already created for threadKey: ", threadKey.A0z()));
            } else {
                C35261ff c35261ff = (C35261ff) this.A01.A00.get();
                StringBuilder sb = new StringBuilder();
                sb.append("msys_thread_query_subscribe:");
                sb.append(threadKey.A06);
                c35261ff.A01(sb.toString());
                C30571On c30571On = (C30571On) this.A0C.A00.get();
                FbUserSession fbUserSession = this.A00;
                C30571On.A00(c30571On).markerStart(5513388);
                int iHashCode = threadKey.A0z().hashCode();
                ((C94784cC) this.A0E.A00.get()).A04(fbUserSession, "primary_data_load_on_data_loaded_start", iHashCode);
                ((C1NX) this.A06.A00.get()).A00("primary_data_load_on_data_loaded_start");
                if (ThreadKey.A0a(threadKey)) {
                    boolean z = ((MobileConfigUnsafeContext) C1OH.A00((C1OH) this.A0A.A00.get())).Ac4(36317667929502472L);
                    C02M.A05("MsysThreadViewAdapter.startTincanMsysInitializerIfNeeded", -101334847);
                    try {
                        ((ExecutorService) this.A02.A00.get()).execute(new Runnable() { // from class: X.5SC
                            public static final String __redex_internal_original_name = "MsysThreadViewAdapter$startTincanMsysInitializerIfNeeded$1";
                            public final /* synthetic */ C5SA A01;

                            public C5SC(C5SA this) {
                                c5sa = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (ThreadKey.A0Y(threadKey)) {
                                    C5SA c5sa = c5sa;
                                    if (((C30341Nf) c5sa.A0F.A00.get()).A0F(c5sa.A00)) {
                                        ((C1X1) c5sa.A0G.A00.get()).A00();
                                        MessagingPerformanceLogger.A0K((MessagingPerformanceLogger) c5sa.A04.A00.get(), "is_armadillo", "true", MessagingPerformanceLogger.A0f);
                                    }
                                }
                            }
                        });
                        C02M.A00(-1244932690);
                        C37771kB c37771kB = (C37771kB) this.A03.A00.get();
                        int iA00 = C5SD.A00(threadKey);
                        C0M4 c0m4 = this.A0A.A00;
                        c0m4.get();
                        boolean zAc4 = ((MobileConfigUnsafeContext) C1OH.A00((C1OH) c0m4.get())).Ac4(36322439638043522L);
                        String strValueOf = String.valueOf(threadKey.A0x());
                        long jA0w = threadKey.A1U() ? threadKey.A03 : threadKey.A0w();
                        boolean zAc42 = ((MobileConfigUnsafeContext) C1OH.A00((C1OH) c0m4.get())).Ac4(36314700108145330L);
                        C5SE c5se = new MailboxOrca$ThreadViewDataObserverCallback() { // from class: X.5SE
                            public final /* synthetic */ C5SA A01;
                            public final /* synthetic */ C4II A02;
                            public final /* synthetic */ InterfaceC90164Io A03;
                            public final /* synthetic */ SettableFuture A04;

                            public C5SE(C5SA this, C4II c4ii2, InterfaceC90164Io interfaceC90164Io, SettableFuture settableFuture2) {
                                c5sa = this;
                                c4ii = c4ii2;
                                settableFuture = settableFuture2;
                                interfaceC90164Io = interfaceC90164Io;
                            }

                            @Override // com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback
                            public void callback(C112335Oa c112335Oa, C112345Ob c112345Ob, C112355Oc c112355Oc, C112365Od c112365Od, C112375Oe c112375Oe, C112385Of c112385Of, long j, long j2, int i, int i2, C5SJ c5sj, C5Xf c5Xf, C112395Og c112395Og, C180768er c180768er, Number number, Number number2, Number number3, String str) {
                                if (c112385Of == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                ThreadKey threadKey2 = threadKey;
                                int iHashCode2 = threadKey2.A0z().hashCode();
                                if (str != null) {
                                    C1ON.A00().Cjl(new MsysThreadViewAdapterCallback(str));
                                }
                                C5SA c5sa = c5sa;
                                C0M4 c0m42 = c5sa.A0E.A00;
                                C94784cC c94784cC = (C94784cC) c0m42.get();
                                FbUserSession fbUserSession2 = c5sa.A00;
                                c94784cC.A04(fbUserSession2, "primary_data_load_on_data_loaded_end", iHashCode2);
                                C0M4 c0m43 = c5sa.A06.A00;
                                ((C1NX) c0m43.get()).A00("primary_data_load_on_data_loaded_end");
                                ((C94784cC) c0m42.get()).A04(fbUserSession2, "primary_data_load_translation_start", iHashCode2);
                                ((C1NX) c0m43.get()).A00("primary_data_load_translation_start");
                                if (c112335Oa.mResultSet.getCount() != 0 && c112335Oa.mResultSet.getInteger(0, 1) != 0) {
                                    InterfaceC90164Io interfaceC90164Io = interfaceC90164Io;
                                    C5SL c5sl = new Runnable() { // from class: X.5SL
                                        public static final String __redex_internal_original_name = "MsysThreadViewAdapter$getThreadViewObserverCallback$1$callback$threadViewObserverCallback$1";
                                        public final /* synthetic */ int A00;
                                        public final /* synthetic */ int A01;
                                        public final /* synthetic */ int A02;
                                        public final /* synthetic */ ThreadKey A03;
                                        public final /* synthetic */ C5SA A04;
                                        public final /* synthetic */ C4II A05;
                                        public final /* synthetic */ C112375Oe A06;
                                        public final /* synthetic */ C112395Og A07;
                                        public final /* synthetic */ C112355Oc A08;
                                        public final /* synthetic */ C112345Ob A09;
                                        public final /* synthetic */ C112385Of A0A;
                                        public final /* synthetic */ C112335Oa A0B;
                                        public final /* synthetic */ C180768er A0C;
                                        public final /* synthetic */ C5Xf A0D;
                                        public final /* synthetic */ C5SJ A0E;
                                        public final /* synthetic */ InterfaceC90164Io A0F;
                                        public final /* synthetic */ SettableFuture A0G;

                                        public C5SL(ThreadKey threadKey22, C5SA c5sa2, C4II c4ii2, C112375Oe c112375Oe2, C112395Og c112395Og2, C112355Oc c112355Oc2, C112345Ob c112345Ob2, C112385Of c112385Of2, C112335Oa c112335Oa2, C180768er c180768er2, C5Xf c5Xf2, C5SJ c5sj2, InterfaceC90164Io interfaceC90164Io2, SettableFuture settableFuture2, int i3, int i22, int iHashCode22) {
                                            c5sa = c5sa2;
                                            threadKey = threadKey22;
                                            c112385Of = c112385Of2;
                                            i = i3;
                                            i = i22;
                                            c112335Oa = c112335Oa2;
                                            c112375Oe = c112375Oe2;
                                            c112345Ob = c112345Ob2;
                                            c112355Oc = c112355Oc2;
                                            c5sj = c5sj2;
                                            c5Xf = c5Xf2;
                                            c112395Og = c112395Og2;
                                            c180768er = c180768er2;
                                            interfaceC90164Io = interfaceC90164Io2;
                                            i = iHashCode22;
                                            settableFuture = settableFuture2;
                                            c4ii = c4ii2;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final C5SA c5sa2 = c5sa;
                                            C35261ff c35261ff2 = (C35261ff) c5sa2.A01.A00.get();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append("msys_thread_query_subscribe_callback:");
                                            ThreadKey threadKey3 = threadKey;
                                            sb2.append(threadKey3.A06);
                                            c35261ff2.A01(sb2.toString());
                                            C112385Of c112385Of2 = c112385Of;
                                            c112385Of2.mResultSet.getCount();
                                            C30571On c30571On2 = (C30571On) c5sa2.A0C.A00.get();
                                            FbUserSession fbUserSession3 = c5sa2.A00;
                                            C30571On.A00(c30571On2).markerPoint(5513388, "on_data_back");
                                            C02M.A05("CoreMsysAdapter.ThreadViewDataObserverCallback", 1011641544);
                                            int i3 = i;
                                            int i4 = i;
                                            C5SM c5sm = new C5SM(i3);
                                            synchronized (c5sa2.A0I) {
                                                c5sa2.A0H.put(threadKey3, c5sm);
                                            }
                                            C45G c45gA01 = ((C2M5) c5sa2.A0D.A00.get()).A01(threadKey3);
                                            C112335Oa c112335Oa2 = c112335Oa;
                                            C112375Oe c112375Oe2 = c112375Oe;
                                            C112345Ob c112345Ob2 = c112345Ob;
                                            C2N5 c2n5A07 = c45gA01.A07(C5SN.A00(c112375Oe2, c112395Og, c112355Oc, c112345Ob2, c112385Of2, c112335Oa2, c5Xf, c5sj));
                                            ThreadSummary threadSummary = c2n5A07.A00;
                                            C24750yX.A0C(threadSummary);
                                            ImmutableMap immutableMap = c2n5A07.A02;
                                            C24750yX.A0C(immutableMap);
                                            Parcelable.Creator creator = FetchThreadResult.CREATOR;
                                            final C113095Sc c113095Sc = new C113095Sc();
                                            ThreadKey threadKey4 = threadSummary.A0g;
                                            if (threadKey4 == null || Long.valueOf(threadKey4.A0w()) != -14L) {
                                                MessagesCollection messagesCollectionA05 = ((C113105Sd) c5sa2.A0B.A00.get()).A00(threadKey3).A05(threadSummary.A0U, threadKey3, c112385Of2, c180768er, threadSummary.A13, Boolean.valueOf(threadSummary.A2W), immutableMap, i3, i4);
                                                if (messagesCollectionA05 != null) {
                                                    c113095Sc.A02 = messagesCollectionA05;
                                                }
                                            }
                                            c113095Sc.A04 = threadSummary;
                                            c113095Sc.A05 = ThreadKey.A0k(threadKey3) ? C5Sb.TINCAN_DISAPPEARING : C5Sb.UNSPECIFIED;
                                            c113095Sc.A00 = System.currentTimeMillis();
                                            c113095Sc.A01 = DataFetchDisposition.A0D;
                                            ImmutableList immutableList = c2n5A07.A01;
                                            if (immutableList.isEmpty()) {
                                                C475527g c475527g = (C475527g) c5sa2.A09.A00.get();
                                                ImmutableList immutableListM411of = ImmutableList.m411of((Object) threadSummary);
                                                C24750yX.A0C(immutableListM411of);
                                                ImmutableList.Builder builder = ImmutableList.builder();
                                                C4GG it = immutableListM411of.iterator();
                                                C24750yX.A0C(it);
                                                while (it.hasNext()) {
                                                    C4GG it2 = ((ThreadSummary) it.next()).A1B.iterator();
                                                    C24750yX.A0C(it2);
                                                    while (it2.hasNext()) {
                                                        UserKey userKey = ((ThreadParticipant) it2.next()).A05.A0G;
                                                        EnumC27841Bf enumC27841Bf = userKey.type;
                                                        if (EnumC27841Bf.FACEBOOK == enumC27841Bf || EnumC27841Bf.FACEBOOK_CONTACT == enumC27841Bf) {
                                                            String str2 = userKey.f3830id;
                                                            C24750yX.A0C(str2);
                                                            builder.add((Object) Long.valueOf(Long.parseLong(str2)));
                                                        }
                                                    }
                                                }
                                                ImmutableList immutableListBuild = builder.build();
                                                C24750yX.A0C(immutableListBuild);
                                                boolean zAc43 = ((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(36322705926016332L);
                                                final SettableFuture settableFuture2 = settableFuture;
                                                final C4II c4ii2 = c4ii;
                                                c475527g.A08(new HNC() { // from class: X.8tf
                                                    @Override // p000X.HNC
                                                    public final void Bwj(ImmutableList immutableList2) {
                                                        C24750yX.A0G(immutableList2, 0);
                                                        C113095Sc c113095Sc2 = c113095Sc;
                                                        c113095Sc2.A06 = immutableList2;
                                                        FetchThreadResult fetchThreadResultA00 = c113095Sc2.A00();
                                                        C5SA c5sa3 = c5sa2;
                                                        C273418w.A0E(c5sa3.A02).execute(new Runnable() { // from class: X.5T3
                                                            public static final String __redex_internal_original_name = "MsysThreadViewAdapter$getThreadViewObserverCallback$1$callback$threadViewObserverCallback$1$2$1";
                                                            public final /* synthetic */ C5SA A00;
                                                            public final /* synthetic */ C4II A01;
                                                            public final /* synthetic */ FetchThreadResult A02;
                                                            public final /* synthetic */ SettableFuture A03;

                                                            public C5T3(C5SA c5sa32, C4II c4ii3, FetchThreadResult fetchThreadResultA002, SettableFuture settableFuture3) {
                                                                settableFuture = settableFuture3;
                                                                fetchThreadResult = fetchThreadResultA002;
                                                                c4ii = c4ii3;
                                                                c5sa = c5sa32;
                                                            }

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                SettableFuture settableFuture3 = settableFuture;
                                                                FetchThreadResult fetchThreadResult2 = fetchThreadResult;
                                                                settableFuture3.set(fetchThreadResult2);
                                                                c4ii.CQV(fetchThreadResult2);
                                                                C30571On.A00((C30571On) c5sa.A0C.A00.get()).markerEnd(5513388, (short) 2);
                                                            }
                                                        });
                                                    }
                                                }, immutableListBuild, zAc43, false);
                                            } else {
                                                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                                builderA0x.addAll(immutableList);
                                                Object objA0f = AbstractC93744aC.A0f(((C6D6) C273418w.A0D(c5sa2.A05)).A00, 66265);
                                                if (objA0f != null) {
                                                    builderA0x.add(objA0f);
                                                }
                                                c113095Sc.A06 = builderA0x.build();
                                                final FetchThreadResult fetchThreadResultA00 = c113095Sc.A00();
                                                Executor executorA0E = C273418w.A0E(c5sa2.A02);
                                                final SettableFuture settableFuture3 = settableFuture;
                                                final C4II c4ii3 = c4ii;
                                                executorA0E.execute(new Runnable() { // from class: X.3Ze
                                                    public static final String __redex_internal_original_name = "MsysThreadViewAdapter$getThreadViewObserverCallback$1$callback$threadViewObserverCallback$1$1";

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        SettableFuture settableFuture4 = settableFuture3;
                                                        FetchThreadResult fetchThreadResult2 = fetchThreadResultA00;
                                                        settableFuture4.set(fetchThreadResult2);
                                                        c4ii3.CQV(fetchThreadResult2);
                                                        C30571On.A00((C30571On) C273418w.A0D(c5sa2.A0C)).markerEnd(5513388, (short) 2);
                                                    }
                                                });
                                            }
                                            C02M.A00(2043004415);
                                            ((C94784cC) c5sa2.A0E.A00.get()).A04(fbUserSession3, "primary_data_load_translation_end", i);
                                            ((C1NX) c5sa2.A06.A00.get()).A00("primary_data_load_translation_end");
                                        }
                                    };
                                    if (!((MobileConfigUnsafeContext) interfaceC90164Io2).Ac4(36322877724904910L)) {
                                        c5sl.run();
                                        return;
                                    }
                                    C02M.A05("schedule#CoreMsysAdapter.ThreadViewDataObserverCallback", -1585059068);
                                    ((Handler) ((C1CN) C273418w.A0D(c5sa2.A07)).A04.getValue()).post(c5sl);
                                    C02M.A00(108111681);
                                    return;
                                }
                                c112335Oa2.mResultSet.getCount();
                                threadKey22.toString();
                                C4II c4ii2 = c4ii;
                                FetchThreadResult fetchThreadResult2 = FetchThreadResult.A0C;
                                C24750yX.A0D(fetchThreadResult2);
                                c4ii2.CQV(fetchThreadResult2);
                                c5sa2.A01(threadKey22);
                                settableFuture.set(fetchThreadResult2);
                                ((C94784cC) c0m42.get()).A04(fbUserSession2, "primary_data_load_translation_end", iHashCode22);
                                ((C1NX) c0m43.get()).A00("primary_data_load_translation_end");
                            }
                        };
                        c0m4.get();
                        boolean zA02 = ((C1OH) c0m4.get()).A02(threadKey);
                        boolean zA01 = ((C1OH) c0m4.get()).A01();
                        c0m4.get();
                        Long.parseLong(((FbUserSessionImpl) fbUserSession).A02);
                        c37771kB.A00(c5se, null, null, AbstractC84463wF.A01(), strValueOf, null, String.valueOf(iHashCode), iA00, 20, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, jA0w, true, zAc4, true, true, false, false, false, false, false, true, true, true, true, z, zAc42, false, zA02, zA01, AbstractC112195Nk.A00(fbUserSession).Ac4(54324717749796981L), false, false).D4A(new C187738sR(threadKey, this, 18));
                    } catch (Throwable th) {
                        C02M.A00(-293257534);
                        throw th;
                    }
                }
            }
        }
        if (((C30341Nf) this.A0F.A00.get()).A0E() && ThreadKey.A0Y(threadKey)) {
            boolean zAc43 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039921631L);
            final C5Q4 c5q4 = (C5Q4) this.A08.A00.get();
            if (!zAc43) {
                final long j = Long.parseLong(((FbUserSessionImpl) c5q4.A00).A02);
                ((C877146l) c5q4.A06.A00.get()).A03(Long.valueOf(j)).addResultCallback(new MailboxCallback() { // from class: X.5SF
                    @Override // com.facebook.msys.mca.MailboxCallback
                    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                        Number number;
                        C5Q8 c5q8 = (C5Q8) obj;
                        if (c5q8 == null || (number = c5q8.A00) == null || !c5q8.A02) {
                            C5Q4.A04(c5q4, c5q8, j);
                        } else {
                            C5Q4.A05(c5q4, new SettableFuture(), number);
                        }
                    }
                });
                return settableFuture2;
            }
            c5q4.A09();
        }
        return settableFuture2;
    }

    public final synchronized void A01(ThreadKey threadKey) {
        C5OS c5os;
        C24750yX.A0G(threadKey, 0);
        Map map = this.A0I;
        synchronized (map) {
            this.A0H.remove(threadKey);
            c5os = (C5OS) map.remove(threadKey);
        }
        if (c5os != null) {
            C35261ff c35261ff = (C35261ff) this.A01.A00.get();
            StringBuilder sb = new StringBuilder();
            sb.append("msys_thread_unregister:");
            sb.append(threadKey.A06);
            c35261ff.A01(sb.toString());
            c5os.DGk();
        }
    }
}
