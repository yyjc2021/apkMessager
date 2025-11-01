package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.InboxLoaderResultCreationSuccess;
import com.facebook.messaging.inbox.loader.event.OnInboxLoaderResultCreateEnd;
import com.facebook.messaging.inbox.loader.event.OnInboxLoaderResultCreateStart;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1gA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35541gA extends LiveData implements CallerContextable {
    public static final String __redex_internal_original_name = "InboxLoaderCoordinator";
    public C4EB A00;
    public C35651gL A01;
    public List A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final Context A06;
    public final FbUserSession A07;
    public final AbstractC90674Kz A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C35561gC A0H;
    public final InterfaceC875945w A0I;
    public final List A0J;
    public volatile boolean A0K;

    public C35541gA(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC875945w interfaceC875945w, List list) {
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A08 = abstractC90674Kz;
        this.A0J = list;
        this.A0I = interfaceC875945w;
        C273418w c273418wA00 = C273318u.A00(67137);
        this.A0F = c273418wA00;
        this.A0B = C273318u.A00(67135);
        this.A0D = C273318u.A00(67136);
        this.A0G = C273518x.A00(16421);
        this.A0A = C273318u.A00(16428);
        this.A0C = C273318u.A00(16964);
        this.A09 = C273518x.A00(16424);
        this.A0E = C273518x.A00(67424);
        c273418wA00.A00.get();
        this.A0H = new C35561gC(fbUserSession, list);
        this.A03 = true;
        List<EnumC35341fo> list2 = this.A0J;
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list2, 10));
        for (EnumC35341fo enumC35341fo : list2) {
            this.A0B.A00.get();
            arrayList.add(new C35621gI(this.A06, this.A07, this.A08, new C35611gH(this), enumC35341fo));
        }
        this.A02 = arrayList;
        C35331fn c35331fn = (C35331fn) AbstractC29061Hl.A06(this.A07, 69567);
        this.A0D.A00.get();
        List list3 = this.A02;
        if (list3 == null) {
            C24750yX.A0O("itemSupplierPluginFactories");
            throw C0RU.createAndThrow();
        }
        HashSet hashSet = new HashSet();
        EnumC28201Db enumC28201Db = c35331fn.A00;
        if (!hashSet.contains("threadTypeFilter")) {
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet = hashSet2;
            hashSet2.add("threadTypeFilter");
        }
        this.A01 = new C35651gL(new C35641gK(null, enumC28201Db, null, null, null, null, hashSet, false), list3);
    }

    public static final void A00(final C35541gA c35541gA, final String str, final String str2) {
        Executor executor;
        Executor executor2;
        final boolean z = false;
        if (c35541gA.A03) {
            C35651gL c35651gL = c35541gA.A01;
            if (c35651gL == null) {
                C24750yX.A0O("itemSupplierPluginLifecycle");
                throw C0RU.createAndThrow();
            }
            if (c35651gL.A03 && ((C1CI) c35541gA.A09.A00.get()).A0A() && !c35541gA.A05) {
                z = true;
            }
            c35541gA.A03 = z;
        }
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322512652487714L);
        if (z) {
            executor2 = C1E5.A01;
            executor = executor2;
        } else {
            executor = (Executor) (zAc4 ? c35541gA.A0C : c35541gA.A0A).A00.get();
            executor2 = (Executor) c35541gA.A0G.A00.get();
        }
        c35541gA.A0I.Cjl(OnInboxLoaderResultCreateStart.A00);
        final C03G c03g = new C03G();
        HeterogeneousMap heterogeneousMap = HeterogeneousMap.A02;
        c03g.element = heterogeneousMap;
        if (c35541gA.A04) {
            C35821gg c35821ggA01 = C35811gf.A01(heterogeneousMap);
            c35821ggA01.A01(C2QT.A01, C2QT.A00);
            c03g.element = c35821ggA01.A00();
        }
        C1E6.A0E(new C4LW() { // from class: X.29O
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                C18960nH.A0J(C35541gA.__redex_internal_original_name, "onFailure", th);
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                C35581gE c35581gE = (C35581gE) obj;
                C35541gA c35541gA2 = this.A00;
                if (c35581gE == null) {
                    throw C18N.A0j();
                }
                c35541gA2.A05 = c35581gE.A01();
                c35541gA2.setValue(c35581gE);
                InterfaceC875945w interfaceC875945w = c35541gA2.A0I;
                String str3 = str2;
                interfaceC875945w.Cjl(new OnInboxLoaderResultCreateEnd(str3));
                String str4 = (String) c35581gE.A00.A02("data_instance_key", null);
                if (str4 != null) {
                    C1ON.A00().Cjl(new InboxLoaderResultCreationSuccess(str, str3, str4));
                }
            }
        }, C1E6.A0A(new C4AA() { // from class: X.28V
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0098  */
            @Override // p000X.C4AA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final ListenableFuture ADF() {
                int i;
                C35581gE c35581gE;
                C35581gE c35581gE2;
                int i2;
                C35541gA c35541gA2 = this.A00;
                C35561gC c35561gC = c35541gA2.A0H;
                String str3 = str;
                C35651gL c35651gL2 = c35541gA2.A01;
                if (c35651gL2 == null) {
                    C24750yX.A0O("itemSupplierPluginLifecycle");
                    throw C0RU.createAndThrow();
                }
                List list = c35651gL2.A01;
                boolean z2 = z;
                HeterogeneousMap heterogeneousMap2 = (HeterogeneousMap) c03g.element;
                C24750yX.A0G(list, 1);
                C24750yX.A0G(heterogeneousMap2, 3);
                C02M.A05("InboxLoaderResultFactory.createResult", 172006168);
                try {
                    try {
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String[] strArrB1f = ((C35681gO) it.next()).A00.A00.B1f();
                                C24750yX.A0C(strArrB1f);
                                if (AbstractC061004r.A0I("FRIENDS_INBOX_UNIT", strArrB1f)) {
                                    C02M.A05("InboxLoaderResultFactory.createResultForDecoupledThreadListAndTray", -2013234490);
                                    try {
                                        ReentrantLock reentrantLock = c35561gC.A04;
                                        reentrantLock.lock();
                                        try {
                                            C35581gE c35581gE3 = c35561gC.A00;
                                            if (str3.equals("FRIENDS_INBOX_UNIT")) {
                                                c35561gC.A03.A04 = true;
                                                Set setSingleton = Collections.singleton(str3);
                                                C24750yX.A0C(setSingleton);
                                                Iterable iterableA03 = C35561gC.A03(list, setSingleton);
                                                ImmutableList.Builder builder = new ImmutableList.Builder();
                                                builder.addAll(iterableA03);
                                                List listSubList = c35581gE3.A01;
                                                if (AbstractC12100Xa.A0V(listSubList) instanceof C35751gX) {
                                                    listSubList = listSubList.subList(1, listSubList.size());
                                                }
                                                builder.addAll(listSubList);
                                                ImmutableList immutableListBuild = builder.build();
                                                C24750yX.A0F(immutableListBuild);
                                                c35581gE = new C35581gE(c35581gE3.A00, immutableListBuild, c35581gE3.A03);
                                            } else {
                                                boolean zEquals = str3.equals("IMPRESSION_DISCOUNTING");
                                                boolean z3 = true;
                                                if (zEquals) {
                                                    ImmutableList immutableListA03 = C35561gC.A03(list, C18N.A13("FRIENDS_INBOX_UNIT"));
                                                    ImmutableList immutableListA02 = C35561gC.A02(list, C18N.A13("FRIENDS_INBOX_UNIT"));
                                                    C33901cz c33901czA00 = C35561gC.A00(list);
                                                    ImmutableList.Builder builder2 = new ImmutableList.Builder();
                                                    if (!immutableListA03.isEmpty()) {
                                                        E e = immutableListA03.get(0);
                                                        C24750yX.A0K(e, "null cannot be cast to non-null type com.facebook.messaging.montage.inboxunit.activenow.FriendsInboxUnit");
                                                        C35751gX c35751gX = (C35751gX) e;
                                                        HeterogeneousMap heterogeneousMap3 = c35751gX.A03;
                                                        C35591gF c35591gF = c35561gC.A03;
                                                        ImmutableList immutableListA022 = c35751gX.A04;
                                                        synchronized (c35591gF) {
                                                            C24750yX.A0G(immutableListA022, 0);
                                                            if (immutableListA022.size() > 3) {
                                                                if (c35591gF.A04) {
                                                                    c35591gF.A00 = immutableListA022.subList(0, 3);
                                                                    c35591gF.A01 = immutableListA022.subList(3, Math.min(6, immutableListA022.size()));
                                                                    if (immutableListA022.size() > 6) {
                                                                        c35591gF.A02 = immutableListA022.subList(6, immutableListA022.size());
                                                                    }
                                                                    c35591gF.A04 = false;
                                                                    c35591gF.A03 = immutableListA022;
                                                                    ImmutableList.Builder builder3 = ImmutableList.builder();
                                                                    builder3.addAll(c35591gF.A01);
                                                                    builder3.addAll(c35591gF.A00);
                                                                    immutableListA022 = C1C4.A02(builder3, c35591gF.A02);
                                                                } else {
                                                                    int iMin = Math.min(3, c35591gF.A02.size());
                                                                    if (iMin == 0) {
                                                                        c35591gF.A04 = true;
                                                                        immutableListA022 = c35591gF.A03;
                                                                    } else {
                                                                        c35591gF.A00 = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0e(c35591gF.A00, c35591gF.A01));
                                                                        c35591gF.A01 = c35591gF.A02.subList(0, iMin);
                                                                        ImmutableList immutableList = c35591gF.A02;
                                                                        c35591gF.A02 = immutableList.subList(iMin, immutableList.size());
                                                                        ImmutableList.Builder builder4 = ImmutableList.builder();
                                                                        builder4.addAll(c35591gF.A01);
                                                                        builder4.addAll(c35591gF.A00);
                                                                        immutableListA022 = C1C4.A02(builder4, c35591gF.A02);
                                                                    }
                                                                }
                                                                C24750yX.A0C(immutableListA022);
                                                            }
                                                        }
                                                        C24750yX.A0H(heterogeneousMap3, 1, immutableListA022);
                                                        builder2.add((Object) new C35751gX(((C48U) c35751gX).A00, c35751gX.A00, c35751gX.A01, c35751gX.A02, heterogeneousMap3, immutableListA022, c35751gX.A05, c35751gX.A07, true));
                                                    }
                                                    ImmutableList immutableListBuild2 = builder2.build();
                                                    ImmutableList.Builder builder5 = new ImmutableList.Builder();
                                                    builder5.addAll(immutableListBuild2);
                                                    ImmutableList immutableListA023 = C1C4.A02(builder5, immutableListA02);
                                                    C35581gE c35581gE4 = C35581gE.A05;
                                                    C24750yX.A0F(immutableListA023);
                                                    c35581gE = new C35581gE(c33901czA00, immutableListA023, false);
                                                } else {
                                                    Set setSingleton2 = Collections.singleton("FRIENDS_INBOX_UNIT");
                                                    C24750yX.A0C(setSingleton2);
                                                    ImmutableList immutableListA024 = C35561gC.A02(list, setSingleton2);
                                                    C33901cz c33901czA002 = C35561gC.A00(list);
                                                    Object objA02 = c33901czA002.A02("force_synchronous_item_list_render_key", null);
                                                    boolean zBooleanValue = ((Boolean) (objA02 != null ? objA02 : false)).booleanValue();
                                                    ImmutableList.Builder builder6 = new ImmutableList.Builder();
                                                    Object objA00 = (InterfaceC877646s) AbstractC12100Xa.A0V(c35581gE3.A01);
                                                    if (!(objA00 instanceof C35751gX)) {
                                                        StaticUnitConfig staticUnitConfig = C35751gX.A09;
                                                        objA00 = AbstractC35781gb.A00(c35561gC.A02);
                                                    }
                                                    if (objA00 != null) {
                                                        builder6.add(objA00);
                                                    }
                                                    builder6.addAll(immutableListA024);
                                                    ImmutableList immutableListBuild3 = builder6.build();
                                                    C24750yX.A0F(immutableListBuild3);
                                                    if (!z2 && !zBooleanValue) {
                                                        z3 = false;
                                                    }
                                                    c35581gE = new C35581gE(c33901czA002, immutableListBuild3, z3);
                                                }
                                            }
                                            c35561gC.A00 = c35581gE;
                                            ImmutableList immutableList2 = c35581gE.A01;
                                            C33901cz c33901cz = c35581gE.A00;
                                            c35581gE2 = new C35581gE(c33901cz, C35561gC.A01(c35561gC, heterogeneousMap2, c33901cz, immutableList2), c35581gE.A03);
                                            reentrantLock.unlock();
                                            i2 = -398068790;
                                            C02M.A00(i2);
                                            C02M.A00(930044272);
                                            return new C1FJ(c35581gE2);
                                        } catch (Throwable th) {
                                            reentrantLock.unlock();
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i = -773999304;
                                        C02M.A00(i);
                                        throw th;
                                    }
                                }
                            }
                        }
                        ImmutableList immutableListA025 = C35561gC.A02(list, C18170lm.A00);
                        C33901cz c33901czA003 = C35561gC.A00(list);
                        ImmutableList immutableListA01 = C35561gC.A01(c35561gC, heterogeneousMap2, c33901czA003, immutableListA025);
                        Object objA022 = c33901czA003.A02("force_synchronous_item_list_render_key", null);
                        boolean zBooleanValue2 = ((Boolean) (objA022 != null ? objA022 : false)).booleanValue();
                        if (!z2) {
                            boolean z4 = zBooleanValue2;
                            c35581gE2 = new C35581gE(c33901czA003, immutableListA01, z4);
                            i2 = -1010552026;
                        }
                        C02M.A00(i2);
                        C02M.A00(930044272);
                        return new C1FJ(c35581gE2);
                    } catch (Throwable th3) {
                        th = th3;
                        i = 485995514;
                        C02M.A00(i);
                        throw th;
                    }
                    C02M.A05("InboxLoaderResultFactory.createResultsForAllItemSupplierInterfaces", -1187655505);
                } catch (Throwable th4) {
                    C02M.A00(834119053);
                    throw th4;
                }
            }
        }, executor), executor2);
    }
}
