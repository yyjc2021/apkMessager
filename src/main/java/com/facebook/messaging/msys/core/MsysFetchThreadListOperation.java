package com.facebook.messaging.msys.core;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnBroadcastThreadListUpdated;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PartialFetchThreadListResult;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.FetchMoreThreadsResult;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC30411Nr;
import p000X.AbstractC57752iI;
import p000X.AbstractC63092tJ;
import p000X.AnonymousClass001;
import p000X.C0Js;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0SJ;
import p000X.C1073052h;
import p000X.C18960nH;
import p000X.C1O5;
import p000X.C1O8;
import p000X.C1OA;
import p000X.C1OF;
import p000X.C1OG;
import p000X.C1OH;
import p000X.C1OI;
import p000X.C1OJ;
import p000X.C1ON;
import p000X.C1Uz;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2MQ;
import p000X.C2NH;
import p000X.C2P5;
import p000X.C37771kB;
import p000X.C4AI;
import p000X.C4II;
import p000X.C62912sz;
import p000X.EnumC28011By;
import p000X.EnumC28201Db;

/* loaded from: classes2.dex */
public final class MsysFetchThreadListOperation extends C4AI implements C4II {
    public static final C0Js A0K = RealtimeSinceBootClock.A00;
    public FetchThreadListResult A02;
    public C1Uz A03;
    public final int A04;
    public final int A05;
    public final FbUserSession A07;
    public final C1OI A08;
    public final C1OF A09;
    public final C1OG A0A;
    public final EnumC28011By A0B;
    public final C1O5 A0C;
    public final C1OJ A0D;
    public final C1OH A0E;
    public final C1O8 A0F;
    public final C1OA A0G;
    public final ExecutorService A0H;
    public final AtomicInteger A0I;
    public volatile SettableFuture A0J;
    public final C0SJ A06 = new C0SJ(0);
    public int A00 = -1;
    public long A01 = 0;

    public MsysFetchThreadListOperation(FbUserSession fbUserSession, C1OI c1oi, C1OF c1of, C1OG c1og, EnumC28011By enumC28011By, C1OH c1oh, C1O8 c1o8, C1O5 c1o5, C1OJ c1oj, C1OA c1oa, ExecutorService executorService, int i, int i2) {
        this.A07 = fbUserSession;
        this.A0C = c1o5;
        this.A0F = c1o8;
        this.A0G = c1oa;
        this.A09 = c1of;
        this.A0A = c1og;
        this.A05 = i;
        this.A0I = new AtomicInteger(i);
        this.A0H = executorService;
        this.A0E = c1oh;
        this.A0B = enumC28011By;
        this.A04 = i2;
        this.A08 = c1oi;
        this.A0D = c1oj;
    }

    public static String A00(EnumC28011By enumC28011By, EnumC28201Db enumC28201Db) {
        AbstractC30411Nr abstractC30411Nr = AbstractC30411Nr.$redex_init_class;
        switch (enumC28201Db.ordinal()) {
            case 5:
                return "FETCH_THREAD_LIST_KEY_FROM_ADS";
            case 6:
                return "FETCH_THREAD_LIST_KEY_BIIM_PRIORITY";
            case 7:
                return "FETCH_THREAD_LIST_KEY_BIIM_HIGH_INTENT";
            case 8:
                return "FETCH_THREAD_LIST_KEY_UNREAD";
            case 9:
                return "FETCH_THREAD_LIST_KEY_BIIM_OUTBOUND";
            case 10:
                return "FETCH_THREAD_LIST_KEY_UNANSWERED";
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            default:
                int iOrdinal = enumC28011By.ordinal();
                return iOrdinal != 3 ? iOrdinal != 5 ? iOrdinal != 2 ? iOrdinal != 4 ? "FETCH_THREAD_LIST_KEY" : "FETCH_THREAD_LIST_KEY_ARCHIVED" : "FETCH_THREAD_LIST_KEY_PENDING" : "FETCH_THREAD_LIST_KEY_SPAM" : "FETCH_THREAD_LIST_KEY_OTHER";
            case 17:
                return "FETCH_THREAD_LIST_KEY_GROUPS";
            case 18:
                return "FETCH_THREAD_LIST_MARKETPLACE_UNRESPONDED";
            case 19:
                return "FETCH_THREAD_LIST_MARKETPLACE_RESPONDED";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A01(MsysFetchThreadListOperation msysFetchThreadListOperation, FetchThreadListResult fetchThreadListResult) {
        if (fetchThreadListResult != null) {
            C1O8 c1o8 = msysFetchThreadListOperation.A0F;
            FbUserSession fbUserSession = msysFetchThreadListOperation.A07;
            c1o8.A00(fbUserSession, fetchThreadListResult.A0A);
            C1OA c1oa = msysFetchThreadListOperation.A0G;
            C24750yX.A0G(fbUserSession, 1);
            EnumC28011By enumC28011By = fetchThreadListResult.A04;
            ThreadsCollection threadsCollection = fetchThreadListResult.A07;
            C24750yX.A0B(threadsCollection);
            c1oa.A01(fbUserSession, enumC28011By, threadsCollection);
            synchronized (msysFetchThreadListOperation) {
                C0SJ c0sj = msysFetchThreadListOperation.A06;
                c0sj.clear();
                ImmutableList immutableList = threadsCollection.A01;
                int size = immutableList.size();
                for (int i = 0; i < size; i++) {
                    ThreadSummary threadSummary = (ThreadSummary) immutableList.get(i);
                    c0sj.put(threadSummary.A0i, threadSummary);
                }
            }
        }
        synchronized (msysFetchThreadListOperation) {
            msysFetchThreadListOperation.A01 = A0K.now();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FetchMoreThreadsResult A02(ThreadKey threadKey, int i, long j) {
        FetchThreadListResult fetchThreadListResult;
        FetchMoreThreadsResult fetchMoreThreadsResult;
        C1OI c1oi;
        C1Uz c1Uz;
        boolean z = i >= 0;
        if (!z) {
            Preconditions.checkState(z, "size required must be set.");
            throw C0RU.createAndThrow();
        }
        synchronized (this) {
            fetchThreadListResult = this.A02;
        }
        if (fetchThreadListResult == null) {
            fetchMoreThreadsResult = FetchMoreThreadsResult.A07;
        } else {
            ThreadsCollection threadsCollection = fetchThreadListResult.A07;
            ImmutableList immutableList = threadsCollection.A01;
            int size = immutableList.size();
            while (size > 0) {
                E e = immutableList.get(size - 1);
                C24750yX.A0C(e);
                if (((ThreadSummary) e).A0I > j) {
                    break;
                }
                E e2 = immutableList.get(size - 1);
                C24750yX.A0C(e2);
                if (((ThreadSummary) e2).A0i.equals(threadKey)) {
                    break;
                }
                size--;
            }
            int size2 = immutableList.size();
            FetchMoreThreadsResult fetchMoreThreadsResult2 = FetchMoreThreadsResult.A07;
            DataFetchDisposition dataFetchDisposition = fetchThreadListResult.A02;
            EnumC28011By enumC28011By = fetchThreadListResult.A04;
            Preconditions.checkNotNull(enumC28011By);
            fetchMoreThreadsResult = new FetchMoreThreadsResult(dataFetchDisposition, enumC28011By, new ThreadsCollection(immutableList.subList(size, size2), threadsCollection.A02), fetchThreadListResult.A09, fetchThreadListResult.A0A, fetchThreadListResult.A08, fetchThreadListResult.A00);
        }
        if (this.A0I.get() < i && !fetchMoreThreadsResult.A03.A02) {
            if (fetchThreadListResult == null || !fetchThreadListResult.A02.A03.asBoolean(false)) {
                c1oi = this.A08;
                c1oi.A0e(true, C0RG.A01);
                c1oi.A0d(false);
            } else {
                c1oi = this.A08;
                c1oi.A0e(true, C0RG.A0C);
                c1oi.A0d(true);
                C1O5 c1o5 = this.A0C;
                Integer numA02 = this.A0B.A02();
                if (numA02 == null) {
                    C18960nH.A0F("MsysThreadListAdapter", "loadMoreThreadsRanges get unexpected null parentThreadKey");
                } else {
                    ((AbstractC63092tJ) C273418w.A0D(c1o5.A0H)).A0I("load_thread_range_info_v2");
                    ((C37771kB) C273418w.A0D(c1o5.A0A)).A03(new C62912sz(numA02, c1o5, 8), numA02.intValue());
                }
            }
            c1oi.A0V("fetch_path", "blue_service");
            synchronized (this) {
                c1Uz = this.A03;
            }
            if (c1Uz != null) {
                c1Uz.A04(i);
            }
        }
        return fetchMoreThreadsResult;
    }

    public synchronized void A03(Map map) {
        if (!map.isEmpty()) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C0SJ c0sj = this.A06;
                ThreadSummary threadSummary = (ThreadSummary) c0sj.get((ThreadKey) entryA13.getKey());
                if (threadSummary != null) {
                    ThreadKey threadKey = (ThreadKey) entryA13.getKey();
                    C2MQ c2mq = new C2MQ(threadSummary);
                    c2mq.A13 = (Capabilities) entryA13.getValue();
                    c0sj.put(threadKey, new ThreadSummary(c2mq));
                }
            }
            this.A09.A0A(this.A07, ImmutableList.copyOf((Collection) map.keySet()), "com.facebook.messaging.msys.core.MsysFetchThreadListOperation");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4II
    public /* bridge */ /* synthetic */ void CQV(Object obj) {
        boolean z;
        int size;
        ThreadsCollection threadsCollection;
        SettableFuture settableFuture;
        boolean z2;
        FetchThreadListResult fetchThreadListResult = (FetchThreadListResult) obj;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ImmutableList immutableListCopyOf = null;
        ArrayList arrayList3 = null;
        if (this.A02 == null && fetchThreadListResult.A0C != null) {
            C1ON.A00().Cjl(new PartialFetchThreadListResult(fetchThreadListResult.A07.A00));
            return;
        }
        synchronized (this) {
            FetchThreadListResult fetchThreadListResult2 = this.A02;
            if (fetchThreadListResult2 != null) {
                this.A00 = fetchThreadListResult2.A03.A00;
                HashMap map = new HashMap();
                ImmutableList immutableList = fetchThreadListResult2.A07.A01;
                int size2 = immutableList.size();
                for (int i = 0; i < size2; i++) {
                    ThreadSummary threadSummary = (ThreadSummary) immutableList.get(i);
                    map.put(threadSummary.A0i, threadSummary);
                }
                arrayList3 = new ArrayList();
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ImmutableList immutableList2 = fetchThreadListResult.A07.A01;
                int size3 = immutableList2.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    ThreadSummary threadSummary2 = (ThreadSummary) immutableList2.get(i2);
                    ThreadKey threadKey = threadSummary2.A0i;
                    hashSet.add(threadKey);
                    if (map.containsKey(threadKey)) {
                        ThreadSummary threadSummary3 = (ThreadSummary) map.get(threadKey);
                        if (threadSummary2 != threadSummary3) {
                            if (!AbstractC57752iI.A00(threadSummary3, threadSummary2)) {
                                arrayList3.add(threadKey);
                            }
                            if (threadSummary3 != null) {
                                if (C2P5.A0H(threadSummary3) && !C2P5.A0H(threadSummary2)) {
                                    arrayList2.add(threadKey);
                                }
                                if (!C2P5.A0H(threadSummary3) && !C2P5.A0H(threadSummary2) && threadSummary3.A0C < threadSummary2.A0C) {
                                    arrayList2.add(threadKey);
                                }
                            }
                        }
                    } else {
                        arrayList.add(threadKey);
                    }
                }
                Set setKeySet = map.keySet();
                setKeySet.removeAll(hashSet);
                immutableListCopyOf = ImmutableList.copyOf((Collection) setKeySet);
                z = true;
                size = fetchThreadListResult2.A07.A01.size();
            } else {
                z = false;
                size = 0;
            }
            threadsCollection = fetchThreadListResult.A07;
            ImmutableList immutableList3 = threadsCollection.A01;
            if (immutableList3.size() - size > 0) {
                C1OI c1oi = this.A08;
                int size4 = immutableList3.size();
                c1oi.A0P("thread_count_before_fetch", size);
                c1oi.A0P("thread_count_after_fetch", size4);
                c1oi.A04.execute(new C2NH(c1oi));
            }
            if (threadsCollection.A02) {
                this.A08.A0e(false, C0RG.A00);
            }
            this.A02 = fetchThreadListResult;
        }
        synchronized (this) {
            settableFuture = this.A0J;
            this.A0J = null;
        }
        if (settableFuture != null) {
            settableFuture.set(fetchThreadListResult);
        }
        A01(this, fetchThreadListResult);
        ImmutableSet immutableSet = EnumC28011By.A01;
        EnumC28011By enumC28011By = fetchThreadListResult.A04;
        boolean zContains = immutableSet.contains(enumC28011By);
        if (zContains || EnumC28011By.A09.equals(enumC28011By)) {
            if (enumC28011By != null) {
                this.A09.A0E(enumC28011By);
            }
            if (zContains) {
                C1OF.A02(new Intent("com.facebook.orca.ACTION_MESSAGE_REQUEST_MSYS_THREADS_UPDATED"), this.A09);
            }
        } else {
            C1OF c1of = this.A09;
            c1of.A0L("com.facebook.messaging.msys.core.MsysFetchThreadListOperation");
            synchronized (this) {
                z2 = this.A00 != fetchThreadListResult.A03.A00;
            }
            if (z2) {
                c1of.A0N(false);
            }
            C1ON.A00().Cjl(new OnBroadcastThreadListUpdated(z2, threadsCollection.A00));
        }
        if (z) {
            if ((!arrayList.isEmpty()) || (!immutableListCopyOf.isEmpty()) || (!arrayList3.isEmpty()) || (!arrayList2.isEmpty())) {
                if (!arrayList3.isEmpty()) {
                    this.A09.A0A(this.A07, ImmutableList.copyOf((Collection) arrayList3), "com.facebook.messaging.msys.core.MsysFetchThreadListOperation");
                }
                if (!arrayList.isEmpty()) {
                    C1OF.A04(this.A07, this.A09, "com.facebook.orca.ACTION_MULTIPLE_THREADS_CREATED_FOR_UI", "com.facebook.messaging.msys.core.MsysFetchThreadListOperation", new ArrayList(ImmutableList.copyOf((Collection) arrayList)));
                }
                if (!arrayList2.isEmpty()) {
                    final ArrayList arrayList4 = new ArrayList(arrayList2);
                    int size5 = arrayList4.size();
                    while (true) {
                        size5--;
                        if (size5 < 0) {
                            break;
                        }
                        Object obj2 = arrayList4.get(size5);
                        C1OG c1og = this.A0A;
                        C1OG.A00(c1og);
                        if (c1og.A00.containsKey(obj2)) {
                            arrayList4.remove(size5);
                        }
                    }
                    if (arrayList4.isEmpty()) {
                        return;
                    }
                    final C1OJ c1oj = this.A0D;
                    if (((MobileConfigUnsafeContext) C1073052h.A00((C1073052h) c1oj.A02.A00.get())).Ac4(36323367351963834L)) {
                        ((Executor) C272118f.A01(16397)).execute(new Runnable() { // from class: X.3Y8
                            public static final String __redex_internal_original_name = "ReplyReminderDigestCache$remove$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1OJ c1oj2 = c1oj;
                                Set set = c1oj2.A06;
                                List list = arrayList4;
                                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    arrayListA1R.add(C24750yX.A03(it.next()));
                                }
                                if (set.removeAll(arrayListA1R)) {
                                    C0M4 c0m4 = c1oj2.A04.A00;
                                    ((C70103Jh) c0m4.get()).A01(AbstractC12100Xa.A0m(set));
                                    if (set.isEmpty()) {
                                        C5JT.A04((C5JT) AbstractC272018e.A05(100515), "notification_cleared", XplatRemoteAsset.UNKNOWN, C273418w.A0B(((C70103Jh) c0m4.get()).A00).BGH(C1DM.A2n), XplatRemoteAsset.UNKNOWN, null, null, "digest", null, C273418w.A0B(((C70103Jh) c0m4.get()).A00).BGH(C1DM.A2m), null);
                                        ((AnonymousClass531) C273418w.A0D(c1oj2.A03)).A06(41396);
                                    }
                                }
                            }
                        });
                    }
                    C1OF.A04(this.A07, this.A09, "com.facebook.orca.ACTION_MULTIPLE_THREADS_READ_FOR_UI", "com.facebook.messaging.msys.core.MsysFetchThreadListOperation", new ArrayList(ImmutableList.copyOf((Collection) arrayList4)));
                }
            }
        }
    }
}
