package com.facebook.graphql.executor;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC10760Rg;
import p000X.AbstractC1081355v;
import p000X.AbstractC76793hO;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.AnonymousClass562;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C1081455w;
import p000X.C1081555x;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1CI;
import p000X.C1Dq;
import p000X.C1P2;
import p000X.C1P3;
import p000X.C1P4;
import p000X.C1P5;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C2vI;
import p000X.C30641Ov;
import p000X.C49Y;
import p000X.C4DX;
import p000X.C4GG;
import p000X.C80853p2;

/* loaded from: classes2.dex */
public final class OfflineMutationsManager {
    public Context A00;
    public final C49Y A01;
    public final C1P5 A02;
    public final C1P4 A03;
    public final C0M4 A07;
    public final Map A09;
    public final AtomicBoolean A0A;
    public volatile boolean A0E;
    public final C30641Ov A05 = (C30641Ov) C272118f.A01(16591);
    public final C0M4 A08 = new C271818c(49617);
    public final C0M4 A0C = new C271818c(65727);
    public final C1CI A0B = (C1CI) C272118f.A01(16467);
    public final FbNetworkManager A04 = (FbNetworkManager) C272118f.A01(65824);
    public final C1P2 A06 = (C1P2) C272118f.A01(16594);
    public final C1P3 A0D = (C1P3) C272118f.A01(16595);

    public OfflineMutationsManager() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A01 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A07 = new C271818c(16414);
        this.A03 = (C1P4) C272118f.A01(66302);
        this.A02 = new AbstractSet<E>() { // from class: X.1P5
            public final Map A00 = Collections.synchronizedMap(new LinkedHashMap<A, B>() { // from class: X.1P6
                public final int maxEntries;

                public C1P6() {
                    super(101, 1.0f, false);
                    this.maxEntries = 100;
                }

                @Override // java.util.LinkedHashMap
                public boolean removeEldestEntry(Map.Entry entry) {
                    return size() > this.maxEntries;
                }
            });

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean add(Object obj) {
                return this.A00.put(obj, Boolean.TRUE) != null;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return this.A00.containsKey(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean containsAll(Collection collection) {
                return this.A00.keySet().containsAll(collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return this.A00.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return C18O.A0v(this.A00);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                return this.A00.remove(obj) != null;
            }

            @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection collection) {
                return this.A00.keySet().removeAll(collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                return this.A00.keySet().retainAll(collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.A00.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray(Object[] objArr) {
                return this.A00.keySet().toArray(objArr);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return this.A00.keySet().toArray();
            }
        };
        this.A0E = false;
        this.A0A = new AtomicBoolean(false);
        this.A09 = new HashMap();
    }

    public static void A00(FbUserSession fbUserSession, OfflineMutationsManager offlineMutationsManager) {
        if (fbUserSession == null) {
            fbUserSession = C1BN.A01();
        }
        if (offlineMutationsManager.A0E) {
            return;
        }
        if (offlineMutationsManager.A0B.A0A()) {
            C18N.A0I(offlineMutationsManager.A0C).DBI("offline", AbstractC10760Rg.A0Z(OfflineMutationsManager.class.getSimpleName(), " used on UI thread before initialized"));
            return;
        }
        synchronized (offlineMutationsManager) {
            if (!offlineMutationsManager.A0E) {
                FbInjector.A00();
                if (((C1081555x) offlineMutationsManager.A08.get()).A02.A05()) {
                    C1P2 c1p2 = offlineMutationsManager.A06;
                    ImmutableList immutableListA02 = c1p2.A02();
                    C4GG it = immutableListA02.iterator();
                    while (it.hasNext()) {
                        AbstractC1081355v abstractC1081355v = (AbstractC1081355v) it.next();
                        if (abstractC1081355v instanceof C1081455w) {
                            Map map = offlineMutationsManager.A09;
                            if (!map.containsKey(abstractC1081355v)) {
                                AnonymousClass562 anonymousClass562 = new AnonymousClass562(offlineMutationsManager.A05);
                                map.put(abstractC1081355v, anonymousClass562);
                                anonymousClass562.A00();
                            }
                        }
                    }
                    if (offlineMutationsManager.A03 == null) {
                        C1Dq.A01(new C1Dq((C4DX) offlineMutationsManager.A01), new C2vI(fbUserSession, offlineMutationsManager, 0), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                        if (offlineMutationsManager.A04.A0R()) {
                            c1p2.A03(fbUserSession, C0RG.A00);
                        }
                    } else if (!immutableListA02.isEmpty()) {
                        A01(offlineMutationsManager, false);
                    }
                }
                offlineMutationsManager.A0E = true;
            }
        }
    }

    public static void A01(OfflineMutationsManager offlineMutationsManager, boolean z) {
        C1P4 c1p4 = offlineMutationsManager.A03;
        if (c1p4 == null || offlineMutationsManager.A0A.get()) {
            return;
        }
        long millis = TimeUnit.MINUTES.toMillis(15L);
        C80853p2 c80853p2 = new C80853p2();
        c80853p2.A00.putInt(AbstractC76793hO.A00(357), BuildConstants.A01());
        String strA00 = AbstractC93724aA.A00(461);
        if (millis < 0) {
            throw AnonymousClass001.A0L(AbstractC93724aA.A00(283));
        }
        if (millis <= 0) {
            throw AnonymousClass001.A0L(strA00);
        }
        C1P4.A01(c1p4, c80853p2, R.id.jobscheduler_offline_mutations_retry, 1, -1L, 0L, z);
    }

    public void A02(FbUserSession fbUserSession, AnonymousClass562 anonymousClass562, C1081455w c1081455w) {
        C1P5 c1p5 = this.A02;
        String str = ((AbstractC1081355v) c1081455w).A05;
        if (c1p5.contains(str)) {
            c1p5.remove(str);
            return;
        }
        A00(fbUserSession, this);
        this.A09.put(c1081455w, anonymousClass562);
        this.A06.A04(c1081455w);
        anonymousClass562.A00();
        ((C1081555x) this.A08.get()).A00(c1081455w);
        A01(this, true);
    }
}
