package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.21S */
/* loaded from: classes2.dex */
public final class C21S {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final AtomicBoolean A06;
    public final AtomicBoolean A07;

    public C21S(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 131122);
        this.A02 = C273318u.A00(68720);
        this.A05 = C273518x.A00(16604);
        this.A01 = C273518x.A00(67031);
        this.A07 = new AtomicBoolean(false);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68017);
        this.A06 = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Context context, ThreadKey threadKey, boolean z) throws Throwable {
        C95934eS c95934eS;
        int i;
        int i2;
        C24750yX.A0G(context, 0);
        if (z) {
            ArrayList arrayList = new ArrayList();
            Set<ThreadKey> set = ((C120105lO) this.A03.A00.get()).A01;
            synchronized (set) {
            }
            for (ThreadKey threadKey2 : set) {
                this.A02.A00.get();
                arrayList.add(new C120125lQ(context, threadKey2));
            }
            if (arrayList.isEmpty()) {
                c95934eS = (C95934eS) this.A04.A00.get();
                C02M.A05("PreloadManager.cancelAllPendingPrefetches", -1045175567);
                synchronized (c95934eS.A0C) {
                }
            } else {
                C95934eS c95934eS2 = (C95934eS) this.A04.A00.get();
                C02M.A05("PreloadManager.releasePreloadables", -835616199);
                try {
                    if (arrayList.isEmpty()) {
                        i2 = 607646909;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            AbstractC152327Ap abstractC152327Ap = (AbstractC152327Ap) it.next();
                            arrayList2.add(abstractC152327Ap.A00(c95934eS2.A03, c95934eS2.A05));
                            synchronized (c95934eS2.A0D) {
                                C95934eS.A04(c95934eS2, abstractC152327Ap, "FINISHED");
                                c95934eS2.A0I.remove(abstractC152327Ap);
                            }
                            synchronized (c95934eS2.A0C) {
                                if (c95934eS2.A00 == abstractC152327Ap) {
                                    c95934eS2.A00 = null;
                                }
                                c95934eS2.A0G.remove(abstractC152327Ap);
                                c95934eS2.A0F.remove(abstractC152327Ap);
                            }
                        }
                        ((C120405lw) c95934eS2.A0A.A00.get()).A01(arrayList2);
                        i2 = -1033964242;
                    }
                    C02M.A00(i2);
                    c95934eS = (C95934eS) this.A04.A00.get();
                    C02M.A05("PreloadManager.cancelAllPendingPrefetches", -1045175567);
                    try {
                        synchronized (c95934eS.A0C) {
                            try {
                                c95934eS.A00 = null;
                                c95934eS.A0G.clear();
                                c95934eS.A0F.clear();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        Deque deque = c95934eS.A0E;
                        synchronized (deque) {
                            while (!deque.isEmpty()) {
                                try {
                                    Object objPoll = deque.poll();
                                    C24750yX.A0C(objPoll);
                                    Future future = (Future) ((WeakReference) objPoll).get();
                                    if (future != null) {
                                        future.cancel(false);
                                    }
                                } finally {
                                }
                            }
                        }
                        C02M.A00(-1364172338);
                        C120105lO c120105lO = (C120105lO) this.A03.A00.get();
                        Set set2 = c120105lO.A01;
                        synchronized (set2) {
                            if (!set2.isEmpty()) {
                                Iterator it2 = set2.iterator();
                                while (it2.hasNext()) {
                                    ThreadKey threadKey3 = (ThreadKey) it2.next();
                                    if (!C24750yX.areEqual(threadKey3, threadKey)) {
                                        AbstractC84203vl.A08(C120185lX.A00.A01(context, C1CL.A02(c120105lO.A00), threadKey3));
                                        it2.remove();
                                    }
                                }
                            }
                        }
                        AtomicBoolean atomicBoolean = this.A06;
                        if (!atomicBoolean.get()) {
                            atomicBoolean.set(true);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        i = 1714550047;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i = -914697455;
                }
            }
        }
        C02M.A00(i);
        throw th;
    }

    public void A01(Context context, ImmutableList immutableList) {
        boolean zContains;
        C120125lQ c120125lQ;
        C95934eS c95934eS;
        int i;
        boolean zA0Q = C24750yX.A0Q(0, context, immutableList);
        if (immutableList.isEmpty()) {
            return;
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ThreadKey threadKey = (ThreadKey) c4ggA0e.next();
            C24750yX.A0F(threadKey);
            C0M4 c0m4 = this.A03.A00;
            C120105lO c120105lO = (C120105lO) c0m4.get();
            C24750yX.A0G(threadKey, zA0Q ? 1 : 0);
            Set set = c120105lO.A01;
            synchronized (set) {
                zContains = set.contains(threadKey);
            }
            try {
                if (zContains) {
                    if (!C84233vo.A05.A0B(C120185lX.A00.A01(context, C1CL.A02(this.A00), threadKey))) {
                        Set set2 = ((C120105lO) c0m4.get()).A01;
                        synchronized (set2) {
                            set2.remove(threadKey);
                        }
                    } else {
                        continue;
                    }
                }
                synchronized (c95934eS.A0D) {
                    try {
                        if (c95934eS.A0I.containsKey(c120125lQ)) {
                            i = -941869176;
                        } else {
                            C95934eS.A04(c95934eS, c120125lQ, "REGISTERED");
                            boolean z = c95934eS.A02;
                            C0M4 c0m42 = c95934eS.A09.A00;
                            ((C29551Jw) c0m42.get()).A01(c120125lQ);
                            C29551Jw c29551Jw = (C29551Jw) c0m42.get();
                            C120175lW c120175lW = new C120175lW(c95934eS);
                            synchronized (c29551Jw) {
                                try {
                                    c29551Jw.A00 = c120175lW;
                                } finally {
                                }
                            }
                            C29551Jw c29551Jw2 = (C29551Jw) c0m42.get();
                            synchronized (c29551Jw2) {
                                try {
                                    HashMap map = c29551Jw2.A01;
                                    if (map != null) {
                                        int[] iArr = new int[map.size()];
                                        HashMap map2 = c29551Jw2.A01;
                                        C24750yX.A0F(map2);
                                        Iterator itA0t = C18O.A0t(map2);
                                        int i2 = 0;
                                        while (itA0t.hasNext()) {
                                            iArr[i2] = AnonymousClass001.A01(C18N.A0o(itA0t));
                                            i2++;
                                        }
                                        c29551Jw2.A02 = iArr;
                                        QuickPerformanceLogger quickPerformanceLogger = c29551Jw2.A05;
                                        if (quickPerformanceLogger != null) {
                                            quickPerformanceLogger.updateListenerMarkers();
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (z) {
                                C273418w.A0G(c95934eS.A0A);
                                C95934eS.A03(c95934eS, c120125lQ, "REGISTERED");
                                C95934eS.A01(c95934eS);
                            } else {
                                c120125lQ.A00(c95934eS.A03, c95934eS.A05);
                            }
                            i = 643789405;
                        }
                    } finally {
                    }
                }
                C02M.A00(i);
                Set set3 = ((C120105lO) c0m4.get()).A01;
                synchronized (set3) {
                    set3.add(threadKey);
                }
            } catch (Throwable th2) {
                C02M.A00(-151358872);
                throw th2;
            }
            C273418w.A0G(this.A02);
            c120125lQ = new C120125lQ(context, threadKey);
            c95934eS = (C95934eS) C273418w.A0D(this.A04);
            C02M.A05("PreloadManager.onEntrypointVisible", 382366228);
        }
        this.A07.compareAndSet(false, zA0Q);
    }
}
