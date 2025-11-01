package p000X;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1aG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32571aG extends C49Z {
    public static final C4LU A06 = C32581aH.A00;
    public final List A00;
    public final Map A01 = new HashMap();
    public final Map A02 = new HashMap();
    public final Map A03 = new HashMap();
    public final AtomicReference A04 = new AtomicReference();
    public final C32591aI A05;

    public C32571aG(Iterable iterable, Collection collection, Executor executor) {
        Map map;
        C32591aI c32591aI = new C32591aI(executor);
        this.A05 = c32591aI;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C32541aD.A00(C32591aI.class, c32591aI, InterfaceC876746h.class, C46S.class));
        arrayList.add(C32541aD.A00(C32571aG.class, this, new Class[0]));
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next());
        }
        this.A00 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        synchronized (this) {
            Iterator it2 = this.A00.iterator();
            while (it2.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((C4LU) it2.next()).get();
                    if (componentRegistrar != null) {
                        arrayList.addAll(componentRegistrar.getComponents());
                        it2.remove();
                    }
                } catch (C79243mF e) {
                    it2.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            map = this.A01;
            if (map.isEmpty()) {
                A00(arrayList);
            } else {
                ArrayList arrayListA0v = AnonymousClass001.A0v(map.keySet());
                arrayListA0v.addAll(arrayList);
                A00(arrayListA0v);
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C32541aD c32541aD = (C32541aD) it3.next();
                map.put(c32541aD, new C33041bD(new C62322s2(c32541aD, this, 1)));
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                C32541aD c32541aD2 = (C32541aD) it4.next();
                if (c32541aD2.A01 == 0) {
                    final C4LU c4lu = (C4LU) map.get(c32541aD2);
                    for (Object obj2 : c32541aD2.A04) {
                        Map map2 = this.A02;
                        if (map2.containsKey(obj2)) {
                            final C3VQ c3vq = (C3VQ) ((C4LU) map2.get(obj2));
                            arrayList4.add(new Runnable(c3vq, c4lu) { // from class: X.3Yj
                                public static final String __redex_internal_original_name = "ComponentRuntime$$Lambda$3";
                                public final C3VQ A00;
                                public final C4LU A01;

                                {
                                    this.A00 = c3vq;
                                    this.A01 = c4lu;
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    C3VQ c3vq2 = this.A00;
                                    C4LU c4lu2 = this.A01;
                                    if (c3vq2.A01 != C3VQ.A03) {
                                        throw AnonymousClass001.A0P("provide() can be called only once.");
                                    }
                                    synchronized (c3vq2) {
                                        c3vq2.A00 = null;
                                        c3vq2.A01 = c4lu2;
                                    }
                                }
                            });
                        } else {
                            map2.put(obj2, c4lu);
                        }
                    }
                }
            }
            arrayList3.addAll(arrayList4);
            ArrayList arrayList5 = new ArrayList();
            HashMap map3 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                C32541aD c32541aD3 = (C32541aD) entry.getKey();
                if (c32541aD3.A01 != 0) {
                    Object value = entry.getValue();
                    for (Object obj3 : c32541aD3.A04) {
                        if (!map3.containsKey(obj3)) {
                            map3.put(obj3, new HashSet());
                        }
                        ((Set) map3.get(obj3)).add(value);
                    }
                }
            }
            for (Map.Entry entry2 : map3.entrySet()) {
                Map map4 = this.A03;
                boolean zContainsKey = map4.containsKey(entry2.getKey());
                Object key = entry2.getKey();
                if (zContainsKey) {
                    final C33051bE c33051bE = (C33051bE) map4.get(key);
                    for (final C4LU c4lu2 : (Set) entry2.getValue()) {
                        arrayList5.add(new Runnable(c33051bE, c4lu2) { // from class: X.3Yk
                            public static final String __redex_internal_original_name = "ComponentRuntime$$Lambda$4";
                            public final C33051bE A00;
                            public final C4LU A01;

                            {
                                this.A00 = c33051bE;
                                this.A01 = c4lu2;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                Set set;
                                Object obj4;
                                C33051bE c33051bE2 = this.A00;
                                C4LU c4lu3 = this.A01;
                                synchronized (c33051bE2) {
                                    if (c33051bE2.A00 == null) {
                                        set = c33051bE2.A01;
                                        obj4 = c4lu3;
                                    } else {
                                        set = c33051bE2.A00;
                                        obj4 = c4lu3.get();
                                    }
                                    set.add(obj4);
                                }
                            }
                        });
                    }
                } else {
                    Collection collection2 = (Collection) entry2.getValue();
                    C33051bE c33051bE2 = new C33051bE();
                    c33051bE2.A00 = null;
                    c33051bE2.A01 = Collections.newSetFromMap(new ConcurrentHashMap());
                    c33051bE2.A01.addAll(collection2);
                    map4.put(key, c33051bE2);
                }
            }
            arrayList3.addAll(arrayList5);
            for (C32541aD c32541aD4 : map.keySet()) {
                for (C32631aO c32631aO : c32541aD4.A03) {
                    int i = c32631aO.A01;
                    boolean z = false;
                    if (i == 2) {
                        z = true;
                        Map map5 = this.A03;
                        Class cls = c32631aO.A02;
                        if (!map5.containsKey(cls)) {
                            Set setEmptySet = Collections.emptySet();
                            C33051bE c33051bE3 = new C33051bE();
                            c33051bE3.A00 = null;
                            c33051bE3.A01 = Collections.newSetFromMap(new ConcurrentHashMap());
                            c33051bE3.A01.addAll(setEmptySet);
                            map5.put(cls, c33051bE3);
                        }
                    }
                    Map map6 = this.A02;
                    Class cls2 = c32631aO.A02;
                    if (map6.containsKey(cls2)) {
                        continue;
                    } else {
                        if (i == 1) {
                            throw new C679437v(String.format("Unsatisfied dependency for component %s: %s", c32541aD4, cls2));
                        }
                        if (!z) {
                            C3Kj c3Kj = C3VQ.A02;
                            C4LU c4lu3 = C3VQ.A03;
                            C3VQ c3vq2 = new C3VQ();
                            c3vq2.A00 = c3Kj;
                            c3vq2.A01 = c4lu3;
                            map6.put(cls2, c3vq2);
                        }
                    }
                }
            }
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        if (this.A04.get() != null) {
            A01(map);
        }
    }

    public static void A00(List list) {
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C32541aD c32541aD = (C32541aD) it.next();
            C33011b9 c33011b9 = new C33011b9(c32541aD);
            for (Class cls : c32541aD.A04) {
                C33031bB c33031bB = new C33031bB(cls, !(c32541aD.A01 == 0));
                if (!map.containsKey(c33031bB)) {
                    map.put(c33031bB, new HashSet());
                }
                Set set = (Set) map.get(c33031bB);
                if (!set.isEmpty() && !c33031bB.A00) {
                    throw C18O.A0T("Multiple components provide %s.", new Object[]{cls});
                }
                set.add(c33011b9);
            }
        }
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            for (C33011b9 c33011b92 : (Set) it2.next()) {
                for (C32631aO c32631aO : c33011b92.A00.A03) {
                    if (c32631aO.A00 == 0) {
                        Set<C33011b9> set2 = (Set) map.get(new C33031bB(c32631aO.A02, c32631aO.A01 == 2));
                        if (set2 != null) {
                            for (C33011b9 c33011b93 : set2) {
                                c33011b92.A01.add(c33011b93);
                                c33011b93.A02.add(c33011b92);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it3 = map.values().iterator();
        while (it3.hasNext()) {
            hashSet.addAll((Collection) it3.next());
        }
        HashSet hashSet2 = new HashSet();
        Iterator it4 = hashSet.iterator();
        while (it4.hasNext()) {
            C33011b9 c33011b94 = (C33011b9) it4.next();
            if (c33011b94.A02.isEmpty()) {
                hashSet2.add(c33011b94);
            }
        }
        int i = 0;
        while (!hashSet2.isEmpty()) {
            C33011b9 c33011b95 = (C33011b9) hashSet2.iterator().next();
            hashSet2.remove(c33011b95);
            i++;
            for (C33011b9 c33011b96 : c33011b95.A01) {
                Set set3 = c33011b96.A02;
                set3.remove(c33011b95);
                if (set3.isEmpty()) {
                    hashSet2.add(c33011b96);
                }
            }
        }
        if (i == list.size()) {
            return;
        }
        final ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            C33011b9 c33011b97 = (C33011b9) it5.next();
            if (!c33011b97.A02.isEmpty() && !c33011b97.A01.isEmpty()) {
                arrayListA0t.add(c33011b97.A00);
            }
        }
        throw new C74463bC(arrayListA0t) { // from class: X.37w
            public final List componentsInCycle;

            {
                super(AbstractC10760Rg.A0Z("Dependency cycle detected: ", Arrays.toString(arrayListA0t.toArray())));
                this.componentsInCycle = arrayListA0t;
            }
        };
    }

    private void A01(Map map) {
        Queue queue;
        for (Map.Entry entry : map.entrySet()) {
            C32541aD c32541aD = (C32541aD) entry.getKey();
            C4LU c4lu = (C4LU) entry.getValue();
            if (c32541aD.A00 == 1) {
                c4lu.get();
            }
        }
        C32591aI c32591aI = this.A05;
        synchronized (c32591aI) {
            queue = c32591aI.A00;
            if (queue != null) {
                c32591aI.A00 = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            if (it.hasNext()) {
                it.next();
                throw new NullPointerException();
            }
        }
    }

    @Override // p000X.C49Z
    public synchronized C4LU A04(Class cls) {
        return (C4LU) this.A02.get(cls);
    }

    @Override // p000X.C49Z
    public synchronized C4LU A05(Class cls) {
        C4LU c4lu;
        c4lu = (C33051bE) this.A03.get(cls);
        if (c4lu == null) {
            c4lu = A06;
        }
        return c4lu;
    }

    public void A06(boolean z) {
        HashMap map;
        if (C1GT.A00(this.A04, null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.A01);
            }
            A01(map);
        }
    }
}
