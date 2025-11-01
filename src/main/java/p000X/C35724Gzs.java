package p000X;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadUpdate;
import com.facebook.messaging.service.model.FetchMessageParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.sync.connection.MessagesSyncLoggedInUserFetcher;
import com.facebook.messaging.sync.delta.PrefetchedSyncData;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gzs */
/* loaded from: classes7.dex */
public final class C35724Gzs implements HOQ {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public GQd A06;
    public C101144ns A07;
    public C101054ni A08;
    public C35726Gzu A09;
    public G7E A0A;

    /* JADX WARN: Removed duplicated region for block: B:161:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0207 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(AbstractC35722Gzq abstractC35722Gzq, C32394FEw c32394FEw, ImmutableSet immutableSet, Map map, Set set, boolean z, boolean z2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        F6O f6o;
        HQI hqiA0L;
        C4GG it = immutableSet.iterator();
        while (it.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(it);
            if (!map.containsKey(threadKeyA0m) && !set.contains(threadKeyA0m)) {
                ThreadCriteria threadCriteriaA00 = ThreadCriteria.A02.A00(threadKeyA0m);
                ThreadSummary threadSummaryA04 = this.A06.A04(threadCriteriaA00);
                if (threadSummaryA04 == null) {
                    ((C101084nm) this.A03.get()).A0B(threadKeyA0m, "ensureThreadSummaryInCache", null);
                    H97 h97Ben = ((InterfaceC36387HQm) this.A04.get()).Ben(null);
                    try {
                        C101054ni c101054ni = this.A08;
                        if (threadCriteriaA00.A00() == null) {
                            throw AnonymousClass001.A0L("No threadkey specified.");
                        }
                        FetchThreadResult fetchThreadResultA0G = c101054ni.A0G(threadCriteriaA00.A00(), 20);
                        if (fetchThreadResultA0G.A02.A08) {
                            threadSummaryA04 = fetchThreadResultA0G.A05;
                            if (EnumC28011By.A02.contains(threadSummaryA04.A0c)) {
                                this.A07.A0A(fetchThreadResultA0G, 20, false);
                                h97Ben.close();
                                if (threadSummaryA04.A0c != EnumC28011By.A09) {
                                    set.add(threadKeyA0m);
                                } else {
                                    map.put(threadKeyA0m, threadSummaryA04);
                                    z2 = false;
                                }
                            }
                        }
                        h97Ben.close();
                        if (z) {
                            if (abstractC35722Gzq instanceof F6O) {
                                f6o = (F6O) abstractC35722Gzq;
                                hqiA0L = new C35502GtR(f6o.A00, (H30) C32394FEw.A00(c32394FEw, 32));
                            } else if (abstractC35722Gzq instanceof F5Z) {
                                f6o = (F6O) ((F5Z) abstractC35722Gzq).A01.get();
                                hqiA0L = AbstractC35722Gzq.A0L(null);
                            }
                            if (!hqiA0L.B16().toString().equals(((User) AbstractC93744aC.A0b(69404)).A17)) {
                                HR9 hr9AzY = hqiA0L.B1m().AzY();
                                ArrayList arrayListA0u = AnonymousClass001.A0u(2);
                                ArrayList arrayListA0u2 = AnonymousClass001.A0u(2);
                                User userA00 = ((C8NI) f6o.A05.get()).A00(UserKey.A00(hr9AzY.AXa()));
                                if (userA00 != null) {
                                    if (userA00.A0R == 0) {
                                        C1CP c1cpA0j = ECH.A0j(userA00);
                                        long j = threadKeyA0m.A04;
                                        c1cpA0j.A0K = j;
                                        userA00 = ECF.A11(c1cpA0j);
                                        C101024nf c101024nf = (C101024nf) f6o.A02.get();
                                        UserKey userKey = userA00.A0n;
                                        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c101024nf.A01);
                                        try {
                                            try {
                                                AbstractC058503g.A01(sQLiteDatabaseA0F, 1039485692);
                                                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                                                AbstractC93744aC.A15(contentValuesA0A, "montage_thread_fbid", j);
                                                sQLiteDatabaseA0F.update("thread_users", contentValuesA0A, "user_key=?", new String[]{userKey.toString()});
                                                sQLiteDatabaseA0F.setTransactionSuccessful();
                                            } catch (SQLException e) {
                                                C18960nH.A05(C101024nf.class, "SQLException", e);
                                                throw e;
                                            } catch (IllegalStateException e2) {
                                                C18O.A0D().softReport("threads db closed", e2);
                                            }
                                            C101024nf.A00(sQLiteDatabaseA0F);
                                            ((C48332Ba) f6o.A0B.get()).A04(ImmutableList.m411of((Object) userA00), true);
                                        } catch (Throwable th) {
                                            C101024nf.A00(sQLiteDatabaseA0F);
                                            throw th;
                                        }
                                    }
                                    C2ME c2me = new C2ME();
                                    C79113lz c79113lzA0l = ECF.A0l();
                                    c79113lzA0l.A0A = userA00.A0n;
                                    c79113lzA0l.A0E = AbstractC22353AkE.A0z(userA00);
                                    c79113lzA0l.A0D = null;
                                    c79113lzA0l.A08 = userA00.A0X;
                                    arrayListA0u.add(ECI.A0Q(c79113lzA0l, c2me));
                                    User user = (User) AbstractC93744aC.A0b(69404);
                                    C2ME c2me2 = new C2ME();
                                    C79113lz c79113lzA0l2 = ECF.A0l();
                                    c79113lzA0l2.A0A = user.A0n;
                                    c79113lzA0l2.A0E = AbstractC22353AkE.A0z(user);
                                    c79113lzA0l2.A0D = null;
                                    c79113lzA0l2.A08 = user.A0X;
                                    arrayListA0u.add(ECI.A0Q(c79113lzA0l2, c2me2));
                                    arrayListA0u2.add(userA00);
                                    arrayListA0u2.add(user);
                                    C2MQ c2mqA0U = ECG.A0U(threadKeyA0m);
                                    c2mqA0U.A0c = EnumC28011By.A0Q;
                                    c2mqA0U.A0C = 0L;
                                    c2mqA0U.A05 = 1L;
                                    c2mqA0U.A0O = 1L;
                                    c2mqA0U.A29 = false;
                                    c2mqA0U.A01(C2MO.A06);
                                    c2mqA0U.A2W = true;
                                    c2mqA0U.A2O = true;
                                    c2mqA0U.A0D(ImmutableList.copyOf((Collection) arrayListA0u));
                                    c2mqA0U.A0N = hr9AzY.BJj().longValue();
                                    threadSummaryA04 = ECF.A0q(c2mqA0U);
                                    ThreadUpdate threadUpdate = new ThreadUpdate(MessagesCollection.A02(threadSummaryA04.A0i), threadSummaryA04, ImmutableList.copyOf((Collection) arrayListA0u2), null, null, System.currentTimeMillis());
                                    ECJ.A0H(f6o.A03).A0W(ImmutableList.m411of((Object) threadUpdate));
                                    f6o.A0C.A07(threadUpdate, 0, false, false);
                                    if (threadSummaryA04 != null) {
                                        map.put(threadKeyA0m, threadSummaryA04);
                                        z2 = false;
                                    }
                                }
                            }
                        }
                        set.add(threadKeyA0m);
                    } catch (Throwable th2) {
                        try {
                            h97Ben.close();
                            throw th2;
                        } catch (Throwable th3) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                            throw th2;
                        }
                    }
                } else if (threadSummaryA04.A0c != EnumC28011By.A09) {
                }
            }
        }
        if (z2) {
            A01(c32394FEw);
        }
    }

    private void A01(C32394FEw c32394FEw) {
        C35291fi c35291fi = (C35291fi) this.A05.get();
        if (EPi.A00 == null) {
            synchronized (EPi.class) {
                if (EPi.A00 == null) {
                    EPi.A00 = new EPi(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(EPi.A00, "delta_thread_fetch");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("DELTA_TYPE", this.A0A.A00(c32394FEw));
            abstractC62122riA0G.A03();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x00db  */
    @Override // p000X.HOQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object ARj(List list) throws Exception {
        int size = list.size();
        HashMap map = new HashMap(size);
        LinkedHashSet linkedHashSet = new LinkedHashSet(size);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(size);
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            C34199GCc c34199GCc = (C34199GCc) it.next();
            C35726Gzu c35726Gzu = this.A09;
            Object obj = c34199GCc.A02;
            C32394FEw c32394FEw = (C32394FEw) obj;
            AbstractC35722Gzq abstractC35722GzqAqx = c35726Gzu.Aqx(c32394FEw);
            boolean z2 = abstractC35722GzqAqx instanceof F5X;
            if (z2) {
                Long l = ((H3E) C32394FEw.A00((C32394FEw) obj, 18)).threadKey.otherUserFbId;
                String str = ((F5X) abstractC35722GzqAqx).A08;
                if (str != null && l != null && l.equals(C18O.A0c(str))) {
                    z = true;
                }
            }
            ImmutableSet immutableSetA0b = abstractC35722GzqAqx.A0b(obj);
            if (abstractC35722GzqAqx.A0f(obj)) {
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                if (z2) {
                    F5X f5x = (F5X) abstractC35722GzqAqx;
                    H3E h3e = (H3E) C32394FEw.A00(c32394FEw, 18);
                    ImmutableMap immutableMapM424of = h3e.messageId != null ? ImmutableMap.m424of((Object) f5x.A07.A01(h3e.threadKey), (Object) h3e.messageId) : RegularImmutableMap.A03;
                    C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMapM424of);
                    while (c4ggA0S.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
                        String strA0i = AnonymousClass001.A0i(entryA13);
                        ThreadKey threadKey = (ThreadKey) entryA13.getKey();
                        FetchMessageParams fetchMessageParams = new FetchMessageParams();
                        fetchMessageParams.A01 = strA0i;
                        fetchMessageParams.A00 = threadKey;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        linkedHashSetA1B.add(fetchMessageParams);
                    }
                    linkedHashSet2.addAll(linkedHashSetA1B);
                    Iterator it2 = linkedHashSetA1B.iterator();
                    while (it2.hasNext()) {
                        A00(abstractC35722GzqAqx, c32394FEw, new SingletonImmutableSet(((FetchMessageParams) it2.next()).A00), map, linkedHashSet, false, false);
                    }
                    A01(c32394FEw);
                    linkedHashSet.addAll(immutableSetA0b);
                }
            } else {
                A00(abstractC35722GzqAqx, c32394FEw, immutableSetA0b, map, linkedHashSet, true, true);
            }
        }
        Iterator it3 = linkedHashSet2.iterator();
        while (it3.hasNext()) {
            if (linkedHashSet.contains(((FetchMessageParams) it3.next()).A00)) {
                it3.remove();
            }
        }
        ImmutableSet immutableSet = RegularImmutableSet.A05;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        if (!linkedHashSet.isEmpty() || !linkedHashSet2.isEmpty()) {
            long j = ((C34199GCc) list.get(list.size() - 1)).A00;
            ((C101084nm) this.A03.get()).A07(-1L, j, "ensureDataForDeltas");
            C34680GdY c34680GdY = (C34680GdY) this.A02.get();
            C32985Fgi c32985FgiA00 = ((C5R7) c34680GdY.A0B.get()).A00(new H04(c34680GdY, linkedHashSet, linkedHashSet2, j), 60000L, 1000L);
            C28301Dr c28301DrA0N = AbstractC93734aB.A0N(new C1Dq((C4DX) c34680GdY.A0L.get()), new EG5(c32985FgiA00, c34680GdY, 5), C18M.A00(167));
            c28301DrA0N.Cm1();
            try {
                FY9 fy9 = (FY9) c32985FgiA00.A00();
                c28301DrA0N.DGl();
                AnonymousClass066.A00(fy9);
                Exception exc = fy9.A02;
                if (exc != null) {
                    throw exc;
                }
                ImmutableMap immutableMap = fy9.A00;
                map.putAll(immutableMap);
                immutableListM410of = immutableMap.keySet().asList();
                immutableSet = fy9.A01;
            } catch (Throwable th) {
                c28301DrA0N.DGl();
                throw th;
            }
        }
        if (z) {
            MessagesSyncLoggedInUserFetcher.A00((MessagesSyncLoggedInUserFetcher) this.A01.get(), false);
        }
        Parcelable.Creator creator = PrefetchedSyncData.CREATOR;
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) map);
        PrefetchedSyncData prefetchedSyncData = new PrefetchedSyncData();
        prefetchedSyncData.A01 = immutableMapCopyOf;
        prefetchedSyncData.A00 = immutableListM410of;
        prefetchedSyncData.A02 = immutableSet;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return prefetchedSyncData;
    }
}
