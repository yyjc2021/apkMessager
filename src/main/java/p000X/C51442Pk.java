package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2Pk */
/* loaded from: classes2.dex */
public final class C51442Pk implements AnonymousClass443 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ConcurrentMap A05;
    public final ConcurrentMap A06;
    public final ConcurrentMap A07;
    public final AtomicBoolean A08;
    public final C2Pl A09;
    public final ConcurrentMap A0A;

    public C51442Pk(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = C273518x.A00(16437);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 65741);
        this.A04 = C273518x.A00(98436);
        this.A09 = (C2Pl) C272118f.A01(98439);
        C31701Wa c31701Wa = new C31701Wa();
        TimeUnit timeUnit = TimeUnit.DAYS;
        c31701Wa.A04(1L, timeUnit);
        this.A07 = c31701Wa.A02().localCache;
        C31701Wa c31701Wa2 = new C31701Wa();
        c31701Wa2.A04(1L, timeUnit);
        this.A05 = c31701Wa2.A02().localCache;
        C31701Wa c31701Wa3 = new C31701Wa();
        c31701Wa3.A04(1L, timeUnit);
        this.A06 = c31701Wa3.A02().localCache;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65742);
        this.A08 = new AtomicBoolean(false);
        C31701Wa c31701Wa4 = new C31701Wa();
        c31701Wa4.A04(1L, TimeUnit.MINUTES);
        this.A0A = c31701Wa4.A02().localCache;
    }

    public static final ImmutableMap A00(C51442Pk c51442Pk, ImmutableList immutableList) {
        int iA00 = C03S.A00(AnonymousClass177.A1Q(immutableList, 10));
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(next, c51442Pk.A06.get(next));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Optional optional = (Optional) entry.getValue();
            if (optional != null && optional.isPresent()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(C03S.A00(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            if (value == null) {
                throw C18N.A0j();
            }
            linkedHashMap3.put(key, ((Optional) value).get());
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMap3);
        C24750yX.A0C(immutableMapCopyOf);
        return immutableMapCopyOf;
    }

    private final C2AH A01(String str, Executor executor) {
        return C2AA.A02(new C62552sP((Function1) new C62012rV(str, this, 0), 7), ((AnonymousClass443) this.A02.A00.get()).BeC(str), executor);
    }

    public MontageBucketInfo A02(String str) {
        Object objOrNull;
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378183852052191204L);
        ConcurrentMap concurrentMap = this.A05;
        if (zAc4) {
            boolean zContainsKey = concurrentMap.containsKey(str);
            Optional optional = (Optional) concurrentMap.get(str);
            if (!zContainsKey) {
                AtomicBoolean atomicBoolean = this.A08;
                if (!atomicBoolean.compareAndSet(false, true)) {
                    return null;
                }
                A01(str, C273418w.A0E(this.A03));
                if (((C36251hR) C273418w.A0D(this.A04)).A00()) {
                    return null;
                }
                atomicBoolean.set(false);
                return null;
            }
            if (optional == null) {
                return null;
            }
            objOrNull = optional.orNull();
        } else {
            Optional optional2 = (Optional) concurrentMap.get(str);
            AtomicBoolean atomicBoolean2 = this.A08;
            if (atomicBoolean2.compareAndSet(false, true)) {
                A01(str, (Executor) this.A03.A00.get());
                if (!((C36251hR) this.A04.A00.get()).A00()) {
                    atomicBoolean2.set(false);
                }
            }
            if (optional2 == null) {
                return null;
            }
            objOrNull = optional2.orNull();
        }
        return (MontageBucketInfo) objOrNull;
    }

    public Optional A03(long j) {
        Optional optional = (Optional) this.A06.get(Long.valueOf(j));
        if (optional != null) {
            return optional;
        }
        ((ExecutorService) this.A03.A00.get()).submit(new Runnable() { // from class: X.2Pm
            public static final String __redex_internal_original_name = "ReadThroughCachedMsysStoriesDataAccess$loadMontageBucketPreviewByUserIdOptimistically$1";
            public final /* synthetic */ long A00;

            public RunnableC51452Pm(long j2) {
                j = j2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C51442Pk c51442Pk = this.A01;
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) Long.valueOf(j));
                C24750yX.A0C(immutableListM411of);
                c51442Pk.BeD(immutableListM411of);
            }
        });
        Absent absent = Absent.INSTANCE;
        C24750yX.A0C(absent);
        return absent;
    }

    public ImmutableList A04(ImmutableSet immutableSet) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C1F6 c1f6 = new C1F6();
        C4GG c4ggA0e = C18N.A0e(immutableSet);
        while (c4ggA0e.hasNext()) {
            Object next = c4ggA0e.next();
            Optional optional = (Optional) this.A07.get(next);
            if (optional == null) {
                c1f6.A08(next);
            } else if (optional.isPresent()) {
                builder.add(optional.get());
            }
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        if (!immutableSetBuild.isEmpty()) {
            ((AnonymousClass443) C273418w.A0D(this.A02)).BeF(immutableSetBuild, C273418w.A0E(this.A03), new C22660ApM(12, immutableSetBuild, this));
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.AnonymousClass443
    public ListenableFuture BeC(String str) {
        C24750yX.A0G(str, 0);
        Optional optional = (Optional) this.A05.get(str);
        if (optional == null) {
            return A01(str, C26G.A01);
        }
        ListenableFuture listenableFutureA09 = C1E6.A09(optional.orNull());
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }

    @Override // p000X.AnonymousClass443
    public ListenableFuture BeD(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!this.A06.containsKey(next)) {
                arrayList.add(next);
            }
        }
        List listA0m = AbstractC12100Xa.A0m(arrayList);
        if (listA0m.isEmpty()) {
            SettableFuture settableFuture = new SettableFuture();
            settableFuture.set(A00(this, immutableList));
            return settableFuture;
        }
        C56372fU c56372fU = (C56372fU) this.A01.A00.get();
        C03G c03g = new C03G();
        Map map = c56372fU.A03;
        synchronized (map) {
            Iterator it2 = listA0m.iterator();
            while (it2.hasNext()) {
                Long lValueOf = Long.valueOf(((Number) it2.next()).longValue());
                if (!map.containsKey(lValueOf)) {
                    map.put(lValueOf, new SettableFuture());
                }
            }
            c03g.element = C56372fU.A00(c56372fU, listA0m);
        }
        return C2AA.A02(new C62552sP((Function1) new C61932rN(1, listA0m, this, immutableList), 7), C1E6.A04(((Map) c03g.element).values()).A01(new CallableC62292rz(c03g, 2), (Executor) c56372fU.A02.A00.get()), (Executor) this.A03.A00.get());
    }

    @Override // p000X.AnonymousClass443
    public ImmutableList BeE(long j) {
        ConcurrentMap concurrentMap = this.A07;
        Long lValueOf = Long.valueOf(j);
        Optional optional = (Optional) concurrentMap.get(lValueOf);
        if (optional != null) {
            ImmutableList immutableListM411of = optional.isPresent() ? ImmutableList.m411of(optional.get()) : ImmutableList.m410of();
            C24750yX.A0C(immutableListM411of);
            return immutableListM411of;
        }
        ImmutableList immutableListBeE = ((AnonymousClass443) C273418w.A0D(this.A02)).BeE(j);
        concurrentMap.put(lValueOf, immutableListBeE.isEmpty() ? Absent.INSTANCE : Optional.m407of(C18N.A0p(immutableListBeE)));
        return immutableListBeE;
    }

    @Override // p000X.AnonymousClass443
    public void BeF(ImmutableSet immutableSet, Executor executor, final Function1 function1) {
        C24750yX.A0G(immutableSet, 0);
        C24750yX.A0G(executor, 2);
        final ImmutableList.Builder builder = ImmutableList.builder();
        C1F6 c1f6 = new C1F6();
        C4GG it = immutableSet.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Object next = it.next();
            Optional optional = (Optional) this.A07.get(next);
            if (optional == null) {
                c1f6.A08(next);
            } else if (optional.isPresent()) {
                builder.add(optional.get());
            }
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        if (immutableSetBuild.isEmpty()) {
            executor.execute(new Runnable() { // from class: X.569
                public static final String __redex_internal_original_name = "ReadThroughCachedMsysStoriesDataAccess$loadMontageCardsByStoryIds$1";

                @Override // java.lang.Runnable
                public final void run() {
                    Function1 function12 = function1;
                    ImmutableList immutableListBuild = builder.build();
                    C24750yX.A0C(immutableListBuild);
                    function12.invoke(immutableListBuild);
                }
            });
        } else {
            ((AnonymousClass443) this.A02.A00.get()).BeF(immutableSetBuild, executor, new C61972rR(0, builder, this, immutableSetBuild, function1));
        }
    }
}
