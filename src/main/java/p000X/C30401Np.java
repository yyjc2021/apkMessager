package p000X;

import android.os.Handler;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackFail;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCreate;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.msys.core.MsysFetchThreadListOperation;
import com.facebook.messaging.msys.core.MsysFetchThreadOperation;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orcaslim.mca.MailboxOrcaSlim$ThreadListObserverCallback;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1Np */
/* loaded from: classes2.dex */
public final class C30401Np implements C4H3 {
    public final C0M4 A00;
    public final FbUserSession A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final HashMap A0D;
    public final Set A0E;

    public C30401Np(FbUserSession fbUserSession) {
        this.A0C = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 67049);
        this.A09 = new C271918d(67925);
        this.A04 = new C271818c(16587);
        this.A08 = new C271818c(16588);
        this.A05 = new C271818c(68032);
        this.A0B = new C271818c(65752);
        this.A02 = new C271818c(16422);
        this.A03 = new C271818c(67351);
        this.A0D = new HashMap();
        this.A0E = new HashSet();
        this.A01 = fbUserSession;
        C29561Jx c29561Jx = (C29561Jx) C272118f.A01(67657);
        Integer num = C1C7.A00;
        this.A07 = new C29931Lm(fbUserSession, 67239);
        this.A06 = new C29931Lm(fbUserSession, 67238);
        this.A00 = new C29931Lm(fbUserSession, 32878);
        c29561Jx.A00(this);
        this.A0A = new C29931Lm(fbUserSession, 68058);
    }

    public synchronized MsysFetchThreadListOperation A00(EnumC28011By enumC28011By, EnumC28201Db enumC28201Db) {
        return (MsysFetchThreadListOperation) this.A0D.get(MsysFetchThreadListOperation.A00(enumC28011By, enumC28201Db));
    }

    public MsysFetchThreadOperation A01(ThreadKey threadKey) {
        C83303te c83303te = (C83303te) this.A00.get();
        synchronized (c83303te.A01) {
            MsysFetchThreadOperation msysFetchThreadOperation = c83303te.A00;
            if (msysFetchThreadOperation == null || !msysFetchThreadOperation.A07.equals(threadKey)) {
                return null;
            }
            return msysFetchThreadOperation;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:226:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x024d A[Catch: InterruptedException | ExecutionException -> 0x0279, all -> 0x02bb, TRY_ENTER, TryCatch #7 {InterruptedException | ExecutionException -> 0x0279, blocks: (B:227:0x024d, B:233:0x026d, B:233:0x026d, B:235:0x0274, B:235:0x0274, B:236:0x0278, B:236:0x0278, B:234:0x0271, B:234:0x0271), top: B:282:0x00d9, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FetchThreadListResult A02(EnumC28011By enumC28011By, EnumC28201Db enumC28201Db, int i) {
        int i2;
        MsysFetchThreadListOperation msysFetchThreadListOperation;
        FetchThreadListResult fetchThreadListResultA00;
        boolean z;
        SettableFuture settableFuture;
        int i3;
        C1O5 c1o5;
        int i4;
        int i5;
        switch (enumC28201Db.ordinal()) {
            case 5:
                i2 = 16;
                break;
            case 8:
                i2 = 1;
                break;
            case 10:
                i2 = 6;
                break;
            case 17:
                i2 = 2;
                break;
            case 18:
                i2 = 39;
                break;
            case 19:
                i2 = 40;
                break;
            default:
                i2 = 0;
                break;
        }
        String strA00 = MsysFetchThreadListOperation.A00(enumC28011By, enumC28201Db);
        synchronized (this) {
            HashMap map = this.A0D;
            msysFetchThreadListOperation = (MsysFetchThreadListOperation) map.get(strA00);
            if (msysFetchThreadListOperation == null) {
                FbUserSession fbUserSession = this.A01;
                C1O5 c1o52 = (C1O5) this.A06.get();
                msysFetchThreadListOperation = new MsysFetchThreadListOperation(fbUserSession, (C1OI) this.A03.get(), (C1OF) this.A04.get(), (C1OG) this.A08.get(), enumC28011By, (C1OH) this.A05.get(), (C1O8) this.A0C.get(), c1o52, (C1OJ) this.A0A.get(), (C1OA) this.A09.get(), (ExecutorService) this.A02.get(), i, i2);
                map.put(strA00, msysFetchThreadListOperation);
            }
        }
        C1OK c1ok = new C1OK();
        synchronized (msysFetchThreadListOperation) {
            fetchThreadListResultA00 = msysFetchThreadListOperation.A02;
            if (fetchThreadListResultA00 == null) {
                C02M.A05("MsysFetchThreadListOperation.doQuerySubscribe", -25880571);
                try {
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    synchronized (msysFetchThreadListOperation) {
                        try {
                            if (msysFetchThreadListOperation.A0J == null) {
                                msysFetchThreadListOperation.A0J = new SettableFuture();
                                z = true;
                            } else {
                                z = false;
                            }
                            atomicBoolean.set(z);
                            settableFuture = msysFetchThreadListOperation.A0J;
                        } finally {
                        }
                    }
                    EnumC28011By[] enumC28011ByArr = EnumC28011By.A04;
                    EnumC28011By enumC28011By2 = msysFetchThreadListOperation.A0B;
                    try {
                        try {
                        } catch (Throwable th) {
                            if (!atomicBoolean.get()) {
                                throw th;
                            }
                            C1ON.A00().Cjl(new MsysThreadListObserverCreate(enumC28011By2.dbName, "_end"));
                            throw th;
                        }
                    } catch (InterruptedException | ExecutionException e) {
                        C18960nH.A0H("com.facebook.messaging.msys.core.MsysFetchThreadListOperation", "failed to wait FetchThreadListResult", e);
                        fetchThreadListResultA00 = FetchThreadListResult.A00(enumC28011By2);
                        if (atomicBoolean.get()) {
                            C1ON.A00().Cjl(new MsysThreadListObserverCreate(enumC28011By2.dbName, "_end"));
                        }
                        i3 = -1110875988;
                    }
                    if (!atomicBoolean.get()) {
                        if (settableFuture != null) {
                        }
                        throw C0RU.createAndThrow();
                    }
                    C1ON.A00().Cjl(new MsysThreadListObserverCreate(enumC28011By2.dbName, "_start"));
                    try {
                        c1o5 = msysFetchThreadListOperation.A0C;
                        i4 = msysFetchThreadListOperation.A04;
                        i5 = msysFetchThreadListOperation.A05;
                        C02M.A05("MsysThreadListAdapter.fetchOrcaThreadListAsyncAndCreateObserver", 303632527);
                    } catch (InterruptedException | CancellationException | ExecutionException e2) {
                        C18960nH.A0H("com.facebook.messaging.msys.core.MsysFetchThreadListOperation", "ThreadListObserver could not be created", e2);
                        synchronized (msysFetchThreadListOperation) {
                            try {
                                SettableFuture settableFuture2 = msysFetchThreadListOperation.A0J;
                                msysFetchThreadListOperation.A0J = null;
                                Preconditions.checkState(C18O.A1W(settableFuture, settableFuture2));
                                settableFuture.set(FetchThreadListResult.A00(enumC28011By2));
                            } finally {
                            }
                        }
                    }
                    try {
                        C0M4 c0m4 = c1o5.A0L.A00;
                        C30571On c30571On = (C30571On) c0m4.get();
                        FbUserSession fbUserSession2 = c1o5.A02;
                        C30571On.A00(c30571On).markerStart(5509401);
                        ((MessagingPerformanceLogger) c1o5.A0D.A00.get()).A0h("msys_fetch_tl_begin");
                        ((C1NX) c1o5.A0E.A00.get()).A00("msys_fetch_tl_begin");
                        C30571On.A00((C30571On) c0m4.get()).markerPoint(5509401, "on_start_query");
                        C29131Ht.A00((C29131Ht) c1o5.A04.A00.get(), "msys_inbox_load_start");
                        ((QuickPerformanceLogger) ((C30591Op) c1o5.A08.A00.get()).A01.A00.get()).markerPoint(283652050, "MSYS_QUERY_START");
                        C02M.A05("MsysThreadListAdapter.maybeWarmupHandlerThread", 16912434);
                        try {
                            if (!c1o5.A01) {
                                ((Handler) ((C1CN) c1o5.A0J.A00.get()).A02.getValue()).post(C1TF.A00);
                                c1o5.A01 = true;
                            }
                            C02M.A00(-388368565);
                            EnumC28011By enumC28011By3 = EnumC28011By.A09;
                            c1o5.A06.A00.get();
                            C1TG c1tg = (C1TG) c1o5.A0B.A00.get();
                            String str = enumC28011By2 == enumC28011By3 ? "" : enumC28011By2.dbName;
                            Integer numA02 = enumC28011By2.A02();
                            boolean z2 = enumC28011By2 == EnumC28011By.A0M;
                            C1Tj c1Tj = new MailboxOrcaSlim$ThreadListObserverCallback() { // from class: X.1Tj
                                public final /* synthetic */ EnumC28011By A00;
                                public final /* synthetic */ C1O5 A01;
                                public final /* synthetic */ C4II A02;

                                public C1Tj(EnumC28011By enumC28011By22, C1O5 c1o53, C4II msysFetchThreadListOperation2) {
                                    c1o5 = c1o53;
                                    enumC28011By = enumC28011By22;
                                    c4ii = msysFetchThreadListOperation2;
                                }

                                @Override // com.facebook.orcaslim.mca.MailboxOrcaSlim$ThreadListObserverCallback
                                public void callback(C2JS c2js, C2JT c2jt, C2JU c2ju, Set set, boolean z3, int i6, String str2) {
                                    EnumC28011By enumC28011By4 = enumC28011By;
                                    C1O5 c1o53 = c1o5;
                                    C2JW c2jw = new Runnable() { // from class: X.2JW
                                        public static final String __redex_internal_original_name = "MsysThreadListAdapter$getThreadListObserverCallback$1$callback$threadListObserverCallback$1";
                                        public final /* synthetic */ int A00;
                                        public final /* synthetic */ EnumC28011By A01;
                                        public final /* synthetic */ C1O5 A02;
                                        public final /* synthetic */ C4II A03;
                                        public final /* synthetic */ C2JU A04;
                                        public final /* synthetic */ C2JS A05;
                                        public final /* synthetic */ C2JT A06;
                                        public final /* synthetic */ String A07;
                                        public final /* synthetic */ Set A08;
                                        public final /* synthetic */ boolean A09;

                                        public C2JW(EnumC28011By enumC28011By42, C1O5 c1o532, C4II c4ii, C2JU c2ju2, C2JS c2js2, C2JT c2jt2, String str22, Set set2, int i62, boolean z32) {
                                            c2js = c2js2;
                                            c2jt = c2jt2;
                                            enumC28011By = enumC28011By42;
                                            str = str22;
                                            c2ju = c2ju2;
                                            c1o5 = c1o532;
                                            i = i62;
                                            set = set2;
                                            z = z32;
                                            c4ii = c4ii;
                                        }

                                        @NeverInline
                                        public static void A00(C1O5 c1o54) {
                                            ((MessagingPerformanceLogger) c1o54.A0D.A00.get()).A0h("msys_fetch_tl_end");
                                            ((C1NX) c1o54.A0E.A00.get()).A00("msys_fetch_tl_end");
                                        }

                                        public static void A01(C1O5 c1o54, Object obj, Object obj2) {
                                            if (obj == obj2) {
                                                C0M4 c0m42 = c1o54.A0F.A00;
                                                ((AbstractC63092tJ) c0m42.get()).A0J("thread_list");
                                                ((AbstractC63092tJ) c0m42.get()).A0J("contact_list");
                                                ((AbstractC63092tJ) c1o54.A05.A00.get()).A0J("thread_list");
                                                ((AbstractC63092tJ) c1o54.A0G.A00.get()).A0J("thread_list");
                                                ((AbstractC63092tJ) c1o54.A0I.A00.get()).A0J("thread_list");
                                            }
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i7;
                                            C2JT c2jt2;
                                            User userApy;
                                            try {
                                                C02M.A05("execute#OrcaThreadListObserverCallback", -2039940382);
                                                C2JS c2js2 = c2js;
                                                if (c2js2 == null || (c2jt2 = c2jt) == null) {
                                                    C18960nH.A0F("MsysThreadListAdapter", "fetchOrcaThreadListAsyncAndCreateObserver : MailboxOrcaSlim.ThreadListObserverCallback : failed : orcaThreadList or orcaParticipantList is null");
                                                    InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                                                    EnumC28011By enumC28011By5 = enumC28011By;
                                                    String str3 = enumC28011By5.dbName;
                                                    C24750yX.A0B(str3);
                                                    interfaceC875945wA00.Cjl(new MsysThreadListObserverCallbackFail(str3, "null_orca_thread_list", str));
                                                    C1O5 c1o54 = c1o5;
                                                    A00(c1o54);
                                                    A01(c1o54, EnumC28011By.A0M, enumC28011By5);
                                                    i7 = -365911282;
                                                } else {
                                                    C2JU c2ju2 = c2ju;
                                                    if (c2ju2 == null) {
                                                        C18960nH.A0F("MsysThreadListAdapter", "fetchOrcaThreadListAsyncAndCreateObserver : MailboxOrcaSlim.ThreadListObserverCallback : failed : orcaContactList is null");
                                                        InterfaceC875945w interfaceC875945wA002 = C1ON.A00();
                                                        EnumC28011By enumC28011By6 = enumC28011By;
                                                        String str4 = enumC28011By6.dbName;
                                                        C24750yX.A0B(str4);
                                                        interfaceC875945wA002.Cjl(new MsysThreadListObserverCallbackFail(str4, "null_orca_contact_list", str));
                                                        C1O5 c1o55 = c1o5;
                                                        A00(c1o55);
                                                        A01(c1o55, EnumC28011By.A0M, enumC28011By6);
                                                        i7 = 1756720877;
                                                    } else if (((User) AbstractC272018e.A05(66265)) == null) {
                                                        C18960nH.A0F("MsysThreadListAdapter", "fetchOrcaThreadListAsyncAndCreateObserver : MailboxOrcaSlim.ThreadListObserverCallback : failed : loggedInUser is null");
                                                        InterfaceC875945w interfaceC875945wA003 = C1ON.A00();
                                                        EnumC28011By enumC28011By7 = enumC28011By;
                                                        String str5 = enumC28011By7.dbName;
                                                        C24750yX.A0B(str5);
                                                        interfaceC875945wA003.Cjl(new MsysThreadListObserverCallbackFail(str5, "null_logged_in_user", str));
                                                        C1O5 c1o56 = c1o5;
                                                        A00(c1o56);
                                                        A01(c1o56, EnumC28011By.A0M, enumC28011By7);
                                                        i7 = 397201727;
                                                    } else {
                                                        int count = c2js2.mResultSet.getCount();
                                                        EnumC28011By enumC28011By8 = enumC28011By;
                                                        String strValueOf = String.valueOf(count);
                                                        InterfaceC875945w interfaceC875945wA004 = C1ON.A00();
                                                        String str6 = enumC28011By8.dbName;
                                                        C24750yX.A0B(str6);
                                                        int count2 = c2ju2.mResultSet.getCount();
                                                        String str7 = str;
                                                        C2JX c2jx = new C2JX(str6, str7);
                                                        String strA0Z = AbstractC10760Rg.A0Z("query/thread_list/observer_callback/", str6);
                                                        C24750yX.A0G(strA0Z, 0);
                                                        ((AbstractC63192tU) c2jx).A00 = strA0Z;
                                                        ((AbstractC63192tU) c2jx).A01 = "_start";
                                                        Integer numValueOf = Integer.valueOf(count);
                                                        Map map2 = c2jx.A03;
                                                        map2.put("msys_threads_count", numValueOf);
                                                        map2.put("orca_contact_list_size", Integer.valueOf(count2));
                                                        interfaceC875945wA004.Cjl(new MsysThreadListObserverCallbackStart(c2jx, c2jx.A01, c2jx.A00));
                                                        final C1O5 c1o57 = c1o5;
                                                        C0M4 c0m42 = c1o57.A0L.A00;
                                                        C30571On c30571On2 = (C30571On) c0m42.get();
                                                        C30571On.A00(c30571On2).markerPoint(5509401, "on_data_back");
                                                        C30571On.A00(c30571On2).markerAnnotate(5509401, "threads_count", count);
                                                        C0M4 c0m43 = c1o57.A0D.A00;
                                                        ((MessagingPerformanceLogger) c0m43.get()).A0n("msys_threads_count", strValueOf);
                                                        int i8 = i;
                                                        if (i8 == 0) {
                                                            C18960nH.A0F("MsysThreadListAdapter", "fetchOrcaThreadListAsyncAndCreateObserver : MailboxOrcaSlim.ThreadListObserverCallback : threadListLoadMoreState is unknown");
                                                        }
                                                        C2JZ c2jz = (C2JZ) c1o57.A07.A00.get();
                                                        Set set2 = set;
                                                        boolean z4 = z;
                                                        C02M.A05("FetchThreadListResultGenerator.generateFetchThreadListResult", -430254979);
                                                        try {
                                                            C478028m c478028m = (C478028m) C272118f.A01(16755);
                                                            ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                                                            int count3 = c2ju2.mResultSet.getCount();
                                                            for (int i9 = 0; i9 < count3; i9++) {
                                                                if (z4 || (userApy = ((C48332Ba) c2jz.A03.A00.get()).A00(UserKey.A00(Long.valueOf(c2ju2.mResultSet.getLong(i9, 0))))) == null) {
                                                                    userApy = c478028m.Apy(c2jz.A00, c2ju2, i9);
                                                                }
                                                                builder.put(Long.valueOf(c2ju2.mResultSet.getLong(i9, 0)), userApy);
                                                            }
                                                            ImmutableMap immutableMapBuild = builder.build();
                                                            ImmutableList.Builder builder2 = new ImmutableList.Builder();
                                                            C0CN c0cn = new C0CN();
                                                            HashMap map3 = new HashMap();
                                                            ArrayList arrayListA00 = c2jt2.A00();
                                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                            Iterator it = arrayListA00.iterator();
                                                            while (it.hasNext()) {
                                                                Object next = it.next();
                                                                C50792Lr c50792Lr = (C50792Lr) next;
                                                                List listA1H = AbstractC16250gj.A1H(c50792Lr.A0E, c50792Lr.A08);
                                                                Object arrayList = linkedHashMap.get(listA1H);
                                                                if (arrayList == null) {
                                                                    arrayList = new ArrayList();
                                                                    linkedHashMap.put(listA1H, arrayList);
                                                                }
                                                                ((List) arrayList).add(next);
                                                            }
                                                            Iterator it2 = c2js2.A00().iterator();
                                                            while (it2.hasNext()) {
                                                                C50802Ls c50802Ls = (C50802Ls) it2.next();
                                                                int i10 = c50802Ls.A06;
                                                                if (i10 != 1024 || c50802Ls.A08 == 7) {
                                                                    if (c50802Ls.A0C == 6 && C24750yX.areEqual(c50802Ls.A1V, String.valueOf(EnumC28011By.A0O.A02()))) {
                                                                        C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
                                                                        if (c41121qz.A03()) {
                                                                            C02M.A05("HomeDrawerGating.shouldShowMarketplaceFolderForDrawerUsers", -1334928627);
                                                                            try {
                                                                                boolean zD8l = C41131r0.A00((C41131r0) c41121qz.A00.A00.get()).D8l();
                                                                                C02M.A00(61059742);
                                                                                if (!zD8l) {
                                                                                }
                                                                            } catch (Throwable th2) {
                                                                                C02M.A00(1214692758);
                                                                                throw th2;
                                                                            }
                                                                        }
                                                                    }
                                                                    C45G c45gA00 = ((C2M5) c2jz.A01.A00.get()).A00(i10);
                                                                    List list = (List) linkedHashMap.get(AbstractC16250gj.A1H(c50802Ls.A1V, Integer.valueOf(c50802Ls.A0B)));
                                                                    if (list == null) {
                                                                        list = C17700kr.A00;
                                                                    }
                                                                    ThreadSummary threadSummary = c45gA00.A09(c50802Ls, list, immutableMapBuild).A00;
                                                                    C24750yX.A0C(threadSummary);
                                                                    builder2.add((Object) threadSummary);
                                                                    map3.put(threadSummary.A0i, Long.valueOf(c50802Ls.A0I));
                                                                    if (c50802Ls.A1m) {
                                                                        c0cn.element++;
                                                                    }
                                                                }
                                                            }
                                                            boolean z5 = i8 == 4;
                                                            Parcelable.Creator creator = ThreadsCollection.CREATOR;
                                                            ImmutableList immutableListBuild = builder2.build();
                                                            C24750yX.A0C(immutableListBuild);
                                                            ThreadsCollection threadsCollection = new ThreadsCollection(C2ND.A01(immutableListBuild), z5, true);
                                                            threadsCollection.A00 = str7;
                                                            C272118f.A01(67424);
                                                            DataFetchDisposition dataFetchDisposition = (i8 == 2 || i8 == 5) ? DataFetchDisposition.A0G : DataFetchDisposition.A0F;
                                                            FolderCounts folderCounts = new FolderCounts(c0cn.element, 0, 0L);
                                                            threadsCollection.A01.size();
                                                            C1OK c1ok2 = new C1OK();
                                                            c1ok2.A02 = dataFetchDisposition;
                                                            c1ok2.A04 = enumC28011By8;
                                                            c1ok2.A03 = folderCounts;
                                                            c1ok2.A07 = threadsCollection;
                                                            c2jz.A02.A00.get();
                                                            c1ok2.A00 = System.currentTimeMillis();
                                                            c1ok2.A0C = ((ImmutableCollection) immutableMapBuild.values()).asList();
                                                            c1ok2.A0B = set2 == null ? null : ImmutableSet.A08(set2);
                                                            c1ok2.A0A = ImmutableMap.copyOf((Map) map3);
                                                            final FetchThreadListResult fetchThreadListResult = new FetchThreadListResult(c1ok2);
                                                            C02M.A00(-872152445);
                                                            C29131Ht.A00((C29131Ht) c1o57.A04.A00.get(), "msys_inbox_load_end");
                                                            c4ii.CQV(fetchThreadListResult);
                                                            if (!((C21G) c1o57.A0N.A00.get()).A02()) {
                                                                if (((MobileConfigUnsafeContext) C1OH.A00((C1OH) c1o57.A0K.A00.get())).Ac4(36317410233692663L)) {
                                                                    Runnable runnable = new Runnable() { // from class: X.3pI
                                                                        public static final String __redex_internal_original_name = "MsysThreadListAdapter$getThreadListObserverCallback$1$callback$threadListObserverCallback$1$fetchPresenceForPagesRunnable$1";

                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            C1O5.A00(c1o57, fetchThreadListResult);
                                                                        }
                                                                    };
                                                                    C1IT c1it = (C1IT) C272118f.A01(67028);
                                                                    C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                                                                    c1i7.A01 = runnable;
                                                                    c1i7.A03("PresenceOnDemandFetchForPages");
                                                                    c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
                                                                    c1it.A03(c1i7.A01(), "ReplaceExisting");
                                                                } else {
                                                                    C1O5.A00(c1o57, fetchThreadListResult);
                                                                }
                                                            }
                                                            C30571On.A00((C30571On) c0m42.get()).markerEnd(5509401, (short) 2);
                                                            C2OL c2ol = (C2OL) c1o57.A03.A00.get();
                                                            if (c2ol.A00 != 0) {
                                                                ((UserFlowLogger) C273418w.A0D(c2ol.A01)).flowEndSuccess(c2ol.A00);
                                                                c2ol.A00 = 0L;
                                                            }
                                                            InterfaceC875945w interfaceC875945wA005 = C1ON.A00();
                                                            String str8 = enumC28011By8.dbName;
                                                            C24750yX.A0B(str8);
                                                            interfaceC875945wA005.Cjl(new MsysThreadListObserverCallbackEnd(str8, str7));
                                                            ((MessagingPerformanceLogger) c0m43.get()).A0h("msys_fetch_tl_end");
                                                            ((C1NX) c1o57.A0E.A00.get()).A00("msys_fetch_tl_end");
                                                            if (EnumC28011By.A0M == enumC28011By8) {
                                                                C0M4 c0m44 = c1o57.A0F.A00;
                                                                ((AbstractC63092tJ) c0m44.get()).A0J("thread_list");
                                                                ((AbstractC63092tJ) c0m44.get()).A0J("contact_list");
                                                                ((AbstractC63092tJ) c1o57.A05.A00.get()).A0J("thread_list");
                                                                ((AbstractC63092tJ) c1o57.A0G.A00.get()).A0J("thread_list");
                                                                ((AbstractC63092tJ) c1o57.A0I.A00.get()).A0J("thread_list");
                                                            }
                                                            i7 = 1380277916;
                                                        } catch (Throwable th3) {
                                                            C02M.A00(1635654258);
                                                            throw th3;
                                                        }
                                                    }
                                                }
                                                C02M.A00(i7);
                                            } catch (Throwable th4) {
                                                C1O5 c1o58 = c1o5;
                                                A00(c1o58);
                                                A01(c1o58, EnumC28011By.A0M, enumC28011By);
                                                C02M.A00(-1865442683);
                                                throw th4;
                                            }
                                        }
                                    };
                                    C02M.A05("schedule#OrcaThreadListObserverCallback", 718609941);
                                    ((Handler) ((C1CN) c1o532.A0J.A00.get()).A02.getValue()).post(c2jw);
                                    C02M.A00(-1347089970);
                                    C02M.A00(431294675);
                                }
                            };
                            int i6 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059040118242L) ? -1000 : 0;
                            ((C1OH) c1o53.A0K.A00.get()).A01.A00.get();
                            MailboxFutureImpl mailboxFutureImplA00 = c1tg.A00(c1Tj, numA02, str, null, null, i4, i5, i6, true, true, z2, true, true, true, false, C1Tk.A01(fbUserSession2));
                            C02M.A00(1851832858);
                            C1Uz c1Uz = (C1Uz) mailboxFutureImplA00.get();
                            synchronized (msysFetchThreadListOperation2) {
                                try {
                                    msysFetchThreadListOperation2.A03 = c1Uz;
                                } finally {
                                }
                            }
                            if (settableFuture != null) {
                                Preconditions.checkNotNull(settableFuture);
                            } else {
                                fetchThreadListResultA00 = (FetchThreadListResult) settableFuture.get();
                                if (fetchThreadListResultA00 != null) {
                                    if (atomicBoolean.get()) {
                                        C1ON.A00().Cjl(new MsysThreadListObserverCreate(enumC28011By22.dbName, "_end"));
                                    }
                                    i3 = 1152501243;
                                    C02M.A00(i3);
                                    synchronized (msysFetchThreadListOperation2) {
                                        msysFetchThreadListOperation2.A02 = fetchThreadListResultA00;
                                    }
                                    MsysFetchThreadListOperation.A01(msysFetchThreadListOperation2, fetchThreadListResultA00);
                                } else {
                                    Preconditions.checkNotNull(fetchThreadListResultA00);
                                }
                            }
                            throw C0RU.createAndThrow();
                        } catch (Throwable th2) {
                            C02M.A00(-1128141704);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        C02M.A00(-1528133615);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    C02M.A00(-2143440871);
                    throw th4;
                }
            }
        }
        c1ok.A00(fetchThreadListResultA00);
        this.A0B.get();
        c1ok.A00 = System.currentTimeMillis();
        return new FetchThreadListResult(c1ok);
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x0036, code lost:
    
        if (r0 == false) goto L167;
     */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FetchThreadResult A03(ThreadKey threadKey, int i, boolean z, boolean z2) throws ExecutionException, InterruptedException, TimeoutException {
        boolean z3;
        FetchThreadResult fetchThreadResultA00;
        Object obj;
        boolean zBooleanValue;
        C5OS c5os;
        C5SM c5sm;
        int i2;
        int iIntValue;
        C0M4 c0m4 = this.A00;
        C83303te c83303te = (C83303te) c0m4.get();
        synchronized (c83303te.A01) {
            MsysFetchThreadOperation msysFetchThreadOperation = c83303te.A00;
            if (msysFetchThreadOperation != null && msysFetchThreadOperation.A07.equals(threadKey)) {
                if (!z) {
                    Object obj2 = msysFetchThreadOperation.A09;
                    synchronized (obj2) {
                        iIntValue = msysFetchThreadOperation.A03.intValue();
                    }
                    if (i > iIntValue) {
                        synchronized (obj2) {
                            boolean zBooleanValue2 = msysFetchThreadOperation.A02.booleanValue();
                        }
                    }
                }
                synchronized (msysFetchThreadOperation.A09) {
                    zBooleanValue = msysFetchThreadOperation.A02.booleanValue();
                }
                if (!zBooleanValue) {
                    C5SA c5sa = msysFetchThreadOperation.A08;
                    ThreadKey threadKey2 = msysFetchThreadOperation.A07;
                    synchronized (c5sa) {
                        C24750yX.A0G(threadKey2, 0);
                        Map map = c5sa.A0I;
                        synchronized (map) {
                            c5os = (C5OS) map.get(threadKey2);
                        }
                        if (c5os != null) {
                            synchronized (map) {
                                c5sm = (C5SM) c5sa.A0H.get(threadKey2);
                            }
                            if (c5sm != null && ((i2 = c5sm.A00) == 0 || i2 == 1)) {
                                c5os.A02(0);
                            }
                        }
                    }
                }
                synchronized (msysFetchThreadOperation) {
                    FetchThreadResult fetchThreadResult = msysFetchThreadOperation.A01;
                    return fetchThreadResult != null ? fetchThreadResult : FetchThreadResult.A0C;
                }
            }
            msysFetchThreadOperation = new MsysFetchThreadOperation(this.A01, (C1OF) this.A04.get(), threadKey, (C5SA) this.A07.get(), (C1OA) this.A09.get());
            C83303te c83303te2 = (C83303te) c0m4.get();
            synchronized (c83303te2.A01) {
                if (c83303te2.A00 != null) {
                    Preconditions.checkArgument(!r0.A07.equals(msysFetchThreadOperation.A07));
                    c83303te2.A00.A01();
                }
                c83303te2.A00 = msysFetchThreadOperation;
            }
            if (z2) {
                z3 = C18N.A1X(C1OH.A00((C1OH) this.A05.get()), 2342165693664873762L);
            }
            synchronized (msysFetchThreadOperation) {
                FetchThreadResult fetchThreadResult2 = msysFetchThreadOperation.A01;
                if (fetchThreadResult2 != null) {
                    return fetchThreadResult2;
                }
                try {
                    obj = msysFetchThreadOperation.A08.A00(msysFetchThreadOperation.A07, msysFetchThreadOperation).get(5L, TimeUnit.SECONDS);
                } catch (InterruptedException | TimeoutException e) {
                    e = e;
                    C18960nH.A0H("com.facebook.messaging.msys.core.MsysFetchThreadOperation", "exception during querySubscribe", e);
                    FetchThreadResult fetchThreadResult3 = FetchThreadResult.A0C;
                    C113095Sc c113095Sc = new C113095Sc();
                    c113095Sc.A01 = DataFetchDisposition.A09;
                    c113095Sc.A08 = e.getMessage();
                    fetchThreadResultA00 = c113095Sc.A00();
                    if (!z2) {
                    }
                } catch (ExecutionException e2) {
                    e = e2;
                    C18960nH.A0H("com.facebook.messaging.msys.core.MsysFetchThreadOperation", "exception during querySubscribe", e);
                    if (e.getCause() != null) {
                        e = e.getCause();
                    }
                    FetchThreadResult fetchThreadResult32 = FetchThreadResult.A0C;
                    C113095Sc c113095Sc2 = new C113095Sc();
                    c113095Sc2.A01 = DataFetchDisposition.A09;
                    c113095Sc2.A08 = e.getMessage();
                    fetchThreadResultA00 = c113095Sc2.A00();
                    if (!z2) {
                    }
                }
                if (obj == null) {
                    Preconditions.checkNotNull(obj);
                    throw C0RU.createAndThrow();
                }
                fetchThreadResultA00 = (FetchThreadResult) obj;
                if (!z2) {
                    synchronized (msysFetchThreadOperation) {
                        msysFetchThreadOperation.A01 = fetchThreadResultA00;
                    }
                    MsysFetchThreadOperation.A00(msysFetchThreadOperation, fetchThreadResultA00);
                    return fetchThreadResultA00;
                }
                if (z3) {
                    msysFetchThreadOperation.A01();
                    return fetchThreadResultA00;
                }
                msysFetchThreadOperation.A08.A01(msysFetchThreadOperation.A07);
                return fetchThreadResultA00;
            }
        }
    }

    public synchronized void A04(EnumC96444fR enumC96444fR) {
        Set set = this.A0E;
        if (!set.contains(enumC96444fR)) {
            set.add(enumC96444fR);
            for (MsysFetchThreadListOperation msysFetchThreadListOperation : this.A0D.values()) {
                synchronized (msysFetchThreadListOperation) {
                    C1Uz c1Uz = msysFetchThreadListOperation.A03;
                    if (c1Uz != null) {
                        c1Uz.A02();
                    }
                }
            }
        }
    }

    public synchronized void A05(EnumC96444fR enumC96444fR) {
        Set set = this.A0E;
        if (set.contains(enumC96444fR)) {
            set.remove(enumC96444fR);
            if (set.isEmpty()) {
                for (MsysFetchThreadListOperation msysFetchThreadListOperation : this.A0D.values()) {
                    synchronized (msysFetchThreadListOperation) {
                        C1Uz c1Uz = msysFetchThreadListOperation.A03;
                        if (c1Uz != null) {
                            c1Uz.A03();
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.C4H3
    public synchronized void AG0() {
        C1Uz c1Uz;
        HashMap map = this.A0D;
        Iterator itA11 = AnonymousClass001.A11(map);
        while (itA11.hasNext()) {
            MsysFetchThreadListOperation msysFetchThreadListOperation = (MsysFetchThreadListOperation) itA11.next();
            synchronized (msysFetchThreadListOperation) {
                try {
                    c1Uz = msysFetchThreadListOperation.A03;
                    msysFetchThreadListOperation.A03 = null;
                    msysFetchThreadListOperation.A00 = -1;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (c1Uz != null) {
                c1Uz.DGk();
            }
            synchronized (msysFetchThreadListOperation) {
                try {
                    msysFetchThreadListOperation.A02 = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            MsysFetchThreadListOperation.A01(msysFetchThreadListOperation, null);
        }
        map.clear();
    }
}
