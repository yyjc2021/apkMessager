package p000X;

import com.facebook.messaging.followup.plugins.metadataloader.followup.InboxFollowupsMetadataLoader;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.inbox.TasMetadataLoader;
import com.facebook.messaging.threadlist.unread.data.plugins.dataloader.RichContextMetadataLoader;
import com.facebook.messaging.typingindicator.plugins.metadataloader.inbox.TypingIndicatorMetadataLoader;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.systrace.Systrace;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.1jG */
/* loaded from: classes2.dex */
public final class C37291jG {
    public final C37271jE A00;

    public C37291jG(C37271jE c37271jE) {
        this.A00 = c37271jE;
    }

    public AnonymousClass499 A00(String str) {
        AnonymousClass499 c59832nd;
        long j;
        C37281jF c37281jF = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c37281jF.A08;
        c1ye.A05("messaging.threadlist.threadmetadataloader.ThreadMetadataLoaderInterfaceSpec", "getMetadataProvider");
        try {
            try {
                try {
                    if (str.equals("thread_action_system") && C37281jF.A02(c37281jF)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.biimthreadactionsystem.inbox.TasMetadataLoader", "getMetadataProvider");
                        c59832nd = new AnonymousClass499() { // from class: X.2nd
                            public final AnonymousClass289 A00 = C59842ne.A01;

                            public C59832nd() {
                            }

                            @Override // p000X.AnonymousClass499
                            public AnonymousClass289 Auy() {
                                return this.A00;
                            }

                            @Override // p000X.AnonymousClass499
                            public /* bridge */ /* synthetic */ C4BY B07(ThreadSummary threadSummary) {
                                C24750yX.A0G(threadSummary, 0);
                                Object obj = ((C59792nY) AbstractC29061Hl.A06(tasMetadataLoader.A00, 68099)).A05.get(Long.valueOf(threadSummary.A0i.A0w()));
                                if (obj == null) {
                                    obj = "";
                                }
                                for (EnumC681638s enumC681638s : EnumC681638s.values()) {
                                    if (C24750yX.areEqual(enumC681638s.key, obj)) {
                                        return new C59842ne(enumC681638s);
                                    }
                                }
                                return null;
                            }
                        };
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals(AbstractC76793hO.A00(344)) && C37281jF.A04(c37281jF)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.typingindicator.metadataloader.inbox.TypingIndicatorMetadataLoader", "getMetadataProvider");
                        c59832nd = ((C77573iz) C273418w.A0D(c37281jF.A03.A04)).A09;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("InboxFollowupsMetadataLoader") && C37281jF.A01(c37281jF)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.followup.metadataloader.followup.InboxFollowupsMetadataLoader", "getMetadataProvider");
                        c59832nd = c37281jF.A00.A04;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("rich_context_metadata_loader") || !C37281jF.A03(c37281jF)) {
                            return null;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.threadlist.unread.data.dataloader.RichContextMetadataLoader", "getMetadataProvider");
                        final RichContextMetadataLoader richContextMetadataLoader = c37281jF.A02;
                        c59832nd = new AnonymousClass499() { // from class: X.3UZ
                            public final AnonymousClass289 A00 = C672832z.A01;

                            @Override // p000X.AnonymousClass499
                            public AnonymousClass289 Auy() {
                                return this.A00;
                            }

                            @Override // p000X.AnonymousClass499
                            public /* bridge */ /* synthetic */ C4BY B07(ThreadSummary threadSummary) {
                                C24750yX.A0G(threadSummary, 0);
                                C2AT c2at = (C2AT) C273418w.A0D(richContextMetadataLoader.A00);
                                ThreadKey threadKey = threadSummary.A0i;
                                if (threadKey != null) {
                                    return (C672832z) c2at.A0M.get(Long.valueOf(C2AT.A00(threadKey)));
                                }
                                return null;
                            }
                        };
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c59832nd;
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A01() {
        C37281jF c37281jF = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c37281jF.A08;
        c1ye.A05("messaging.threadlist.threadmetadataloader.ThreadMetadataLoaderInterfaceSpec", "onSubscribe");
        try {
            try {
                if (C37281jF.A02(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.biimthreadactionsystem.inbox.TasMetadataLoader", "onSubscribe");
                    try {
                        TasMetadataLoader tasMetadataLoader = c37281jF.A01;
                        ((C59792nY) AbstractC29061Hl.A06(tasMetadataLoader.A00, 68099)).A01(tasMetadataLoader.A01);
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C37281jF.A04(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.typingindicator.metadataloader.inbox.TypingIndicatorMetadataLoader", "onSubscribe");
                    final TypingIndicatorMetadataLoader typingIndicatorMetadataLoader = c37281jF.A03;
                    C02M.A05("TypingIndicatorMetadataLoader.onSubscribe", -75124520);
                    try {
                        if (!typingIndicatorMetadataLoader.A06.get()) {
                            C1IT c1it = (C1IT) typingIndicatorMetadataLoader.A03.A00.get();
                            C1I7 c1i7 = (C1I7) typingIndicatorMetadataLoader.A02.A00.get();
                            c1i7.A01 = new Runnable() { // from class: X.3iy
                                public static final String __redex_internal_original_name = "TypingIndicatorMetadataLoader$onSubscribe$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    TypingIndicatorMetadataLoader typingIndicatorMetadataLoader2 = typingIndicatorMetadataLoader;
                                    typingIndicatorMetadataLoader2.A06.set(true);
                                    TypingIndicatorMetadataLoader.A00(typingIndicatorMetadataLoader2);
                                }
                            };
                            c1i7.A03("InboxUpdateList");
                            c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
                            typingIndicatorMetadataLoader.A00 = c1it.A03(c1i7.A01(), "KeepExisting");
                        }
                        C02M.A00(1512046456);
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Throwable th) {
                        C02M.A00(1652778214);
                        throw th;
                    }
                }
                if (C37281jF.A01(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.followup.metadataloader.followup.InboxFollowupsMetadataLoader", "onSubscribe");
                    InboxFollowupsMetadataLoader inboxFollowupsMetadataLoader = c37281jF.A00;
                    ((C2AT) C273418w.A0D(inboxFollowupsMetadataLoader.A03)).A00 = new C3GQ(inboxFollowupsMetadataLoader);
                    ((C141896kN) C273418w.A0D(inboxFollowupsMetadataLoader.A02)).A00 = new C3GR(inboxFollowupsMetadataLoader);
                }
                if (C37281jF.A03(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadlist.unread.data.dataloader.RichContextMetadataLoader", "onSubscribe");
                    RichContextMetadataLoader richContextMetadataLoader = c37281jF.A02;
                    ((C2AT) C273418w.A0D(richContextMetadataLoader.A00)).A01 = richContextMetadataLoader.A02;
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A02() {
        int readHoldCount;
        C37281jF c37281jF = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c37281jF.A08;
        c1ye.A05("messaging.threadlist.threadmetadataloader.ThreadMetadataLoaderInterfaceSpec", "onUnsubscribe");
        try {
            try {
                if (C37281jF.A02(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.biimthreadactionsystem.inbox.TasMetadataLoader", "onUnsubscribe");
                    try {
                        C59792nY c59792nY = (C59792nY) AbstractC29061Hl.A06(c37281jF.A01.A00, 68099);
                        c59792nY.A05.clear();
                        ((C23K) c59792nY.A03.A00.get()).A01(c59792nY.A04);
                        c59792nY.A00 = null;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C37281jF.A04(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.typingindicator.metadataloader.inbox.TypingIndicatorMetadataLoader", "onUnsubscribe");
                    TypingIndicatorMetadataLoader typingIndicatorMetadataLoader = c37281jF.A03;
                    ListenableFuture listenableFuture = typingIndicatorMetadataLoader.A00;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(true);
                    }
                    typingIndicatorMetadataLoader.A00 = null;
                    C77573iz c77573iz = (C77573iz) typingIndicatorMetadataLoader.A04.A00.get();
                    c77573iz.A08.A00.get();
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340993159993616L)) {
                        AbstractC89004Da abstractC89004Da = c77573iz.A01;
                        if (abstractC89004Da != null) {
                            ReentrantReadWriteLock.ReadLock lock = c77573iz.A0G.readLock();
                            lock.lock();
                            try {
                                List listA0m = AbstractC12100Xa.A0m(c77573iz.A0F);
                                lock.unlock();
                                Iterator it = listA0m.iterator();
                                while (it.hasNext()) {
                                    ((C46M) c77573iz.A07.A00.get()).CpA((ThreadKey) it.next(), abstractC89004Da);
                                }
                            } catch (Throwable th) {
                                lock.unlock();
                                throw th;
                            }
                        }
                        ReentrantReadWriteLock reentrantReadWriteLock = c77573iz.A0G;
                        ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
                        int i = 0;
                        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                            for (int i2 = 0; i2 < readHoldCount; i2++) {
                                lock2.unlock();
                            }
                        } else {
                            readHoldCount = 0;
                        }
                        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                        writeLock.lock();
                        try {
                            c77573iz.A0D.clear();
                            c77573iz.A0F.clear();
                            c77573iz.A0E.clear();
                            c77573iz.A0B.clear();
                            c77573iz.A0C.clear();
                            while (i < readHoldCount) {
                                lock2.lock();
                                i++;
                            }
                            writeLock.unlock();
                            if (c77573iz.A03) {
                                InterfaceC76223ei interfaceC76223ei = c77573iz.A00;
                                if (interfaceC76223ei != null) {
                                    ((C4GJ) c77573iz.A06.A00.get()).A09(new C22366AkS(interfaceC76223ei, 18));
                                }
                                c77573iz.A03 = false;
                            }
                            c77573iz.A01 = null;
                            c77573iz.A00 = null;
                            c77573iz.A03 = false;
                            c77573iz.A02 = null;
                        } catch (Throwable th2) {
                            while (i < readHoldCount) {
                                lock2.lock();
                                i++;
                            }
                            writeLock.unlock();
                            throw th2;
                        }
                    }
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                }
                if (C37281jF.A01(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.followup.metadataloader.followup.InboxFollowupsMetadataLoader", "onUnsubscribe");
                    InboxFollowupsMetadataLoader inboxFollowupsMetadataLoader = c37281jF.A00;
                    ((C2AT) C273418w.A0D(inboxFollowupsMetadataLoader.A03)).A00 = null;
                    ((C141896kN) C273418w.A0D(inboxFollowupsMetadataLoader.A02)).A00 = null;
                }
                if (C37281jF.A03(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadlist.unread.data.dataloader.RichContextMetadataLoader", "onUnsubscribe");
                    ((C2AT) C273418w.A0D(c37281jF.A02.A00)).A01 = null;
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x01a0 A[Catch: all -> 0x027c, TryCatch #5 {all -> 0x027c, blocks: (B:224:0x0162, B:225:0x016b, B:227:0x0171, B:229:0x0180, B:231:0x0186, B:233:0x018c, B:238:0x01a8, B:235:0x01a0, B:239:0x01af, B:241:0x01b7, B:242:0x01bb, B:243:0x01c4, B:245:0x01ca, B:246:0x01d4, B:247:0x01df, B:249:0x01e5, B:251:0x01f2, B:252:0x01f6, B:253:0x01fe, B:255:0x0204, B:256:0x0216, B:257:0x021f, B:259:0x0225, B:261:0x0232, B:262:0x0236, B:264:0x023c, B:265:0x0244, B:267:0x024a, B:268:0x025e), top: B:313:0x0162, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(C37091iv c37091iv) {
        int readHoldCount;
        int readHoldCount2;
        int i;
        C37281jF c37281jF = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c37281jF.A08;
        c1ye.A05("messaging.threadlist.threadmetadataloader.ThreadMetadataLoaderInterfaceSpec", "onThreadListDataLoaded");
        try {
            try {
                if (C37281jF.A02(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.biimthreadactionsystem.inbox.TasMetadataLoader", "onThreadListDataLoaded");
                    try {
                        C59792nY c59792nY = (C59792nY) AbstractC29061Hl.A06(c37281jF.A01.A00, 68099);
                        c59792nY.A05.clear();
                        ((C23K) c59792nY.A03.A00.get()).A01(c59792nY.A04);
                        c59792nY.A01 = c37091iv.A02.A00();
                        c59792nY.A01(null);
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C37281jF.A04(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.typingindicator.metadataloader.inbox.TypingIndicatorMetadataLoader", "onThreadListDataLoaded");
                    TypingIndicatorMetadataLoader typingIndicatorMetadataLoader = c37281jF.A03;
                    C02M.A05("TypingIndicatorMetadataLoader.onThreadListDataLoaded", 1162819264);
                    try {
                        AtomicBoolean atomicBoolean = typingIndicatorMetadataLoader.A06;
                        if (!atomicBoolean.get()) {
                            atomicBoolean.set(true);
                            TypingIndicatorMetadataLoader.A00(typingIndicatorMetadataLoader);
                        }
                        final C77573iz c77573iz = (C77573iz) typingIndicatorMetadataLoader.A04.A00.get();
                        List<ThreadKey> listA00 = c37091iv.A02.A00();
                        C02M.A05("TypingIndicatorStore.updateSubscriptions", 736153797);
                        try {
                            C0M4 c0m4 = c77573iz.A08.A00;
                            c0m4.get();
                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340993159993616L)) {
                                c0m4.get();
                                int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622468136764458L);
                                if (iAxI > 0) {
                                    listA00 = AbstractC12100Xa.A0p(listA00, iAxI);
                                }
                                ReentrantReadWriteLock reentrantReadWriteLock = c77573iz.A0G;
                                ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                                int i2 = 0;
                                if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                                    readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                                    for (int i3 = 0; i3 < readHoldCount; i3++) {
                                        lock.unlock();
                                    }
                                } else {
                                    readHoldCount = 0;
                                }
                                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                                writeLock.lock();
                                try {
                                    Map map = c77573iz.A0B;
                                    map.clear();
                                    for (ThreadKey threadKey : listA00) {
                                        if (threadKey.A12()) {
                                            map.put(Long.valueOf(threadKey.A01), threadKey);
                                        }
                                    }
                                    while (i2 < readHoldCount) {
                                        lock.lock();
                                        i2++;
                                    }
                                    writeLock.unlock();
                                    if (!c77573iz.A03 && !map.isEmpty()) {
                                        ((Executor) c77573iz.A05.A00.get()).execute(new Runnable() { // from class: X.3j4
                                            public static final String __redex_internal_original_name = "TypingIndicatorStore$ensureMsysListenerRegistered$1";

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                try {
                                                    final C77573iz c77573iz2 = c77573iz;
                                                    AnonymousClass289 anonymousClass289 = C77573iz.A0H;
                                                    InterfaceC76223ei interfaceC76223ei = c77573iz2.A00;
                                                    if (interfaceC76223ei == null) {
                                                        C02M.A05("TypingIndicatorStore.createMsysListener", 2023846401);
                                                        try {
                                                            interfaceC76223ei = new InterfaceC76223ei() { // from class: X.2vH
                                                                @Override // p000X.InterfaceC76223ei
                                                                public final void CXC(Set set) {
                                                                    if (set.contains("tam_typing_indicator_list")) {
                                                                        C77573iz c77573iz3 = c77573iz2;
                                                                        AnonymousClass289 anonymousClass2892 = C77573iz.A0H;
                                                                        C3j2 c3j2 = c77573iz3.A0A;
                                                                        C187208rO c187208rO = new C187208rO(c77573iz3, 34);
                                                                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c3j2.mMailboxApiHandleMetaProvider.ARm(0);
                                                                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187208rO);
                                                                        if (interfaceExecutorC879147rARm.CtE(new C187678sK(c3j2, mailboxFutureImplA06, 21))) {
                                                                            return;
                                                                        }
                                                                        mailboxFutureImplA06.cancel(false);
                                                                    }
                                                                }

                                                                @Override // p000X.InterfaceC76223ei
                                                                public /* synthetic */ void CXD(Set set, Map map2) {
                                                                }
                                                            };
                                                            C02M.A00(-79611400);
                                                            c77573iz2.A00 = interfaceC76223ei;
                                                        } catch (Throwable th) {
                                                            C02M.A00(-1078136689);
                                                            throw th;
                                                        }
                                                    }
                                                    ((C4GJ) c77573iz2.A06.A00.get()).A09(new C4ND(interfaceC76223ei, 2));
                                                    c77573iz2.A03 = true;
                                                } catch (Exception e2) {
                                                    C18960nH.A0H("TypingIndicatorStore", "Failed to add msys listener", e2);
                                                }
                                            }
                                        });
                                    }
                                    ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
                                    int i4 = 0;
                                    if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                                        readHoldCount2 = reentrantReadWriteLock.getReadHoldCount();
                                        for (int i5 = 0; i5 < readHoldCount2; i5++) {
                                            lock2.unlock();
                                        }
                                    } else {
                                        readHoldCount2 = 0;
                                    }
                                    ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock.writeLock();
                                    writeLock2.lock();
                                    try {
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj : listA00) {
                                            ThreadKey threadKey2 = (ThreadKey) obj;
                                            Map map2 = c77573iz.A0C;
                                            Object objValueOf = map2.get(threadKey2);
                                            if (objValueOf == null) {
                                                if (ThreadKey.A0q(threadKey2)) {
                                                    boolean z = threadKey2.A1T();
                                                    objValueOf = Boolean.valueOf(z);
                                                    map2.put(threadKey2, objValueOf);
                                                } else {
                                                    if (threadKey2.A1L()) {
                                                        c0m4.get();
                                                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340993160124689L)) {
                                                        }
                                                    }
                                                    objValueOf = Boolean.valueOf(z);
                                                    map2.put(threadKey2, objValueOf);
                                                }
                                            }
                                            if (((Boolean) objValueOf).booleanValue()) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            linkedHashSet.add((ThreadKey) it.next());
                                        }
                                        Set set = c77573iz.A0F;
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj2 : set) {
                                            if (!linkedHashSet.contains((ThreadKey) obj2)) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        AbstractC89004Da abstractC89004DaA00 = C77573iz.A00(c77573iz);
                                        Iterator it2 = arrayList2.iterator();
                                        while (it2.hasNext()) {
                                            ((C46M) C273418w.A0D(c77573iz.A07)).CpA((ThreadKey) it2.next(), abstractC89004DaA00);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj3 : arrayList) {
                                            if (!set.contains((ThreadKey) obj3)) {
                                                arrayList3.add(obj3);
                                            }
                                        }
                                        if (!arrayList3.isEmpty()) {
                                            AbstractC89004Da abstractC89004DaA002 = C77573iz.A00(c77573iz);
                                            Iterator it3 = arrayList3.iterator();
                                            while (it3.hasNext()) {
                                                ((C46M) c77573iz.A07.A00.get()).A6v((ThreadKey) it3.next(), abstractC89004DaA002);
                                            }
                                        }
                                        set.clear();
                                        set.addAll(arrayList);
                                        while (i4 < readHoldCount2) {
                                            lock2.lock();
                                            i4++;
                                        }
                                        writeLock2.unlock();
                                        i = 805209410;
                                    } catch (Throwable th) {
                                        while (i4 < readHoldCount2) {
                                            lock2.lock();
                                            i4++;
                                        }
                                        writeLock2.unlock();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    while (i2 < readHoldCount) {
                                        lock.lock();
                                        i2++;
                                    }
                                    writeLock.unlock();
                                    throw th2;
                                }
                            } else {
                                i = 1819955925;
                            }
                            C02M.A00(i);
                            C02M.A00(-1819664988);
                            long j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } catch (Throwable th3) {
                            C02M.A00(1690173848);
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        C02M.A00(-1406858142);
                        throw th4;
                    }
                }
                if (C37281jF.A01(c37281jF)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.followup.metadataloader.followup.InboxFollowupsMetadataLoader", "onThreadListDataLoaded");
                    InboxFollowupsMetadataLoader inboxFollowupsMetadataLoader = c37281jF.A00;
                    ((C2AT) C273418w.A0D(inboxFollowupsMetadataLoader.A03)).A0C(inboxFollowupsMetadataLoader.A00, c37091iv.A02.A01);
                    C18P.A18(c1ye);
                }
            } catch (Throwable th5) {
                C18P.A18(c1ye);
                throw th5;
            }
        } finally {
            c1ye.A00();
        }
    }
}
