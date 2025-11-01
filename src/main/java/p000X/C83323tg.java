package p000X;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.events.events.MsysThreadViewQuerySubscriberPreloadEnd;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadOnDataLoadedEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadOnDataLoadedStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadTranslationEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadTranslationStart;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.3tg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83323tg {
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
    public final C2BK A0H;
    public final C2BW A0I;
    public final ThreadKey A0J;
    public final AbstractMsysMessagesCollectionTranslator A0K;
    public final C45G A0L;
    public final List A0M;
    public final List A0N;
    public final AtomicBoolean A0O;
    public final AtomicInteger A0P;
    public final AtomicReference A0Q;
    public final AtomicReference A0R;
    public final AtomicReference A0S;
    public final C0K4 A0T;
    public final Context A0U;
    public final C273418w A0V;

    public C83323tg(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        this.A0U = context;
        this.A0J = threadKey;
        this.A00 = fbUserSession;
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 98354);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 65705);
        this.A0L = ((C2M5) AbstractC29061Hl.A00(context, fbUserSession, 65965).A00.get()).A01(threadKey);
        this.A0K = ((C113105Sd) AbstractC29061Hl.A00(context, fbUserSession, 65966).A00.get()).A00(threadKey);
        this.A0F = C273518x.A00(16421);
        this.A0D = C273518x.A00(16426);
        this.A05 = C273518x.A00(65728);
        this.A08 = C273518x.A00(16587);
        this.A0A = C273518x.A00(68032);
        this.A0E = C273518x.A00(66917);
        this.A09 = C273518x.A00(66918);
        this.A01 = C273518x.A00(67199);
        this.A02 = C273518x.A00(67425);
        this.A0C = C273518x.A00(100097);
        this.A03 = C273518x.A00(100099);
        this.A04 = C273518x.A00(65727);
        this.A0G = AbstractC29061Hl.A02(fbUserSession, 65744);
        this.A0B = C273318u.A01(context, 66827);
        this.A0H = (C2BK) C1C7.A02(null, fbUserSession, 66825);
        this.A0I = (C2BW) C1C7.A02(context, fbUserSession, 69180);
        this.A0V = C273318u.A00(67234);
        this.A0N = new ArrayList();
        this.A0S = new AtomicReference();
        this.A0R = new AtomicReference();
        this.A0O = new AtomicBoolean(false);
        this.A0P = new AtomicInteger(20);
        this.A0Q = new AtomicReference();
        this.A0M = new ArrayList();
        this.A0T = AnonymousClass016.A00(C0RG.A0C, new C4MB(this, 15));
    }

    public static final C180798ex A00(C83323tg c83323tg) {
        return (C180798ex) c83323tg.A0V.A00.get();
    }

    public static final void A01(final C83323tg c83323tg) throws NumberFormatException {
        int i;
        long j;
        final String str;
        if (c83323tg.A0R.get() != null) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKey = c83323tg.A0J;
        threadKey.toString();
        int iHashCode = threadKey.A0z().hashCode();
        ((C94784cC) c83323tg.A0E.A00.get()).A04(c83323tg.A00, "primary_data_load_on_data_loaded_start", iHashCode);
        C25W.A02(new PrimaryDataLoadOnDataLoadedStart(iHashCode));
        if (threadKey.A1U()) {
            j = threadKey.A03;
            i = c83323tg.A0P.get();
        } else {
            AtomicReference atomicReference = c83323tg.A0S;
            MessageDeepLinkInfo messageDeepLinkInfo = (MessageDeepLinkInfo) atomicReference.get();
            if (messageDeepLinkInfo != null && messageDeepLinkInfo.A04 != null) {
                MessageDeepLinkInfo messageDeepLinkInfo2 = (MessageDeepLinkInfo) atomicReference.get();
                if (messageDeepLinkInfo2 == null || (str = messageDeepLinkInfo2.A04) == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                ((C2S9) c83323tg.A06.A00.get()).A02(new MailboxCallback() { // from class: X.4Wr
                    @Override // com.facebook.msys.mca.MailboxCallback
                    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
                        if (AnonymousClass001.A1U(obj)) {
                            C83323tg.A04(this.A00, str, 20, -1L, false);
                        } else {
                            C18960nH.A0E(AbstractC165597oP.A00(358), "MSYS failed to loadMessagesAroundMessage");
                            C83323tg.A05(this.A00, str, "loadMessagesAroundMessage error", false, false);
                        }
                    }
                }, Integer.valueOf(ThreadKey.A00(threadKey.A06)), str, threadKey.A0x());
                return;
            }
            i = c83323tg.A0P.get();
            j = -1;
        }
        A04(c83323tg, null, i, j, true);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.3tg) */
    public static final synchronized void A02(C83323tg c83323tg) {
        synchronized (c83323tg) {
            C02M.A05("MsysThreadViewQuerySubscriber.unsubscribe", -1850718883);
            try {
                if (!c83323tg.A0N.isEmpty()) {
                    throw AnonymousClass001.A0L("unsubscribe while there is still listeners");
                }
                try {
                    c83323tg.A0M.clear();
                    c83323tg.A0O.set(false);
                    C5OS c5os = (C5OS) c83323tg.A0R.getAndSet(null);
                    if (c5os != null) {
                        c5os.DGk();
                    }
                    c83323tg.A0S.set(null);
                    C180798ex c180798exA00 = A00(c83323tg);
                    AtomicReference atomicReference = c180798exA00.A07;
                    EnumC180808ey enumC180808ey = EnumC180808ey.A07;
                    atomicReference.set(enumC180808ey);
                    c180798exA00.A06.set(enumC180808ey);
                    c180798exA00.A01.set(0);
                    c180798exA00.A02.set(-1);
                    c180798exA00.A03.set(0L);
                    C02M.A00(1430816781);
                } catch (Throwable th) {
                }
            } catch (Throwable th2) {
                C02M.A00(-83900978);
                throw th2;
            }
        }
    }

    public static final synchronized void A03(final C83323tg c83323tg, C60P c60p, boolean z) {
        final C60P c60p2 = c60p;
        synchronized (c83323tg) {
            if (!z) {
                c83323tg.A0Q.set(c60p);
            }
            try {
                List list = c83323tg.A0M;
                if (!list.isEmpty()) {
                    MessagesCollection messagesCollection = c60p.A01;
                    if (messagesCollection == null) {
                        C5T1 c5t1 = new C5T1();
                        c5t1.A00 = c83323tg.A0J;
                        ImmutableList.Builder builder = ImmutableList.builder();
                        builder.addAll(list);
                        c5t1.A01(builder.build());
                        c60p2 = new C60P(c60p.A00, c5t1.A00(), c60p.A02, C60Q.A03, c60p.A04, null, false);
                    } else {
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        builder2.addAll(list);
                        builder2.addAll(messagesCollection.A01);
                        C5T1 c5t1A00 = MessagesCollection.A00(messagesCollection);
                        c5t1A00.A01(builder2.build());
                        c5t1A00.A02 = true;
                        c60p2 = new C60P(c60p.A00, c5t1A00.A00(), c60p.A02, C60Q.A03, c60p.A04, null, false);
                    }
                }
                final Runnable runnable = new Runnable() { // from class: X.8ez
                    public static final String __redex_internal_original_name = "MsysThreadViewQuerySubscriber$callbackWithNewResult$notifyNewResult$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C02M.A05("MsysThreadViewQuerySubscriber.onNewResult", 2135817717);
                        List list2 = this.A00.A0N;
                        C60P c60p3 = c60p2;
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            ((C9HL) it.next()).A00.A01(c60p3);
                        }
                        C02M.A00(-1118932414);
                    }
                };
                if (!c83323tg.A0N.isEmpty()) {
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321172622755176L)) {
                        final C4VI c4vi = (C4VI) c83323tg.A0T.getValue();
                        synchronized (c4vi) {
                            try {
                                ScheduledFuture scheduledFuture = c4vi.A01;
                                if (scheduledFuture == null) {
                                    C4VI.A00(c4vi, runnable);
                                } else {
                                    if (!scheduledFuture.isDone()) {
                                        C02M.A05("TaskExecutorWithCoolDown.dropPendingTask", -292917081);
                                        try {
                                            ScheduledFuture scheduledFuture2 = c4vi.A01;
                                            if (scheduledFuture2 != null) {
                                                scheduledFuture2.cancel(false);
                                            }
                                            C02M.A00(1544110896);
                                        } catch (Throwable th) {
                                            C02M.A00(1642157470);
                                            throw th;
                                        }
                                    }
                                    Object value = c4vi.A04.getValue();
                                    C24750yX.A0C(value);
                                    long jNow = (c4vi.A00 + c4vi.A02) - ((C0Js) value).now();
                                    if (jNow < 0) {
                                        jNow = 0;
                                    }
                                    c4vi.A01 = c4vi.A03.schedule(new Runnable() { // from class: X.4Xm
                                        public static final String __redex_internal_original_name = "TaskExecutorWithCoolDown$execute$2";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C4VI.A00(c4vi, runnable);
                                        }
                                    }, jNow, TimeUnit.MILLISECONDS);
                                }
                            } catch (Throwable th2) {
                            }
                        }
                    } else {
                        ((ExecutorService) c83323tg.A0F.A00.get()).execute(runnable);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(final C83323tg c83323tg, String str, int i, long j, boolean z) throws NumberFormatException {
        boolean z2;
        ThreadKey threadKey = c83323tg.A0J;
        if (threadKey.A1H()) {
            z2 = ((MobileConfigUnsafeContext) C1OH.A00((C1OH) c83323tg.A0A.A00.get())).Ac4(36317667929502472L);
        }
        C37771kB c37771kB = (C37771kB) c83323tg.A07.A00.get();
        C0M4 c0m4 = c83323tg.A0A.A00;
        c0m4.get();
        boolean zAc4 = ((MobileConfigUnsafeContext) C1OH.A00((C1OH) c0m4.get())).Ac4(36322439638043522L);
        String strValueOf = String.valueOf(threadKey.A0x());
        boolean zAc42 = ((MobileConfigUnsafeContext) C1OH.A00((C1OH) c0m4.get())).Ac4(36314700108145330L);
        MailboxOrca$ThreadViewDataObserverCallback mailboxOrca$ThreadViewDataObserverCallback = new MailboxOrca$ThreadViewDataObserverCallback() { // from class: X.8ef
            @Override // com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback
            public void callback(final C112335Oa c112335Oa, final C112345Ob c112345Ob, final C112355Oc c112355Oc, C112365Od c112365Od, final C112375Oe c112375Oe, final C112385Of c112385Of, final long j2, final long j3, final int i2, final int i3, final C5SJ c5sj, final C5Xf c5Xf, final C112395Og c112395Og, final C180768er c180768er, final Number number, final Number number2, final Number number3, String str2) {
                final C83323tg c83323tg2 = this.A00;
                Runnable runnable = new Runnable() { // from class: X.8et
                    public static final String __redex_internal_original_name = "MsysThreadViewQuerySubscriber$createThreadViewDataObserverCallback$1$callback$runnable$1";

                    /* JADX WARN: Removed duplicated region for block: B:33:0x0126  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        List listA0m;
                        boolean z3;
                        int i4;
                        C60P c60p;
                        int i5;
                        MessagesCollection messagesCollection;
                        C60Q c60q;
                        Number number4;
                        Integer numValueOf;
                        Integer num;
                        C83323tg c83323tg3 = c83323tg2;
                        ThreadKey threadKey2 = c83323tg3.A0J;
                        int iHashCode = threadKey2.A0z().hashCode();
                        C0M4 c0m42 = c83323tg3.A0E.A00;
                        C94784cC c94784cC = (C94784cC) c0m42.get();
                        FbUserSession fbUserSession = c83323tg3.A00;
                        c94784cC.A04(fbUserSession, "primary_data_load_on_data_loaded_end", iHashCode);
                        C94784cC c94784cC2 = (C94784cC) c0m42.get();
                        C112385Of c112385Of2 = c112385Of;
                        final int i6 = 0;
                        int count = c112385Of2 != null ? c112385Of2.mResultSet.getCount() : 0;
                        if (C94784cC.A00(c94784cC2).A03(threadKey2.A0z().hashCode())) {
                            C4DQ c4dqA00 = C94784cC.A00(c94784cC2);
                            if (C4DQ.A02(c4dqA00, threadKey2)) {
                                C4D5 c4d5A00 = C4DQ.A00(c4dqA00, threadKey2.A0z().hashCode());
                                if (c4d5A00 != null) {
                                    c4d5A00.BiY("num_messages_from_source", count);
                                }
                                Map currentSyncGroupState = MPLTracker.getCurrentSyncGroupState(1);
                                Number number5 = (Number) currentSyncGroupState.get("sync_status");
                                Object obj = currentSyncGroupState.get("last_sync_timestamp");
                                if (obj == null) {
                                    obj = 0L;
                                }
                                long jLongValue = ((Number) obj).longValue();
                                if (c4d5A00 != null) {
                                    c4d5A00.BiZ("mailbox_sync_status", number5 != null ? number5.longValue() : -1L);
                                    c4d5A00.Bib("is_mailbox_content_fresh", jLongValue >= ((C0Js) c4dqA00.A07.A00.get()).now() - SystemClock.elapsedRealtime());
                                }
                                if (number5 != null) {
                                    long jLongValue2 = number5.longValue();
                                    if (jLongValue2 == 0 && jLongValue == 0) {
                                        c4dqA00.A01 = true;
                                    } else {
                                        boolean z4 = jLongValue2 == 2 && jLongValue >= ((C0Js) c4dqA00.A07.A00.get()).now() - SystemClock.elapsedRealtime();
                                        c4dqA00.A01 = z4;
                                    }
                                }
                            }
                        }
                        C25W.A01(null, new PrimaryDataLoadOnDataLoadedEnd(iHashCode));
                        C25W.A01(null, new MsysThreadViewQuerySubscriberPreloadEnd(threadKey2.A0z().hashCode()));
                        ((AbstractC63092tJ) c83323tg3.A01.A00.get()).A0J("thread_view");
                        C112335Oa c112335Oa2 = c112335Oa;
                        if (c112335Oa2.mResultSet.getCount() == 0) {
                            int iHashCode2 = threadKey2.A0z().hashCode();
                            ((C94784cC) c0m42.get()).A04(fbUserSession, "triggerServerThreadLoad_start", iHashCode2);
                            ((C2S9) c83323tg3.A06.A00.get()).A01(new C95S(iHashCode2, 0, c83323tg3), Integer.valueOf(ThreadKey.A00(threadKey2.A06)), threadKey2.A0x());
                            return;
                        }
                        C02M.A05("MsysThreadViewQuerySubscriber.ThreadViewDataObserverCallback", 1693469706);
                        ((C94784cC) c0m42.get()).A04(fbUserSession, "primary_data_load_translation_start", iHashCode);
                        C25W.A01(null, new PrimaryDataLoadTranslationStart(iHashCode));
                        synchronized (c83323tg3) {
                            List list = c83323tg3.A0M;
                            if (list.isEmpty() || c112385Of2 == null) {
                                listA0m = C17700kr.A00;
                            } else {
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                int size = list.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    String str3 = ((Message) list.get(i7)).A1g;
                                    if (str3 == null) {
                                        throw C18N.A0j();
                                    }
                                    C18N.A1N(str3, linkedHashMapA10, i7);
                                }
                                int iA04 = C18N.A04(c112385Of2);
                                while (true) {
                                    iA04--;
                                    if (iA04 < 0) {
                                        break;
                                    }
                                    Long lAwl = c112385Of2.Awl(iA04);
                                    if (lAwl != null && (num = (Integer) linkedHashMapA10.get(lAwl.toString())) != null) {
                                        int iIntValue = num.intValue();
                                        if (iIntValue >= 0) {
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            while (list.size() > iIntValue) {
                                                String str4 = ((Message) list.remove(iIntValue)).A1g;
                                                if (str4 == null) {
                                                    throw C18N.A0j();
                                                }
                                                arrayListA0t.add(str4);
                                            }
                                            listA0m = AbstractC12100Xa.A0m(arrayListA0t);
                                        }
                                    }
                                }
                                listA0m = C17700kr.A00;
                            }
                        }
                        C83323tg.A06(c83323tg3, "threadview_translation_start", listA0m, false);
                        threadKey2.toString();
                        if (c112385Of2 != null) {
                            c112385Of2.mResultSet.getCount();
                        }
                        C112345Ob c112345Ob2 = c112345Ob;
                        c112345Ob2.mResultSet.getCount();
                        int i8 = i2;
                        int i9 = i3;
                        C180798ex c180798exA00 = C83323tg.A00(c83323tg3);
                        ImmutableList immutableList = null;
                        if (c112385Of2 != null && (numValueOf = Integer.valueOf(c112385Of2.mResultSet.getCount())) != null) {
                            c180798exA00.A01.set(numValueOf.intValue());
                        }
                        C60P c60p2 = (C60P) c83323tg3.A0Q.get();
                        Number number6 = number;
                        if (number6 == null || c60p2 == null || (messagesCollection = c60p2.A01) == null || (c60q = c60p2.A03) == null || (number4 = c60q.A02) == null || !number4.equals(number2)) {
                            z3 = false;
                        } else {
                            z3 = true;
                            immutableList = messagesCollection.A01;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int count2 = c112345Ob2.mResultSet.getCount();
                        for (int i10 = 0; i10 < count2; i10++) {
                            UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, c112345Ob2.mResultSet.getString(i10, 0));
                            User userA00 = ((C48332Ba) c83323tg3.A0G.A00.get()).A00(userKey);
                            if (userA00 != null) {
                                linkedHashMap.put(userKey, userA00);
                            }
                        }
                        C45G c45g = c83323tg3.A0L;
                        C112375Oe c112375Oe2 = c112375Oe;
                        C112355Oc c112355Oc2 = c112355Oc;
                        C2N5 c2n5A08 = c45g.A08(C5SN.A00(c112375Oe2, c112395Og, c112355Oc2, c112345Ob2, c112385Of2, c112335Oa2, c5Xf, c5sj), linkedHashMap);
                        AbstractMsysMessagesCollectionTranslator abstractMsysMessagesCollectionTranslator = c83323tg3.A0K;
                        ThreadSummary threadSummary = c2n5A08.A00;
                        Capabilities capabilities = threadSummary.A13;
                        ImmutableMap immutableMap = c2n5A08.A02;
                        Boolean boolValueOf = Boolean.valueOf(threadSummary.A2W);
                        C180768er c180768er2 = c180768er;
                        EnumC52332Tp enumC52332Tp = threadSummary.A0U;
                        C02M.A05("MessagesCollection.translateFromQueryResult", 997557398);
                        try {
                            MessagesCollection messagesCollectionA04 = AbstractMsysMessagesCollectionTranslator.A04(enumC52332Tp, threadKey2, abstractMsysMessagesCollectionTranslator, c112385Of2, c180768er2, capabilities, boolValueOf, number6, immutableList, immutableMap, i8, i9);
                            C02M.A00(483858829);
                            if (threadKey2.A1U() && !threadSummary.A0i.equals(threadKey2)) {
                                synchronized (c83323tg3) {
                                    List list2 = c83323tg3.A0N;
                                    if (list2.size() > 1) {
                                        throw AnonymousClass001.A0L("For optimitic thread, there should be at most 1 subscriber listener");
                                    }
                                    list2.clear();
                                    C83323tg.A02(c83323tg3);
                                }
                                ((C1OF) C273418w.A0D(c83323tg3.A08)).A0J(threadKey2, threadSummary, "MsysThreadViewQuerySubscriber");
                                C02M.A00(1606705745);
                                C25W.A01(null, new PrimaryDataLoadTranslationEnd(iHashCode));
                                ((C94784cC) c0m42.get()).A04(fbUserSession, "primary_data_load_translation_end", iHashCode);
                                C83323tg.A06(c83323tg3, "threadview_translation_end", listA0m, true);
                                return;
                            }
                            if (ThreadKey.A0a(threadKey2) && (messagesCollectionA04 == null || (messagesCollectionA04.A01.isEmpty() && messagesCollectionA04.A02))) {
                                i5 = -1140040146;
                            } else {
                                C60Q c60q2 = new C60Q(number6, number2, number3);
                                if (!z3) {
                                    User user = (User) linkedHashMap.get(UserKey.A00(Long.valueOf(threadKey2.A02)));
                                    DataFetchDisposition dataFetchDisposition = DataFetchDisposition.A0F;
                                    C24750yX.A0D(dataFetchDisposition);
                                    c60p = new C60P(dataFetchDisposition, messagesCollectionA04, threadSummary, c60q2, user, null, false);
                                } else {
                                    if (c60p2 == null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    User user2 = c60p2.A04;
                                    ThreadSummary threadSummary2 = c60p2.A02;
                                    List list3 = c60p2.A05;
                                    DataFetchDisposition dataFetchDisposition2 = c60p2.A00;
                                    boolean z5 = c60p2.A06;
                                    C24750yX.A0G(dataFetchDisposition2, 4);
                                    c60p = new C60P(dataFetchDisposition2, messagesCollectionA04, threadSummary2, c60q2, user2, list3, z5);
                                }
                                C83323tg.A03(c83323tg3, c60p, false);
                                ImmutableList immutableListA00 = AbstractC182618id.A00(threadSummary);
                                C02M.A05("MsysThreadViewQuerySubscriber.maybeRefreshUsersFromServer", -1633595569);
                                try {
                                    C2BK c2bk = c83323tg3.A0H;
                                    C2BW c2bw = c83323tg3.A0I;
                                    C187188rL c187188rL = new C187188rL(c2bk.A00(c2bw.A00(c2bw.A01(C2BX.A00))), c2bk, 0);
                                    C0M4 c0m43 = c83323tg3.A0B.A00;
                                    C114305Yu c114305Yu = (C114305Yu) c0m43.get();
                                    C2BG c2bg = C2BG.A00;
                                    C24750yX.A0G(c2bg, 3);
                                    new C114325Yw(c2bg, c187188rL, c114305Yu.A00, immutableListA00).A01(new U9W(i6) { // from class: X.8sX

                                        /* renamed from: $t */
                                        public final int f530$t;

                                        {
                                            this.f530$t = i6;
                                        }

                                        @Override // p000X.U9W
                                        public void CXo(C2C1 c2c1) {
                                        }

                                        @Override // p000X.U9W
                                        public void onFailure(Throwable th) {
                                            C18960nH.A0E("MsysThreadViewQuerySubscriber", "fetch users failed. Run callback without users");
                                        }
                                    });
                                    C02M.A00(366241657);
                                    if (threadKey2.A1R() || (threadKey2.A1H() && ((MobileConfigUnsafeContext) C1OH.A00((C1OH) c83323tg3.A0A.A00.get())).Ac4(36314700108800694L))) {
                                        ImmutableList.Builder builder = new ImmutableList.Builder();
                                        int count3 = c112355Oc2.mResultSet.getCount();
                                        for (int i11 = 0; i11 < count3; i11++) {
                                            builder.add((Object) new UserKey(EnumC27841Bf.FACEBOOK, c112355Oc2.mResultSet.getString(i11, 0)));
                                        }
                                        C114305Yu c114305Yu2 = (C114305Yu) c0m43.get();
                                        ImmutableList immutableListBuild = builder.build();
                                        C24750yX.A0C(immutableListBuild);
                                        C114325Yw c114325Yw = new C114325Yw(c2bg, null, c114305Yu2.A00, immutableListBuild);
                                        final int i12 = 1;
                                        c114325Yw.A01(new U9W(i12) { // from class: X.8sX

                                            /* renamed from: $t */
                                            public final int f530$t;

                                            {
                                                this.f530$t = i12;
                                            }

                                            @Override // p000X.U9W
                                            public void CXo(C2C1 c2c1) {
                                            }

                                            @Override // p000X.U9W
                                            public void onFailure(Throwable th) {
                                                C18960nH.A0E("MsysThreadViewQuerySubscriber", "fetch users failed. Run callback without users");
                                            }
                                        });
                                    }
                                    long j4 = j2;
                                    long j5 = j3;
                                    synchronized (c83323tg3) {
                                        C83323tg.A00(c83323tg3).A07.set(i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? EnumC180808ey.A07 : EnumC180808ey.A02 : EnumC180808ey.A06 : EnumC180808ey.A04 : EnumC180808ey.A03);
                                        C83323tg.A00(c83323tg3).A06.set(i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? EnumC180808ey.A07 : EnumC180808ey.A02 : EnumC180808ey.A06 : EnumC180808ey.A04 : EnumC180808ey.A03);
                                        C83323tg.A00(c83323tg3).A05.set(j4);
                                        C83323tg.A00(c83323tg3).A04.set(j5);
                                        final C180838f1 c180838f1 = new C180838f1(threadKey2, c83323tg3, j4, j5);
                                        ((C28371Dz) c83323tg3.A05.A00.get()).execute(new Runnable() { // from class: X.8f2
                                            public static final String __redex_internal_original_name = "MsysThreadViewQuerySubscriber$sam$java_lang_Runnable$0";

                                            @Override // java.lang.Runnable
                                            public final /* synthetic */ void run() {
                                                c180838f1.invoke();
                                            }
                                        });
                                    }
                                    i5 = 1793514205;
                                } catch (Throwable th) {
                                    th = th;
                                    i4 = 517856067;
                                    C02M.A00(i4);
                                    throw th;
                                }
                            }
                            C02M.A00(i5);
                            ((C94784cC) c0m42.get()).A04(fbUserSession, "primary_data_load_translation_end", iHashCode);
                            C83323tg.A06(c83323tg3, "threadview_translation_end", listA0m, true);
                            C25W.A01(null, new PrimaryDataLoadTranslationEnd(iHashCode));
                        } catch (Throwable th2) {
                            th = th2;
                            i4 = 1741391651;
                        }
                    }
                };
                C41201r9 c41201r9 = (C41201r9) c83323tg2.A0C.A00.get();
                ThreadKey threadKey2 = c83323tg2.A0J;
                C1DO c1do = C1DO.A0A;
                C24750yX.A0D(c1do);
                if (C41201r9.A06(threadKey2, c41201r9, c1do) && C18N.A1X(C41201r9.A02(c41201r9), 36319897020284714L)) {
                    ((Executor) AbstractC272018e.A05(16441)).execute(runnable);
                } else {
                    runnable.run();
                }
            }
        };
        c0m4.get();
        boolean zA02 = ((C1OH) c0m4.get()).A02(threadKey);
        boolean zA01 = ((C1OH) c0m4.get()).A01();
        c0m4.get();
        FbUserSession fbUserSession = c83323tg.A00;
        Long.parseLong(((FbUserSessionImpl) fbUserSession).A02);
        c37771kB.A00(mailboxOrca$ThreadViewDataObserverCallback, null, null, AbstractC84463wF.A01(), strValueOf, str, String.valueOf(threadKey.A0z().hashCode()), 0, i, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, j, true, zAc4, true, true, true, false, false, false, false, true, true, z, false, z2, zAc42, false, zA02, zA01, AbstractC112195Nk.A00(fbUserSession).Ac4(54324717749796981L), false, false).D4A(new C4ND(c83323tg, 0));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.3tg) */
    public static final synchronized void A05(C83323tg c83323tg, String str, String str2, boolean z, boolean z2) {
        synchronized (c83323tg) {
            List list = c83323tg.A0N;
            if (list.isEmpty()) {
                C273418w.A06(c83323tg.A04).DBJ("MsysThreadViewSubscriberErrorWithoutCallback", str2, 1);
            }
            if (!list.isEmpty()) {
                ((ExecutorService) C273418w.A0D(c83323tg.A0F)).execute(new AV6(c83323tg, str, str2, z, z2));
            }
        }
    }

    public static final void A06(C83323tg c83323tg, String str, List list, boolean z) {
        c83323tg.A02.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342158894733797716L)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C0M4 c0m4 = c83323tg.A09.A00;
                ((MessagingPerformanceLogger) c0m4.get()).A0q(strA0h, str);
                if (z) {
                    MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
                    C24750yX.A0G(strA0h, 0);
                    C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLogger);
                    int iHashCode = strA0h.hashCode();
                    C102184ps.A00(c102184psA03).markerEnd(5513931, iHashCode, (short) 2);
                    Map map = c102184psA03.A07;
                    if (map.get(strA0h) != null) {
                        C102184ps.A00(c102184psA03).markerEnd(231288954, iHashCode, (short) 2);
                    }
                    map.remove(strA0h);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    public final synchronized C9HL A07(Integer num) {
        C9HL c9hl;
        c9hl = null;
        if (num != null) {
            Iterator it = this.A0N.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C9HL) next).A01 == num) {
                    c9hl = next;
                    break;
                }
            }
            c9hl = c9hl;
        }
        return c9hl;
    }

    public final synchronized void A08() {
        AtomicReference atomicReference = this.A0S;
        if (atomicReference.get() != null) {
            atomicReference.set(null);
            C5OS c5os = (C5OS) this.A0R.getAndSet(null);
            if (c5os != null) {
                c5os.DGk();
            }
            this.A0O.set(true);
            A01(this);
        }
    }

    public final void A09(int i, String str) {
        C180798ex c180798exA00 = A00(this);
        ThreadKey threadKey = this.A0J;
        C5OS c5os = (C5OS) this.A0R.get();
        C2S9 c2s9 = (C2S9) C273418w.A0D(this.A06);
        ACU acu = new ACU(this, new SettableFuture(), false);
        C24750yX.A0G(c2s9, 4);
        int i2 = c180798exA00.A01.get() + i;
        boolean zAreEqual = C24750yX.areEqual(str, "empty_state_force_fetch");
        AtomicInteger atomicInteger = c180798exA00.A02;
        boolean z = atomicInteger.get() != i2;
        C0M4 c0m4 = c180798exA00.A00.A00;
        long jA0F = C18P.A0F(c0m4);
        AtomicLong atomicLong = c180798exA00.A03;
        boolean zA1T = C18O.A1T((jA0F > (atomicLong.get() + 2000) ? 1 : (jA0F == (atomicLong.get() + 2000) ? 0 : -1)));
        if (z || zA1T || zAreEqual) {
            atomicInteger.set(i2);
            atomicLong.set(C18P.A0F(c0m4));
            c180798exA00.A00(c2s9, threadKey, acu, c5os, false);
        }
    }

    public final synchronized void A0A(MessageDeepLinkInfo messageDeepLinkInfo) {
        AtomicReference atomicReference = this.A0S;
        if (!C24750yX.areEqual(atomicReference.get(), messageDeepLinkInfo)) {
            atomicReference.set(messageDeepLinkInfo);
            C5OS c5os = (C5OS) this.A0R.getAndSet(null);
            if (c5os != null) {
                c5os.DGk();
            }
            this.A0O.set(true);
            A01(this);
        }
    }
}
