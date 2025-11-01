package p000X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.memory.surfacemetrics.SurfaceLifecycleTracker;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.lang.ref.Reference;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.2t5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC62972t5 {
    public final WeakHashMap A00 = new WeakHashMap();

    public final synchronized void A00(Object obj, Object obj2) {
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        WeakHashMap weakHashMap = this.A00;
        Set hashSet = (Set) weakHashMap.get(obj2);
        if (hashSet == null) {
            hashSet = new HashSet(4);
        }
        hashSet.add(obj);
        weakHashMap.put(obj2, hashSet);
    }

    public final synchronized void A01(Object obj, Object obj2) {
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        WeakHashMap weakHashMap = this.A00;
        Set set = (Set) weakHashMap.get(obj2);
        if (set != null) {
            set.remove(obj);
            if (set.isEmpty()) {
                weakHashMap.remove(obj2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Object obj, Object obj2, Object obj3) {
        Object obj4;
        Object obj5;
        C3Ce c3Ce;
        Set setNewSetFromMap;
        int i;
        boolean zAdd;
        if (this instanceof C55602e7) {
            AbstractC50904Ogj abstractC50904Ogj = (AbstractC50904Ogj) obj;
            C24750yX.A0G(abstractC50904Ogj, 0);
            Set set = C55592e6.A0P;
            Context contextA0H = C18P.A0H();
            C24750yX.A0C(contextA0H);
            String strA0A = ((C55592e6) AbstractC29061Hl.A06(C1BN.A04(contextA0H), 65831)).A0A();
            C6Jh c6Jh = new C6Jh();
            c6Jh.A07(AbstractC76793hO.A00(23), strA0A);
            abstractC50904Ogj.A01(c6Jh);
            return;
        }
        if (this instanceof C19I) {
            C4GU c4gu = (C4GU) obj;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) obj2;
            C28051Cd c28051Cd = (C28051Cd) obj3;
            C24750yX.A0I(c4gu, fbSharedPreferences);
            C24750yX.A0G(c28051Cd, 2);
            c4gu.onSharedPreferenceChanged(fbSharedPreferences, c28051Cd);
            return;
        }
        if (this instanceof C1BW) {
            C4FJ c4fj = (C4FJ) obj;
            C24750yX.A0G(c4fj, 0);
            c4fj.ADG(obj2, obj3);
            return;
        }
        if (this instanceof C19L) {
            C1Cv c1Cv = (C1Cv) obj;
            FbSharedPreferences fbSharedPreferences2 = (FbSharedPreferences) obj2;
            C24750yX.A0I(c1Cv, fbSharedPreferences2);
            C24750yX.A0G(obj3, 2);
            C28051Cd c28051Cd2 = C3F5.A00;
            if (obj3.equals(c28051Cd2)) {
                fbSharedPreferences2.DH1(c1Cv, c28051Cd2);
                c1Cv.A00.invoke();
                return;
            }
            return;
        }
        if (!(this instanceof C1PF)) {
            synchronized (this) {
                throw AnonymousClass001.A0R("onURIChanged");
            }
        }
        C117185ez c117185ez = (C117185ez) obj;
        C3HB c3hb = (C3HB) obj2;
        C24750yX.A0I(c117185ez, c3hb);
        FbUserSession fbUserSession = C19p.A07;
        C1PD c1pd = ((C1PF) this).A00;
        ImmutableList immutableList = C1PD.A0C;
        C1BN.A06((InterfaceC90234Iy) C273418w.A0D(c1pd.A08));
        List list = c3hb.A01;
        String str = c3hb.A00;
        String str2 = list.size() > 0 ? (String) C18N.A0p(list) : XplatRemoteAsset.UNKNOWN;
        C117175ex c117175ex = c117185ez.A00;
        Map map = ((C1PD) c117175ex.A01.get()).A0A;
        synchronized (map) {
            obj4 = map.get(str);
        }
        Reference reference = (Reference) obj4;
        if (reference == null || (obj5 = reference.get()) == null) {
            obj5 = null;
        }
        TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list);
        TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list);
        SurfaceLifecycleTracker surfaceLifecycleTracker = c117175ex.A04;
        if (obj5 instanceof Activity) {
            Map map2 = surfaceLifecycleTracker.A03;
            synchronized (map2) {
                setNewSetFromMap = (Set) map2.get(obj5);
                if (setNewSetFromMap == null) {
                    setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
                    map2.put(obj5, setNewSetFromMap);
                }
            }
        } else {
            if (!(obj5 instanceof Fragment)) {
                c3Ce = null;
                synchronized (surfaceLifecycleTracker.A01) {
                    if (surfaceLifecycleTracker.A00 != null) {
                        Set<C5f0> set2 = surfaceLifecycleTracker.A05;
                        synchronized (set2) {
                            try {
                                for (C5f0 c5f0 : set2) {
                                    C3Ce c3Ce2 = surfaceLifecycleTracker.A00;
                                    if (c3Ce2 != null) {
                                        HashSet hashSet = c5f0.A03;
                                        synchronized (hashSet) {
                                            int i2 = c3Ce2.A00;
                                            if (C18O.A1Z(hashSet, i2)) {
                                                c5f0.A01.markerPoint(21379434, i2, "exit_surface");
                                            }
                                        }
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    surfaceLifecycleTracker.A00 = null;
                    if (c3Ce != null) {
                        Set<C5f0> set3 = surfaceLifecycleTracker.A05;
                        synchronized (set3) {
                            try {
                                for (C5f0 c5f02 : set3) {
                                    HashSet hashSet2 = c5f02.A03;
                                    synchronized (hashSet2) {
                                        i = c3Ce.A00;
                                        zAdd = hashSet2.add(Integer.valueOf(i));
                                    }
                                    if (zAdd) {
                                        QuickPerformanceLogger quickPerformanceLogger = c5f02.A01;
                                        quickPerformanceLogger.markerStart(21379434, i);
                                        quickPerformanceLogger.markerAnnotate(21379434, i, AbstractC93724aA.A00(16), c3Ce.A01);
                                        quickPerformanceLogger.markerAnnotate(21379434, i, "unique_surface_id", i);
                                    }
                                    c5f02.A01.markerPoint(21379434, c3Ce.A00, "enter_surface");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    surfaceLifecycleTracker.A00 = c3Ce;
                }
                return;
            }
            Map map3 = surfaceLifecycleTracker.A04;
            synchronized (map3) {
                setNewSetFromMap = (Set) map3.get(obj5);
                if (setNewSetFromMap == null) {
                    setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
                    map3.put(obj5, setNewSetFromMap);
                }
            }
        }
        synchronized (setNewSetFromMap) {
            Iterator it = setNewSetFromMap.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c3Ce = new C3Ce();
                    c3Ce.A01 = str2;
                    int andIncrement = SurfaceLifecycleTracker.A06.getAndIncrement();
                    c3Ce.A00 = andIncrement;
                    c3Ce.A02 = AbstractC10760Rg.A0h(str2, ":", andIncrement);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    setNewSetFromMap.add(c3Ce);
                    break;
                }
                c3Ce = (C3Ce) it.next();
                if (c3Ce.A01.equals(str2)) {
                    break;
                }
            }
        }
        synchronized (surfaceLifecycleTracker.A01) {
        }
    }

    public final synchronized void A03(Object obj, Collection collection) {
        C24750yX.A0G(collection, 0);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        WeakHashMap weakHashMap = this.A00;
        Set setA0y = (Set) weakHashMap.get(obj);
        if (setA0y != null) {
            setA0y.addAll(collection);
        } else {
            setA0y = C18N.A0y(collection);
        }
        weakHashMap.put(obj, setA0y);
    }

    public final synchronized void A04(Object obj, Collection collection) {
        C24750yX.A0G(collection, 0);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        WeakHashMap weakHashMap = this.A00;
        Set set = (Set) weakHashMap.get(obj);
        if (set != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                set.remove(it.next());
            }
            if (set.isEmpty()) {
                weakHashMap.remove(obj);
            }
        }
    }

    public final void A05(final Object obj, final Collection collection, Executor executor) {
        C24750yX.A0G(collection, 0);
        C24750yX.A0G(executor, 2);
        if (A07(collection)) {
            executor.execute(new Runnable() { // from class: X.5Fm
                public static final String __redex_internal_original_name = "AbstractWeakListenersManager$scheduleCallingListeners$1";

                @Override // java.lang.Runnable
                public final void run() {
                    HashMap map;
                    AbstractC62972t5 abstractC62972t5 = this.A00;
                    Collection collection2 = collection;
                    synchronized (abstractC62972t5) {
                        map = null;
                        for (Object obj2 : collection2) {
                            HashSet hashSet = null;
                            for (Map.Entry entry : abstractC62972t5.A00.entrySet()) {
                                Object key = entry.getKey();
                                Set set = (Set) entry.getValue();
                                if (set == null) {
                                    C24750yX.A0F(set);
                                }
                                if (abstractC62972t5.A06(obj2, set)) {
                                    if (hashSet == null) {
                                        hashSet = new HashSet();
                                    }
                                    hashSet.add(key);
                                }
                            }
                            if (hashSet != null) {
                                if (map == null) {
                                    map = new HashMap();
                                }
                                map.put(obj2, hashSet);
                            }
                        }
                    }
                    if (map != null) {
                        Object obj3 = obj;
                        for (Map.Entry entry2 : map.entrySet()) {
                            Object key2 = entry2.getKey();
                            Iterator it = ((Collection) entry2.getValue()).iterator();
                            while (it.hasNext()) {
                                abstractC62972t5.A02(it.next(), obj3, key2);
                            }
                        }
                    }
                }
            });
        }
    }

    public boolean A06(Object obj, Set set) {
        C24750yX.A0G(set, 0);
        return set.contains(obj);
    }

    public final synchronized boolean A07(Collection collection) {
        for (Object obj : collection) {
            Iterator it = this.A00.entrySet().iterator();
            while (it.hasNext()) {
                Set set = (Set) ((Map.Entry) it.next()).getValue();
                if (set == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                if (A06(obj, set)) {
                    return true;
                }
            }
        }
        return false;
    }
}
