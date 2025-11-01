package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.messaging.communitymessaging.selectivesync.threadlist.eventhandler.SelectiveSyncThreadListHandler$SavedSyncStateData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.events.common.data.OnDataChanged;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreate;
import com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterChanged;
import com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterInit;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.2hA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57132hA implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A03;
    public final InterfaceC873044k A07;
    public final C2RU A08;
    public volatile boolean A0G;
    public final C273418w A02 = C273518x.A00(16429);
    public final C273418w A06 = C273318u.A00(16442);
    public final C273418w A0D = C273518x.A00(67828);
    public final C273418w A05 = C273518x.A00(65753);
    public final C273418w A04 = C273518x.A00(67028);
    public final AtomicBoolean A09 = new AtomicBoolean(false);
    public final AtomicReference A0B = new AtomicReference();
    public final C0K4 A0C = AnonymousClass016.A00(C0RG.A01, new C2r6(this, 37));
    public final AtomicReference A0A = new AtomicReference();
    public final AtomicReference A0E = new AtomicReference(EnumC28201Db.A02);
    public volatile long A0F = Long.MIN_VALUE;

    public C57132hA(Context context, FbUserSession fbUserSession, C39601o4 c39601o4) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A07 = c39601o4.A04;
        this.A08 = (C2RU) c39601o4.A02.A00.get();
        this.A03 = C273318u.A01(context, 67032);
    }

    public static final C57212hJ A00(C57132hA c57132hA) {
        return (C57212hJ) c57132hA.A0D.A00.get();
    }

    public static final EnumC28201Db A01(C57132hA c57132hA) {
        Object obj = c57132hA.A0E.get();
        C24750yX.A0C(obj);
        return (EnumC28201Db) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0 A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:3:0x0008, B:7:0x001f, B:9:0x0025, B:11:0x002f, B:13:0x0042, B:14:0x004f, B:18:0x005b, B:32:0x00a8, B:34:0x00b0, B:35:0x00ba, B:43:0x0110, B:45:0x0130, B:46:0x0136, B:48:0x014a, B:50:0x0160, B:51:0x0166, B:25:0x008e, B:27:0x0098, B:28:0x009d, B:31:0x00a5, B:19:0x005e, B:21:0x0076, B:22:0x007b, B:52:0x0167, B:36:0x00cb, B:39:0x00db, B:40:0x00e4, B:42:0x00ea), top: B:59:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea A[Catch: all -> 0x015f, LOOP:0: B:40:0x00e4->B:42:0x00ea, LOOP_END, TRY_LEAVE, TryCatch #1 {all -> 0x015f, blocks: (B:36:0x00cb, B:39:0x00db, B:40:0x00e4, B:42:0x00ea), top: B:60:0x00cb, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0130 A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:3:0x0008, B:7:0x001f, B:9:0x0025, B:11:0x002f, B:13:0x0042, B:14:0x004f, B:18:0x005b, B:32:0x00a8, B:34:0x00b0, B:35:0x00ba, B:43:0x0110, B:45:0x0130, B:46:0x0136, B:48:0x014a, B:50:0x0160, B:51:0x0166, B:25:0x008e, B:27:0x0098, B:28:0x009d, B:31:0x00a5, B:19:0x005e, B:21:0x0076, B:22:0x007b, B:52:0x0167, B:36:0x00cb, B:39:0x00db, B:40:0x00e4, B:42:0x00ea), top: B:59:0x0008, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(FbUserSession fbUserSession, C57132hA c57132hA, EnumC28201Db enumC28201Db, C2X3 c2x3, List list, long j, long j2) {
        int i;
        String str;
        ArrayList arrayList;
        List list2;
        String strA0i;
        C2RU c2ru;
        C52742Wq c52742Wq;
        int iA00;
        LinkedHashMap linkedHashMap;
        Iterator it;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxFutureImpl mailboxFutureImplA042;
        C02M.A05("SelectiveSyncThreadListHandler.syncLatestThreadsActivity", -1748293165);
        try {
            if (!c57132hA.A09.get() || j == Long.MAX_VALUE || list.isEmpty() || !c2x3.A01(j2)) {
                list.isEmpty();
                i = -814182647;
            } else {
                C39611o5 c39611o5 = (C39611o5) c57132hA.A07;
                C24750yX.A0G(enumC28201Db, 1);
                if (c39611o5.D7y(enumC28201Db)) {
                    C18960nH.A0G("CmmThreadListDeterminator", AnonymousClass001.A0Z(enumC28201Db, "Received unexpected filter ", AnonymousClass001.A0k()));
                }
                int iOrdinal = enumC28201Db.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 12) {
                        list2 = C17700kr.A00;
                    } else {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        if (C39611o5.A00(fbUserSession, c39611o5)) {
                            arrayListA0t.add("JOINED_PUBLIC_CHANNELS");
                        }
                        list2 = arrayListA0t;
                        if (C39611o5.A01(fbUserSession, c39611o5)) {
                            str = "JOINED_COMMUNITY_CHANNELS";
                            arrayList = arrayListA0t;
                            arrayList.add(str);
                            list2 = arrayList;
                        }
                    }
                    strA0i = C18P.A0i();
                    c2ru = c57132hA.A08;
                    if (c2ru != null) {
                        c2ru.A0I("selective_sync_remediation_start");
                        c2ru.A0V("selective_sync_remediation_id", strA0i);
                    }
                    c52742Wq = (C52742Wq) AbstractC29061Hl.A06(fbUserSession, 65699);
                    C02M.A05("SelectiveSyncThreadListHandler.createThreadsMap", -1983072797);
                    try {
                        iA00 = C03S.A00(AnonymousClass177.A1Q(list, 10));
                        if (iA00 < 16) {
                            iA00 = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iA00);
                        it = list.iterator();
                        while (it.hasNext()) {
                            ThreadSummary threadSummary = (ThreadSummary) ((Parcelable) it.next());
                            C24750yX.A0G(threadSummary, 0);
                            linkedHashMap.put(C18O.A0g(threadSummary.A0i), C18O.A0x(AbstractC44809L6o.A00(23), Long.valueOf(threadSummary.A0N)));
                        }
                        C02M.A00(872976926);
                        interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                        mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                        mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                        if (!interfaceExecutorC879147rARm.CtE(new C59040ThF(c52742Wq, mailboxFutureImplA042, mailboxFutureImplA04, strA0i, list2, linkedHashMap, j))) {
                            mailboxFutureImplA04.cancel(false);
                            mailboxFutureImplA042.cancel(false);
                        }
                        C5Qk c5Qk = new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042);
                        list.size();
                        C71943Sf c71943Sf = new C71943Sf();
                        c71943Sf.A01 = list2;
                        c71943Sf.A00 = c2x3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5Qk.A00(c71943Sf);
                        c5Qk.A01.addResultCallback(new C35680Gyd(fbUserSession, c57132hA, strA0i));
                        c57132hA.A0B.set(c5Qk.A00);
                        i = 1127897152;
                    } catch (Throwable th) {
                        C02M.A00(-1009413378);
                        throw th;
                    }
                } else {
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    if (((C16390h0) ((C40141p4) C273418w.A0D(c39611o5.A00)).A01.getValue()).A4W) {
                        arrayListA0t2.add("JOINED_PUBLIC_CHANNELS");
                    }
                    list2 = arrayListA0t2;
                    if (C18P.A1Z(((C40121p0) C273418w.A0D(c39611o5.A03)).A02)) {
                        str = "BUMPED_TO_INBOX_COMMUNITY_CHANNELS";
                        arrayList = arrayListA0t2;
                        arrayList.add(str);
                        list2 = arrayList;
                    }
                    strA0i = C18P.A0i();
                    c2ru = c57132hA.A08;
                    if (c2ru != null) {
                    }
                    c52742Wq = (C52742Wq) AbstractC29061Hl.A06(fbUserSession, 65699);
                    C02M.A05("SelectiveSyncThreadListHandler.createThreadsMap", -1983072797);
                    iA00 = C03S.A00(AnonymousClass177.A1Q(list, 10));
                    if (iA00 < 16) {
                    }
                    linkedHashMap = new LinkedHashMap(iA00);
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    C02M.A00(872976926);
                    interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    if (!interfaceExecutorC879147rARm.CtE(new C59040ThF(c52742Wq, mailboxFutureImplA042, mailboxFutureImplA04, strA0i, list2, linkedHashMap, j))) {
                    }
                    C5Qk c5Qk2 = new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042);
                    list.size();
                    C71943Sf c71943Sf2 = new C71943Sf();
                    c71943Sf2.A01 = list2;
                    c71943Sf2.A00 = c2x3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c5Qk2.A00(c71943Sf2);
                    c5Qk2.A01.addResultCallback(new C35680Gyd(fbUserSession, c57132hA, strA0i));
                    c57132hA.A0B.set(c5Qk2.A00);
                    i = 1127897152;
                }
            }
            C02M.A00(i);
        } catch (Throwable th2) {
            C02M.A00(-2074983930);
            throw th2;
        }
    }

    private final void A03(final FbUserSession fbUserSession, final EnumC28201Db enumC28201Db, boolean z) {
        EnumC28201Db enumC28201Db2 = (EnumC28201Db) this.A0E.getAndSet(enumC28201Db);
        if (enumC28201Db != enumC28201Db2) {
            if (z) {
                C24750yX.A0F(enumC28201Db2);
                if (!this.A07.D7y(enumC28201Db2)) {
                    A04(this, enumC28201Db2, 6, false);
                }
            }
            if (this.A07.D7y(enumC28201Db) || !z) {
                return;
            }
            ((C2NS) this.A0C.getValue()).A01(new Runnable() { // from class: X.3Yy
                public static final String __redex_internal_original_name = "SelectiveSyncThreadListHandler$updateSyncForFilter$1";

                @Override // java.lang.Runnable
                public final void run() {
                    FbUserSession fbUserSession2 = fbUserSession;
                    C57222hK c57222hK = (C57222hK) AbstractC29061Hl.A06(fbUserSession2, 67827);
                    EnumC28201Db enumC28201Db3 = enumC28201Db;
                    C24750yX.A0G(enumC28201Db3, 0);
                    C57232hL c57232hL = (C57232hL) c57222hK.A00.get(enumC28201Db3);
                    if (c57232hL != null) {
                        C57132hA c57132hA = this;
                        C57132hA.A02(fbUserSession2, c57132hA, enumC28201Db3, c57232hL.A01, c57232hL.A02, c57232hL.A00, C57132hA.A00(c57132hA).A04);
                    }
                }
            }, enumC28201Db);
        }
    }

    public static /* synthetic */ void A04(C57132hA c57132hA, EnumC28201Db enumC28201Db, int i, boolean z) {
        Future future;
        int i2;
        Set setA0G = AbstractC061004r.A0G(new String[]{"REFRESH", "ENTER_SURFACE"});
        if ((i & 4) != 0) {
            z = false;
        }
        if (setA0G.contains("ENTER_SURFACE")) {
            C2NS c2ns = (C2NS) c57132hA.A0C.getValue();
            C02M.A05("TaskDebouncer.cancelTask", -1784199386);
            try {
                synchronized (c2ns) {
                    c2ns.A00.remove(enumC28201Db);
                    ScheduledFuture scheduledFuture = (ScheduledFuture) c2ns.A01.remove(enumC28201Db);
                    if (scheduledFuture == null) {
                        i2 = -247231265;
                    } else {
                        scheduledFuture.cancel(z);
                        i2 = -251604488;
                    }
                }
                C02M.A00(i2);
            } catch (Throwable th) {
                C02M.A00(739028058);
                throw th;
            }
        }
        if (!setA0G.contains("REFRESH") || (future = (Future) c57132hA.A0A.getAndSet(null)) == null) {
            return;
        }
        future.cancel(z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0156  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) throws Throwable {
        int i;
        int i2;
        C2X3 c2x3;
        C35581gE c35581gE;
        EnumC28201Db enumC28201Db;
        ImmutableList immutableListBJN;
        FbUserSession fbUserSession;
        long jB39;
        C2X3 c2x32;
        long j;
        C35581gE c35581gE2;
        Parcelable.Creator creator;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -2099842703:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                    C02M.A05("SelectiveSyncThreadListHandler.onInboxPause", 2097783734);
                    try {
                        EnumC28201Db enumC28201DbA01 = A01(this);
                        if (this.A07.D7y(enumC28201DbA01)) {
                            i2 = 602995611;
                        } else {
                            A04(this, enumC28201DbA01, 2, true);
                            C4AO c4ao = (C4AO) this.A0B.getAndSet(null);
                            if (c4ao != null) {
                                c4ao.cancel();
                            }
                            C57222hK c57222hK = (C57222hK) AbstractC29061Hl.A06(this.A01, 67827);
                            C24750yX.A0G(enumC28201DbA01, 0);
                            C57232hL c57232hL = (C57232hL) c57222hK.A00.get(enumC28201DbA01);
                            if (c57232hL == null || (c2x3 = c57232hL.A01) == null) {
                                i2 = 236549775;
                            } else {
                                c2x3.A00(C0RG.A0C);
                                i2 = -1324460663;
                            }
                        }
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        i = -1972460804;
                        C02M.A00(i);
                        throw th;
                    }
                }
                throw C18P.A0c(str);
            case -1778790902:
                if (str.equals("com.facebook.xapp.messaging.events.common.data.RefreshCurrentData")) {
                    C02M.A05("SelectiveSyncThreadListHandler.onRefreshCurrentData", 723206117);
                    try {
                        EnumC28201Db enumC28201DbA012 = A01(this);
                        if (this.A07.D7y(enumC28201DbA012)) {
                            i2 = -1035861341;
                        } else {
                            A04(this, enumC28201DbA012, 6, false);
                            AtomicReference atomicReference = this.A0A;
                            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C273418w.A0D(this.A02);
                            long j2 = A00(this).A06;
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            C22408Al8 c22408Al8 = new C22408Al8(41, enumC28201DbA012, this);
                            C24750yX.A0G(scheduledExecutorService, 0);
                            ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new CallableC62292rz((Function0) c22408Al8, 0), j2, timeUnit);
                            C24750yX.A0C(scheduledFutureSchedule);
                            atomicReference.set(scheduledFutureSchedule);
                            i2 = 298201439;
                        }
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        i = -1220291273;
                        C02M.A00(i);
                        throw th;
                    }
                }
                throw C18P.A0c(str);
            case -1763913751:
                if (str.equals("com.facebook.xapp.messaging.events.common.data.OnDataChanged")) {
                    final OnDataChanged onDataChanged = (OnDataChanged) interfaceC872644c;
                    C24750yX.A0G(onDataChanged, 0);
                    C02M.A05("SelectiveSyncThreadListHandler.onInboxDataChanged", -1448602742);
                    try {
                        EnumC28201Db enumC28201DbA013 = A01(this);
                        InterfaceC873044k interfaceC873044k = this.A07;
                        if (interfaceC873044k.D7y(enumC28201DbA013)) {
                            i2 = -1045255012;
                        } else {
                            int iOrdinal = enumC28201DbA013.ordinal();
                            if (iOrdinal == 0) {
                                C1IT c1it = (C1IT) C273418w.A0D(this.A04);
                                C1I7 c1i7 = (C1I7) C273418w.A0D(this.A03);
                                c1i7.A03("SyncThreadsListActivity");
                                c1i7.A02("Background");
                                c1i7.A04 = enumC28201DbA013.toString();
                                c1i7.A01 = new Runnable() { // from class: X.3Xs
                                    public static final String __redex_internal_original_name = "SelectiveSyncThreadListHandler$onInboxDataChanged$$inlined$scheduleDataProcess$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C57132hA c57132hA = this.A00;
                                        InterfaceC873044k interfaceC873044k2 = c57132hA.A07;
                                        Object objA00 = onDataChanged.A00();
                                        if (objA00 instanceof C35581gE) {
                                            C35581gE c35581gE3 = (C35581gE) objA00;
                                            C24750yX.A0G(c35581gE3, 0);
                                            EnumC28201Db enumC28201Db2 = (EnumC28201Db) c35581gE3.A00.A01(EnumC28201Db.class);
                                            if (enumC28201Db2 == C57132hA.A01(c57132hA) && interfaceC873044k2.D8M(objA00)) {
                                                ImmutableList immutableListBJN2 = interfaceC873044k2.BJN(objA00);
                                                if (immutableListBJN2.isEmpty()) {
                                                    return;
                                                }
                                                FbUserSession fbUserSession2 = c57132hA.A01;
                                                C57222hK c57222hK2 = (C57222hK) AbstractC29061Hl.A06(fbUserSession2, 67827);
                                                C57232hL c57232hLA00 = c57222hK2.A00(enumC28201Db2);
                                                if (C24750yX.areEqual(c57232hLA00.A02, immutableListBJN2)) {
                                                    return;
                                                }
                                                Set setBIy = interfaceC873044k2.BIy(immutableListBJN2);
                                                Set set = c57232hLA00.A03;
                                                c57222hK2.A02(enumC28201Db2, immutableListBJN2, setBIy);
                                                if (C24750yX.areEqual(setBIy, set) || set.containsAll(setBIy)) {
                                                    return;
                                                }
                                                long jB392 = interfaceC873044k2.B39(immutableListBJN2);
                                                if (jB392 < c57232hLA00.A00) {
                                                    c57222hK2.A01(enumC28201Db2, jB392);
                                                    C57132hA.A04(c57132hA, enumC28201Db2, 6, false);
                                                    C57132hA.A02(fbUserSession2, c57132hA, enumC28201Db2, c57232hLA00.A01, immutableListBJN2, jB392, C57132hA.A00(c57132hA).A01);
                                                }
                                            }
                                        }
                                    }
                                };
                                c1it.A03(c1i7.A01(), "ReplaceExisting");
                            } else if (iOrdinal != 12) {
                                Object objA00 = onDataChanged.A00();
                                if ((objA00 instanceof C35581gE) && (c35581gE2 = (C35581gE) objA00) != null && (enumC28201Db = (EnumC28201Db) c35581gE2.A00.A01(EnumC28201Db.class)) == A01(this) && interfaceC873044k.D8M(c35581gE2)) {
                                    immutableListBJN = interfaceC873044k.BJN(c35581gE2);
                                    if (!immutableListBJN.isEmpty()) {
                                        fbUserSession = this.A01;
                                        C57222hK c57222hK2 = (C57222hK) AbstractC29061Hl.A06(fbUserSession, 67827);
                                        C57232hL c57232hLA00 = c57222hK2.A00(enumC28201Db);
                                        if (!C24750yX.areEqual(c57232hLA00.A02, immutableListBJN)) {
                                            Set setBIy = interfaceC873044k.BIy(immutableListBJN);
                                            Set set = c57232hLA00.A03;
                                            c57222hK2.A02(enumC28201Db, immutableListBJN, setBIy);
                                            if (!C24750yX.areEqual(setBIy, set) && !set.containsAll(setBIy)) {
                                                jB39 = interfaceC873044k.B39(immutableListBJN);
                                                if (jB39 < c57232hLA00.A00) {
                                                    c57222hK2.A01(enumC28201Db, jB39);
                                                    A04(this, enumC28201Db, 6, false);
                                                    c2x32 = c57232hLA00.A01;
                                                    j = A00(this).A01;
                                                    A02(fbUserSession, this, enumC28201Db, c2x32, immutableListBJN, jB39, j);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (A00(this).A0B) {
                                ((C48J) C273418w.A0D(this.A06)).execute(new Runnable() { // from class: X.3Xt
                                    public static final String __redex_internal_original_name = "SelectiveSyncThreadListHandler$onInboxDataChanged$$inlined$scheduleDataProcess$2";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C57132hA c57132hA = this.A00;
                                        InterfaceC873044k interfaceC873044k2 = c57132hA.A07;
                                        Object objA002 = onDataChanged.A00();
                                        if (objA002 instanceof C35581gE) {
                                            C35581gE c35581gE3 = (C35581gE) objA002;
                                            C24750yX.A0G(c35581gE3, 0);
                                            EnumC28201Db enumC28201Db2 = (EnumC28201Db) c35581gE3.A00.A01(EnumC28201Db.class);
                                            if (enumC28201Db2 == C57132hA.A01(c57132hA) && interfaceC873044k2.D8M(objA002)) {
                                                ImmutableList immutableListBJN2 = interfaceC873044k2.BJN(objA002);
                                                if (immutableListBJN2.isEmpty()) {
                                                    return;
                                                }
                                                FbUserSession fbUserSession2 = c57132hA.A01;
                                                C57222hK c57222hK3 = (C57222hK) AbstractC29061Hl.A06(fbUserSession2, 67827);
                                                C57232hL c57232hLA002 = c57222hK3.A00(enumC28201Db2);
                                                if (C24750yX.areEqual(c57232hLA002.A02, immutableListBJN2)) {
                                                    return;
                                                }
                                                Set setBIy2 = interfaceC873044k2.BIy(immutableListBJN2);
                                                Set set2 = c57232hLA002.A03;
                                                c57222hK3.A02(enumC28201Db2, immutableListBJN2, setBIy2);
                                                if (C24750yX.areEqual(setBIy2, set2) || set2.containsAll(setBIy2)) {
                                                    return;
                                                }
                                                long jB392 = interfaceC873044k2.B39(immutableListBJN2);
                                                if (jB392 < c57232hLA002.A00) {
                                                    c57222hK3.A01(enumC28201Db2, jB392);
                                                    C57132hA.A04(c57132hA, enumC28201Db2, 6, false);
                                                    C57132hA.A02(fbUserSession2, c57132hA, enumC28201Db2, c57232hLA002.A01, immutableListBJN2, jB392, C57132hA.A00(c57132hA).A01);
                                                }
                                            }
                                        }
                                    }
                                });
                            } else {
                                Object objA002 = onDataChanged.A00();
                                if ((objA002 instanceof C35581gE) && (c35581gE = (C35581gE) objA002) != null && (enumC28201Db = (EnumC28201Db) c35581gE.A00.A01(EnumC28201Db.class)) == A01(this) && interfaceC873044k.D8M(c35581gE)) {
                                    immutableListBJN = interfaceC873044k.BJN(c35581gE);
                                    if (!immutableListBJN.isEmpty()) {
                                        fbUserSession = this.A01;
                                        C57222hK c57222hK3 = (C57222hK) AbstractC29061Hl.A06(fbUserSession, 67827);
                                        C57232hL c57232hLA002 = c57222hK3.A00(enumC28201Db);
                                        if (!C24750yX.areEqual(c57232hLA002.A02, immutableListBJN)) {
                                            Set setBIy2 = interfaceC873044k.BIy(immutableListBJN);
                                            Set set2 = c57232hLA002.A03;
                                            c57222hK3.A02(enumC28201Db, immutableListBJN, setBIy2);
                                            if (!C24750yX.areEqual(setBIy2, set2) && !set2.containsAll(setBIy2)) {
                                                jB39 = interfaceC873044k.B39(immutableListBJN);
                                                if (jB39 < c57232hLA002.A00) {
                                                    c57222hK3.A01(enumC28201Db, jB39);
                                                    A04(this, enumC28201Db, 6, false);
                                                    c2x32 = c57232hLA002.A01;
                                                    j = A00(this).A01;
                                                    A02(fbUserSession, this, enumC28201Db, c2x32, immutableListBJN, jB39, j);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i2 = -1186357637;
                        }
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        i = -1517175825;
                        C02M.A00(i);
                        throw th;
                    }
                }
                throw C18P.A0c(str);
            case -1027586847:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                    OnCreate onCreate = (OnCreate) interfaceC872644c;
                    C24750yX.A0G(onCreate, 0);
                    C02M.A05("SelectiveSyncThreadListHandler.onCreate", 1226935570);
                    try {
                        this.A0G = true;
                        Bundle bundle = onCreate.A00;
                        if (bundle == null) {
                            i2 = 1038731890;
                        } else {
                            Object obj = SelectiveSyncThreadListHandler$SavedSyncStateData.class.getDeclaredField("CREATOR").get(null);
                            if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
                                String strA00 = AbstractC22351AkC.A00(292);
                                Map map = C08O.A03;
                                throw AbstractC10760Rg.A04(strA00, AbstractC069208n.A01(SelectiveSyncThreadListHandler$SavedSyncStateData.class));
                            }
                            SelectiveSyncThreadListHandler$SavedSyncStateData selectiveSyncThreadListHandler$SavedSyncStateData = (SelectiveSyncThreadListHandler$SavedSyncStateData) ((Parcelable) AbstractC08260Ek.A01(creator, bundle.getParcelable("Saved_Sync_State_Data_Key"), SelectiveSyncThreadListHandler$SavedSyncStateData.class));
                            if (selectiveSyncThreadListHandler$SavedSyncStateData == null) {
                                i2 = -763633712;
                            } else {
                                C57222hK c57222hK4 = (C57222hK) AbstractC29061Hl.A06(this.A01, 67827);
                                Map map2 = selectiveSyncThreadListHandler$SavedSyncStateData.A01;
                                C24750yX.A0G(map2, 0);
                                Iterator it = map2.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(it);
                                    Object key = entryA13.getKey();
                                    long jA07 = AnonymousClass001.A07(entryA13.getValue());
                                    ConcurrentHashMap concurrentHashMap = c57222hK4.A00;
                                    C2X3 c2x33 = new C2X3();
                                    long jA01 = C273418w.A01(c2x33.A02);
                                    if (c2x33.A00 <= jA07 && jA07 <= jA01) {
                                        synchronized (c2x33) {
                                            try {
                                                if (c2x33.A00 <= jA07) {
                                                    c2x33.A00 = jA07;
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                    }
                                    C17700kr c17700kr = C17700kr.A00;
                                    C18170lm c18170lm = C18170lm.A00;
                                    C24750yX.A0J(c17700kr, c18170lm);
                                    concurrentHashMap.putIfAbsent(key, C57232hL.A00(c2x33, c17700kr, c18170lm, Long.MAX_VALUE));
                                }
                                this.A0F = selectiveSyncThreadListHandler$SavedSyncStateData.A00;
                                i2 = 478146643;
                            }
                        }
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        i = 178981253;
                        C02M.A00(i);
                        throw th;
                    }
                }
                throw C18P.A0c(str);
            case -812952152:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                    C02M.A05("SelectiveSyncThreadListHandler.onInboxInvisible", 253991922);
                    try {
                        this.A09.set(false);
                        EnumC28201Db enumC28201DbA014 = A01(this);
                        if (this.A07.D7y(enumC28201DbA014)) {
                            i2 = 1565200316;
                        } else {
                            A04(this, enumC28201DbA014, 6, false);
                            i2 = 1259134956;
                        }
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        i = -438907752;
                        C02M.A00(i);
                        throw th;
                    }
                }
                throw C18P.A0c(str);
            case 826782254:
                if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterInit")) {
                    OnThreadTypeFilterInit onThreadTypeFilterInit = (OnThreadTypeFilterInit) interfaceC872644c;
                    C24750yX.A0G(onThreadTypeFilterInit, 0);
                    C02M.A05("SelectiveSyncThreadListHandler.onThreadTypeFilterInit", 1752525868);
                    try {
                        A03(this.A01, onThreadTypeFilterInit.A00, !this.A0G);
                        i2 = 1091945116;
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th7) {
                        th = th7;
                        i = -254013263;
                        C02M.A00(i);
                        throw th;
                    }
                }
                throw C18P.A0c(str);
            case 1557027058:
                if (str.equals("com.facebook.xapp.messaging.events.common.data.RequestLoadMoreData")) {
                    C02M.A05("SelectiveSyncThreadListHandler.onRequestLoadMoreData", 1141480898);
                    try {
                        i2 = 1479607181;
                        if (this.A07.D7y(A01(this))) {
                            i2 = -98473829;
                        }
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th8) {
                        th = th8;
                        i = -739129294;
                        C02M.A00(i);
                        throw th;
                    }
                }
                throw C18P.A0c(str);
            case 1942735149:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                    C02M.A05("SelectiveSyncThreadListHandler.onInboxVisible", -2024729141);
                    try {
                        this.A09.set(true);
                        FbUserSession fbUserSession2 = this.A01;
                        boolean z = true;
                        if (this.A0G && ((RealtimeSinceBootClock) this.A05.A00.get()).now() - this.A0F < A00(this).A07) {
                            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 67827);
                            if (this.A0F == Long.MIN_VALUE) {
                                C57222hK c57222hK5 = (C57222hK) c273418wA02.A00.get();
                                EnumC28201Db enumC28201DbA015 = A01(this);
                                C24750yX.A0G(enumC28201DbA015, 0);
                                if (((C57232hL) c57222hK5.A00.get(enumC28201DbA015)) == null || (AbstractC40711qG.A00(this.A00) != EnumC40731qI.A03 && !A00(this).A0A)) {
                                    z = false;
                                }
                            }
                            C02M.A00(i2);
                            return;
                        }
                        this.A0G = false;
                        this.A0F = Long.MIN_VALUE;
                        final EnumC28201Db enumC28201DbA016 = A01(this);
                        if (this.A07.D7y(enumC28201DbA016)) {
                            i2 = -2096960495;
                        } else if (z) {
                            ((C2NS) this.A0C.getValue()).A01(new Runnable() { // from class: X.3Xu
                                public static final String __redex_internal_original_name = "SelectiveSyncThreadListHandler$onInboxVisible$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C57132hA c57132hA = this.A00;
                                    FbUserSession fbUserSession3 = c57132hA.A01;
                                    C57222hK c57222hK6 = (C57222hK) AbstractC29061Hl.A06(fbUserSession3, 67827);
                                    EnumC28201Db enumC28201Db2 = enumC28201DbA016;
                                    C24750yX.A0G(enumC28201Db2, 0);
                                    C57232hL c57232hL2 = (C57232hL) c57222hK6.A00.get(enumC28201Db2);
                                    if (c57232hL2 != null) {
                                        C57132hA.A02(fbUserSession3, c57132hA, enumC28201Db2, c57232hL2.A01, c57232hL2.A02, c57232hL2.A00, C57132hA.A00(c57132hA).A08);
                                    }
                                }
                            }, enumC28201DbA016);
                            i2 = -391342165;
                        } else {
                            i2 = 334951282;
                        }
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th9) {
                        th = th9;
                        i = 1915619235;
                        C02M.A00(i);
                        throw th;
                    }
                }
                throw C18P.A0c(str);
            case 2118359254:
                if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterChanged")) {
                    OnThreadTypeFilterChanged onThreadTypeFilterChanged = (OnThreadTypeFilterChanged) interfaceC872644c;
                    C24750yX.A0G(onThreadTypeFilterChanged, 0);
                    C02M.A05("SelectiveSyncThreadListHandler.onThreadTypeFilterChanged", -1381447057);
                    try {
                        A03(this.A01, onThreadTypeFilterChanged.A00, true);
                        i2 = 1400814535;
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th10) {
                        th = th10;
                        i = 2144113742;
                        C02M.A00(i);
                        throw th;
                    }
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
    }
}
