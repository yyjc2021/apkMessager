package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.util.Log;
import com.facebook.common.util.TriState;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.GZIPInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19F */
/* loaded from: classes2.dex */
public final class C19F implements FbSharedPreferences {
    public volatile boolean A0D;
    public final C273418w A07 = C273518x.A00(16421);
    public final C273418w A03 = C273518x.A00(16414);
    public final C273418w A01 = C273518x.A00(65666);
    public final C273418w A06 = C273518x.A00(66013);
    public final C273418w A05 = C273518x.A00(66899);
    public final C273418w A02 = C273518x.A00(68421);
    public final C273418w A0A = C273518x.A00(65667);
    public final C273418w A04 = C273518x.A00(65668);
    public final C19H A08 = new C19H();
    public final Queue A09 = new ConcurrentLinkedQueue();
    public final boolean A0C = ((C19A) this.A02.A00.get()).A01();
    public final AtomicBoolean A0B = new AtomicBoolean();
    public ArrayList A00 = new ArrayList();

    private final C48N A00(C28051Cd c28051Cd, String str, boolean z) {
        C48N c48n;
        if (this.A0D) {
            c48n = (C19N) this.A01.A00.get();
        } else {
            if (this.A0C) {
                C0M4 c0m4 = this.A05.A00;
                if (((C3T2) c0m4.get()).A07(c28051Cd, z)) {
                    c48n = (C3T2) c0m4.get();
                }
            }
            A04(c28051Cd, this, str, z);
            c48n = (C19N) this.A01.A00.get();
        }
        return c48n;
    }

    public static final C1F4 A01(C19F c19f) {
        return (C1F4) c19f.A0A.A00.get();
    }

    @NeverInline
    public static String A02(C4JC c4jc, C19F c19f) {
        C30741Pk c30741Pk = (C30741Pk) c19f.A04.A00.get();
        String strA01 = c4jc.A01();
        C24750yX.A0C(strA01);
        return c30741Pk.A02(strA01);
    }

    public static String A03(C28051Cd c28051Cd, Object obj) {
        C24750yX.A0G(c28051Cd, 1);
        return ((C19F) obj).A3Y(c28051Cd, "");
    }

    public static final void A04(C28051Cd c28051Cd, C19F c19f, String str, boolean z) {
        String strA00;
        String strA01;
        if (c19f.A0D) {
            return;
        }
        if (c19f.A0C) {
            if (c28051Cd != null) {
                C3T2 c3t2 = (C3T2) C273418w.A0D(c19f.A05);
                c28051Cd.A01();
                Map map = c3t2.A04;
                if (z) {
                    C24750yX.A0B(map);
                    strA01 = AbstractC10760Rg.A0Z("p:", c28051Cd.A01());
                } else {
                    C24750yX.A0B(map);
                    strA01 = c28051Cd.A01();
                }
                map.put(strA01, true);
                String strA012 = c28051Cd.A01();
                C24750yX.A0C(strA012);
                strA00 = C1DA.A00(C1DA.A00, strA012, true);
            }
            strA00 = StrictModeDI.empty;
        } else if (c28051Cd != null) {
            String strA0122 = c28051Cd.A01();
            C24750yX.A0C(strA0122);
            strA00 = C1DA.A00(C1DA.A00, strA0122, true);
        } else {
            strA00 = StrictModeDI.empty;
        }
        ((InterfaceC16420iF) c19f.A06.A00.get()).Bin("prefsBlockAndInitialize", strA00);
        C02M.A04(str, strA00, "FbSharedPreferencesImpl.blockAndInitialize[%s:%s]", -872392225);
        try {
            c19f.BTs();
            C02M.A00(1570322170);
        } catch (Throwable th) {
            C02M.A00(-1935577770);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v82, types: [X.3T2] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v2, types: [X.0Fu] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    public static final void A05(C19F c19f, Map map, Set set, boolean z, boolean z2, boolean z3) {
        ?? A0w;
        ?? map2;
        int readHoldCount;
        int i;
        if (map.isEmpty() && set.isEmpty()) {
            return;
        }
        Set<C4JC> setKeySet = map.keySet();
        C0M4 c0m4 = c19f.A02.A00;
        if (((C02P) ((C19A) c0m4.get()).A00.A00.get()).ordinal() == 1 && (i = C16320gt.A01(C18N.A0D()).A1V) > 0) {
            for (C4JC c4jc : setKeySet) {
                if (c4jc.A01().length() > i) {
                    C0NX c0nxA0X = C18P.A0X();
                    String strA01 = c4jc.A01();
                    C24750yX.A0C(strA01);
                    String strA00 = C1DA.A00(C1DA.A00, strA01, true);
                    String strA05 = strA00;
                    C24750yX.A0G(strA00, 0);
                    int iA05 = AbstractC18130li.A05(strA00, '/', strA00.length() - 1);
                    if (iA05 != -1) {
                        strA05 = C24750yX.A05(strA00, 0, iA05);
                    }
                    InterfaceC09250Jq interfaceC09250JqACl = c0nxA0X.ACl(strA05, 817895999);
                    interfaceC09250JqACl.A8c("prefKey", strA00);
                    interfaceC09250JqACl.report();
                }
            }
        }
        C0M4 c0m42 = c19f.A04.A00;
        C30741Pk c30741Pk = (C30741Pk) c0m42.get();
        if (c30741Pk.A01 <= 0) {
            A0w = C05A.A0E();
        } else {
            A0w = AnonymousClass001.A0w();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (c30741Pk.A03(entryA13.getValue())) {
                    Object key = entryA13.getKey();
                    Object value = entryA13.getValue();
                    C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.String");
                    A0w.put(key, value);
                }
            }
        }
        Set setKeySet2 = A0w.keySet();
        if (setKeySet2.isEmpty()) {
            map2 = map;
        } else {
            map2 = new HashMap(map);
            Iterator it = setKeySet2.iterator();
            while (it.hasNext()) {
                map2.put(it.next(), "__x");
            }
        }
        ReentrantLock reentrantLock = A01(c19f).A0C;
        reentrantLock.lock();
        try {
            C30741Pk c30741Pk2 = (C30741Pk) c0m42.get();
            int i2 = A01(c19f).A00;
            if (c30741Pk2.A08 && !A0w.isEmpty()) {
                ReentrantLock reentrantLock2 = c30741Pk2.A06;
                reentrantLock2.lock();
                try {
                    Iterator itA122 = AnonymousClass001.A12(A0w);
                    while (itA122.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                        c30741Pk2.A04.put(((C28051Cd) entryA132.getKey()).A01(), new C3HY(AnonymousClass001.A0i(entryA132), i2));
                    }
                    reentrantLock2.unlock();
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            }
            if (!c19f.A0D && !z2) {
                ArrayList arrayList = c19f.A00;
                if (arrayList == null) {
                    throw AnonymousClass001.A0O();
                }
                arrayList.add(new C69883Hx(map, set, z));
                if (c19f.A0C) {
                    ((C3T2) C273418w.A0D(c19f.A05)).A06(set, map2, false);
                }
                return;
            }
            C19N c19n = (C19N) c19f.A01.A00.get();
            HashMap map3 = new HashMap(map2.size());
            ArrayList<C28051Cd> arrayList2 = new ArrayList(set.size());
            ReentrantReadWriteLock reentrantReadWriteLock = c19n.A02;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int i3 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i4 = 0; i4 < readHoldCount; i4++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                for (Map.Entry entry : map2.entrySet()) {
                    C28051Cd c28051Cd = (C28051Cd) entry.getKey();
                    Object value2 = entry.getValue();
                    if (!C24750yX.areEqual(c19n.A01.put(c28051Cd.A01(), value2), value2)) {
                        map3.put(c28051Cd, value2);
                    }
                }
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    C28051Cd c28051Cd2 = (C28051Cd) it2.next();
                    if (c19n.A01.remove(c28051Cd2.A01()) != null) {
                        arrayList2.add(c28051Cd2);
                    }
                }
                while (i3 < readHoldCount) {
                    lock.lock();
                    i3++;
                }
                writeLock.unlock();
                Iterator it3 = A0w.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entryA133 = AnonymousClass001.A13(it3);
                    C1F4 c1f4A01 = A01(c19f);
                    C28051Cd c28051Cd3 = (C28051Cd) entryA133.getKey();
                    String strA0i = AnonymousClass001.A0i(entryA133);
                    C24750yX.A0G(c28051Cd3, 0);
                    c1f4A01.A03.put(c28051Cd3, "__x");
                    if (strA0i != null) {
                        c1f4A01.A02.put(c28051Cd3, strA0i);
                    }
                    c1f4A01.A01.remove(c28051Cd3);
                }
                for (Map.Entry entry2 : map3.entrySet()) {
                    if (!C24750yX.areEqual(entry2.getValue(), "__x")) {
                        C1F4 c1f4A012 = A01(c19f);
                        C28051Cd c28051Cd4 = (C28051Cd) entry2.getKey();
                        Object value3 = entry2.getValue();
                        C24750yX.A0G(c28051Cd4, 0);
                        C24750yX.A0G(value3, 1);
                        c1f4A012.A03.put(c28051Cd4, value3);
                        c1f4A012.A01.remove(c28051Cd4);
                    }
                }
                for (C28051Cd c28051Cd5 : arrayList2) {
                    C1F4 c1f4A013 = A01(c19f);
                    C24750yX.A0G(c28051Cd5, 0);
                    c1f4A013.A01.add(c28051Cd5);
                    c1f4A013.A03.remove(c28051Cd5);
                    c1f4A013.A02.remove(c28051Cd5);
                }
                LinkedHashSet linkedHashSetA00 = AbstractC061104s.A00(arrayList2, map3.keySet());
                if (!linkedHashSetA00.isEmpty()) {
                    A01(c19f).A00(z);
                }
                if (!z3 || linkedHashSetA00.isEmpty()) {
                    return;
                }
                C19H c19h = c19f.A08;
                Executor executor = (Executor) (((C02P) ((C19A) c0m4.get()).A00.A00.get()).ordinal() == 1 ? c19f.A03 : c19f.A07).A00.get();
                C24750yX.A0G(executor, 2);
                c19h.A00.A05(c19f, linkedHashSetA00, executor);
                c19h.A01.A05(c19f, linkedHashSetA00, executor);
            } catch (Throwable th2) {
                while (i3 < readHoldCount) {
                    lock.lock();
                    i3++;
                }
                writeLock.unlock();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public String A3Y(C28051Cd c28051Cd, String str) {
        C24750yX.A0G(c28051Cd, 0);
        String strBGP = A00(c28051Cd, "getString", false).BGP(c28051Cd, str);
        if (C24750yX.areEqual(strBGP, "__x")) {
            strBGP = A02(c28051Cd, this);
        }
        return strBGP == null ? str : strBGP;
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public void AFq(Set set) {
        C24750yX.A0G(set, 0);
        C02M.A05("FbSharedPreferencesImpl.clearPreferencesSet", -2113336348);
        try {
            C48c c48cEdit = edit();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                c48cEdit.Cph((C28051Cd) it.next());
            }
            c48cEdit.commit();
            C02M.A00(-1411738886);
        } catch (Throwable th) {
            C02M.A00(2119995925);
            throw th;
        }
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public boolean Ac7(C28051Cd c28051Cd, boolean z) {
        C24750yX.A0G(c28051Cd, 0);
        return A00(c28051Cd, "getBoolean", false).Ac7(c28051Cd, z);
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public TriState AcA(C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        return A00(c28051Cd, "getBooleanAsTriState", false).AcA(c28051Cd);
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public double AkL(C28051Cd c28051Cd, double d) {
        C24750yX.A0G(c28051Cd, 0);
        return A00(c28051Cd, "getDouble", false).AkL(c28051Cd, d);
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public TreeMap AmS(C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        TreeMap treeMapAmS = A00(c28051Cd, "getEntriesUnder", true).AmS(c28051Cd);
        if (!treeMapAmS.containsValue("__x")) {
            return treeMapAmS;
        }
        TreeMap treeMap = new TreeMap();
        Iterator itA10 = AnonymousClass001.A10(treeMapAmS);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object key = entryA13.getKey();
            C24750yX.A0C(key);
            C4JC c4jc = (C4JC) key;
            Object value = entryA13.getValue();
            if (C24750yX.areEqual(value, "__x")) {
                value = A02(c4jc, this);
            }
            if (value != null) {
                treeMap.put(entryA13.getKey(), value);
            }
        }
        return treeMap;
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public float Ap8(C28051Cd c28051Cd, float f) {
        C24750yX.A0G(c28051Cd, 0);
        return A00(c28051Cd, "getFloat", false).Ap8(c28051Cd, f);
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public int Atr(C28051Cd c28051Cd, int i) {
        C24750yX.A0G(c28051Cd, 0);
        return A00(c28051Cd, "getInt", false).Atr(c28051Cd, i);
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public Set AvC(C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        return A00(c28051Cd, "getKeysUnder", true).AvC(c28051Cd);
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public long AxM(C28051Cd c28051Cd, long j) {
        C24750yX.A0G(c28051Cd, 0);
        return A00(c28051Cd, "getLong", false).AxM(c28051Cd, j);
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public String BGH(C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        String strBGQ = A00(c28051Cd, "getString", false).BGQ(c28051Cd);
        return C24750yX.areEqual(strBGQ, "__x") ? A02(c28051Cd, this) : strBGQ;
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public /* synthetic */ String BGI(C28051Cd c28051Cd, String str) {
        C24750yX.A0G(c28051Cd, 1);
        return str == null ? BGH(c28051Cd) : A3Y(c28051Cd, str);
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public Object BMb(C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        Object objAWL = A00(c28051Cd, "getValue", false).AWL(c28051Cd);
        return C24750yX.areEqual(objAWL, "__x") ? A02(c28051Cd, this) : objAWL;
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public boolean BRj(C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        return A00(c28051Cd, "hasPreference", false).AI3(c28051Cd);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0192 A[Catch: all -> 0x02fb, TryCatch #8 {all -> 0x02fb, blocks: (B:259:0x018c, B:261:0x0192, B:263:0x019c, B:265:0x01a6, B:267:0x01ae, B:268:0x01ee, B:270:0x01fb, B:271:0x01ff, B:273:0x0205, B:275:0x0211, B:278:0x0221, B:279:0x0239, B:281:0x023d, B:283:0x0245, B:284:0x0251, B:286:0x0259, B:287:0x0265, B:289:0x026d, B:290:0x0275, B:292:0x027d, B:293:0x0286, B:295:0x028e, B:297:0x0294, B:298:0x029d, B:299:0x02a8, B:301:0x02ac, B:302:0x02b0, B:304:0x02b6, B:305:0x02ce), top: B:335:0x018c, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x02a8 A[Catch: all -> 0x02fb, TryCatch #8 {all -> 0x02fb, blocks: (B:259:0x018c, B:261:0x0192, B:263:0x019c, B:265:0x01a6, B:267:0x01ae, B:268:0x01ee, B:270:0x01fb, B:271:0x01ff, B:273:0x0205, B:275:0x0211, B:278:0x0221, B:279:0x0239, B:281:0x023d, B:283:0x0245, B:284:0x0251, B:286:0x0259, B:287:0x0265, B:289:0x026d, B:290:0x0275, B:292:0x027d, B:293:0x0286, B:295:0x028e, B:297:0x0294, B:298:0x029d, B:299:0x02a8, B:301:0x02ac, B:302:0x02b0, B:304:0x02b6, B:305:0x02ce), top: B:335:0x018c, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x02ac A[Catch: all -> 0x02fb, TryCatch #8 {all -> 0x02fb, blocks: (B:259:0x018c, B:261:0x0192, B:263:0x019c, B:265:0x01a6, B:267:0x01ae, B:268:0x01ee, B:270:0x01fb, B:271:0x01ff, B:273:0x0205, B:275:0x0211, B:278:0x0221, B:279:0x0239, B:281:0x023d, B:283:0x0245, B:284:0x0251, B:286:0x0259, B:287:0x0265, B:289:0x026d, B:290:0x0275, B:292:0x027d, B:293:0x0286, B:295:0x028e, B:297:0x0294, B:298:0x029d, B:299:0x02a8, B:301:0x02ac, B:302:0x02b0, B:304:0x02b6, B:305:0x02ce), top: B:335:0x018c, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x009a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:391:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.prefs.shared.FbSharedPreferences
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BTs() {
        ArrayList arrayList;
        int i;
        GZIPInputStream gZIPInputStream;
        BufferedReader bufferedReader;
        StringBuilder sbA0k;
        synchronized (this) {
            if (this.A0D) {
                return;
            }
            C02M.A05("FbSharedPreferencesImpl.initialize", 375602595);
            try {
                C19N c19n = (C19N) this.A01.A00.get();
                C0M4 c0m4 = c19n.A00.A00;
                ((C19W) ((InterfaceC89964Ho) c0m4.get())).A01.A00.get();
                if ((FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getDatabasePath("prefs_db").exists()) {
                    InterfaceC89964Ho interfaceC89964Ho = (InterfaceC89964Ho) c0m4.get();
                    TreeMap treeMap = c19n.A01;
                    C19W c19w = (C19W) interfaceC89964Ho;
                    C24750yX.A0G(treeMap, 0);
                    C02M.A05("FbSharedPreferencesDbStorage.queryLoadPrefs", 387235462);
                    try {
                        C0M4 c0m42 = c19w.A01.A00;
                        Cursor cursorQuery = ((C19X) c0m42.get()).get().query("preferences", C1ET.A00, null, null, null, null, null);
                        C24750yX.A0C(cursorQuery);
                        C02M.A00(-1319508528);
                        try {
                            C02M.A05("FbSharedPreferencesDbStorage.loadPrefsFromCursor", -514523953);
                            try {
                                try {
                                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("key");
                                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("type");
                                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("value");
                                    while (cursorQuery.moveToNext()) {
                                        String string = cursorQuery.getString(columnIndexOrThrow);
                                        if (string != null) {
                                            Object objValueOf = null;
                                            switch (cursorQuery.getInt(columnIndexOrThrow2)) {
                                                case 1:
                                                    objValueOf = cursorQuery.getString(columnIndexOrThrow3);
                                                    if (objValueOf == null) {
                                                        treeMap.put(string, objValueOf);
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                case 2:
                                                    objValueOf = Boolean.valueOf(cursorQuery.getInt(columnIndexOrThrow3) != 0);
                                                    if (objValueOf == null) {
                                                    }
                                                    break;
                                                case 3:
                                                    objValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow3));
                                                    if (objValueOf == null) {
                                                    }
                                                    break;
                                                case 4:
                                                    objValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow3));
                                                    if (objValueOf == null) {
                                                    }
                                                    break;
                                                case 5:
                                                    objValueOf = Float.valueOf(cursorQuery.getFloat(columnIndexOrThrow3));
                                                    if (objValueOf == null) {
                                                    }
                                                    break;
                                                case 6:
                                                    objValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow3));
                                                    if (objValueOf == null) {
                                                    }
                                                    break;
                                                case 7:
                                                    try {
                                                        byte[] blob = cursorQuery.getBlob(columnIndexOrThrow3);
                                                        C24750yX.A0C(blob);
                                                        gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(blob));
                                                        bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, "UTF-8"));
                                                        sbA0k = AnonymousClass001.A0k();
                                                    } catch (IOException unused) {
                                                        break;
                                                    }
                                                    while (true) {
                                                        String line = bufferedReader.readLine();
                                                        if (line == null) {
                                                            gZIPInputStream.close();
                                                            objValueOf = C24750yX.A03(sbA0k);
                                                            treeMap.put(string, objValueOf);
                                                            break;
                                                        } else {
                                                            sbA0k.append(line);
                                                        }
                                                    }
                                                case 8:
                                                    objValueOf = "__x";
                                                    treeMap.put(string, objValueOf);
                                                    break;
                                            }
                                        }
                                    }
                                    i = 1718464179;
                                } catch (SQLiteDatabaseCorruptException e) {
                                    C273418w.A06(c19w.A02).softReport("fbsharedprefs_db_corrupted_on_load", "Database was reported as malformed when loading prefs. Attempting to clear the DB.", e);
                                    ((C19X) c0m42.get()).ANY();
                                    i = 910777069;
                                } catch (IllegalStateException e2) {
                                    C273418w.A06(c19w.A02).softReport("fbsharedprefs_db_illegal_state_on_load", "Database was reported as containing bad key values. Attempting to clear the DB.", e2);
                                    ((C19X) c0m42.get()).ANY();
                                    i = 917065858;
                                }
                                C02M.A00(i);
                                cursorQuery.close();
                                A01(this).A04 = new C1F5(this);
                                ReentrantLock reentrantLock = A01(this).A0C;
                                reentrantLock.lock();
                                try {
                                    if (!EndToEnd.isRunningEndToEndTest()) {
                                        HashMap mapA0w = AnonymousClass001.A0w();
                                        if (EndToEnd.isRunningEndToEndTest()) {
                                            String strA01 = EndToEnd.A01("fb.e2e.sandbox_override", true, false);
                                            if (strA01 != null && !strA01.equals("")) {
                                                String strA012 = C3G8.A04.A01();
                                                C24750yX.A0C(strA012);
                                                C4JC c4jcA06 = AbstractC28041Cc.A04.A06(C24750yX.A05(strA012, 1, strA012.length()));
                                                C24750yX.A0C(c4jcA06);
                                                String str = String.format("Using domain override: %s", Arrays.copyOf(new Object[]{strA01}, 1));
                                                C24750yX.A0C(str);
                                                Log.w(AnonymousClass000.A00(95), str);
                                                mapA0w.put(C1E9.A0e, strA01);
                                                mapA0w.put(c4jcA06, false);
                                            }
                                            Map mapA02 = EndToEnd.A02();
                                            C24750yX.A0C(mapA02);
                                            if (!mapA02.isEmpty()) {
                                                Iterator itA0v = C18O.A0v(mapA02);
                                                while (itA0v.hasNext()) {
                                                    String strA0h = AnonymousClass001.A0h(itA0v);
                                                    JSONObject jSONObject = (JSONObject) mapA02.get(strA0h);
                                                    if (jSONObject != null) {
                                                        try {
                                                            String string2 = jSONObject.getString("type");
                                                            String string3 = jSONObject.getString("value");
                                                            if (string2 != null && string3 != null) {
                                                                C28051Cd c28051Cd = AbstractC28041Cc.A04;
                                                                C24750yX.A0F(strA0h);
                                                                C4JC c4jcA062 = c28051Cd.A06(C24750yX.A05(strA0h, 1, strA0h.length()));
                                                                C24750yX.A0C(c4jcA062);
                                                                switch (string2.hashCode()) {
                                                                    case -1808118735:
                                                                        if (!string2.equals("String")) {
                                                                            break;
                                                                        } else {
                                                                            mapA0w.put(c4jcA062, string3);
                                                                            break;
                                                                        }
                                                                    case -672261858:
                                                                        if (!string2.equals("Integer")) {
                                                                            break;
                                                                        } else {
                                                                            AnonymousClass001.A1E(c4jcA062, mapA0w, Integer.parseInt(string3));
                                                                            break;
                                                                        }
                                                                    case 2374300:
                                                                        if (!string2.equals("Long")) {
                                                                            break;
                                                                        } else {
                                                                            mapA0w.put(c4jcA062, C18O.A0c(string3));
                                                                            break;
                                                                        }
                                                                    case 1729365000:
                                                                        if (!string2.equals("Boolean")) {
                                                                            break;
                                                                        } else {
                                                                            mapA0w.put(c4jcA062, Boolean.valueOf(Boolean.parseBoolean(string3)));
                                                                            break;
                                                                        }
                                                                    case 2052876273:
                                                                        if (!string2.equals("Double")) {
                                                                            break;
                                                                        } else {
                                                                            mapA0w.put(c4jcA062, Double.valueOf(Double.parseDouble(string3)));
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        } catch (JSONException e3) {
                                                            C18960nH.A0Q("FbSharedPreferenceE2ETestUtil", e3, "Failed to override shared preference for E2E tests");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        A05(this, mapA0w, C18170lm.A00, true, true, true);
                                        arrayList = this.A00;
                                        if (arrayList != null) {
                                            Iterator it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                C69883Hx c69883Hx = (C69883Hx) it.next();
                                                A05(this, c69883Hx.A00, c69883Hx.A01, c69883Hx.A02, true, true);
                                            }
                                        }
                                        this.A00 = null;
                                        this.A0D = true;
                                        reentrantLock.unlock();
                                        C02M.A00(-462123541);
                                        if (this.A09.isEmpty()) {
                                            ((Executor) this.A03.A00.get()).execute(new Runnable() { // from class: X.3tc
                                                public static final String __redex_internal_original_name = "FbSharedPreferencesImpl$initialize$2";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Queue queue = this.A00.A09;
                                                    while (true) {
                                                        Runnable runnable = (Runnable) queue.poll();
                                                        if (runnable == null) {
                                                            return;
                                                        } else {
                                                            runnable.run();
                                                        }
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    arrayList = this.A00;
                                    if (arrayList != null) {
                                    }
                                    this.A00 = null;
                                    this.A0D = true;
                                    reentrantLock.unlock();
                                    C02M.A00(-462123541);
                                    if (this.A09.isEmpty()) {
                                    }
                                } catch (Throwable th) {
                                    reentrantLock.unlock();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                C02M.A00(-485004559);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                C0GM.A00(cursorQuery, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        C02M.A00(1850564159);
                        throw th5;
                    }
                } else {
                    A01(this).A04 = new C1F5(this);
                    ReentrantLock reentrantLock2 = A01(this).A0C;
                    reentrantLock2.lock();
                    if (!EndToEnd.isRunningEndToEndTest()) {
                    }
                }
            } catch (Throwable th6) {
                C02M.A00(410779855);
                throw th6;
            }
        }
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public void CmV(Runnable runnable) {
        if (!this.A0B.getAndSet(true)) {
            ((Executor) this.A03.A00.get()).execute(C1FF.A00);
        }
        if (this.A0D) {
            ((Executor) this.A03.A00.get()).execute(runnable);
        } else {
            this.A09.offer(runnable);
        }
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public void CmX(InterfaceC75403cz interfaceC75403cz, C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        C24750yX.A0G(interfaceC75403cz, 1);
        C19H c19h = this.A08;
        if (interfaceC75403cz instanceof C4GU) {
            c19h.A00.A00(c28051Cd, interfaceC75403cz);
        }
        if (interfaceC75403cz instanceof C1Cv) {
            c19h.A02.A00(c28051Cd, interfaceC75403cz);
        }
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public void CmY(InterfaceC75403cz interfaceC75403cz, Set set) {
        C24750yX.A0G(set, 0);
        C24750yX.A0G(interfaceC75403cz, 1);
        C19H c19h = this.A08;
        synchronized (c19h) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                C28051Cd c28051Cd = (C28051Cd) it.next();
                if (interfaceC75403cz instanceof C4GU) {
                    c19h.A00.A00(c28051Cd, interfaceC75403cz);
                }
                if (interfaceC75403cz instanceof C1Cv) {
                    c19h.A02.A00(c28051Cd, interfaceC75403cz);
                }
            }
        }
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public void CmZ(InterfaceC75403cz interfaceC75403cz, C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        C24750yX.A0G(interfaceC75403cz, 1);
        C19H c19h = this.A08;
        if (interfaceC75403cz instanceof C4GU) {
            c19h.A01.A00(c28051Cd, interfaceC75403cz);
        }
        if (interfaceC75403cz instanceof C1Cv) {
            c19h.A03.A00(c28051Cd, interfaceC75403cz);
        }
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public void DH1(InterfaceC75403cz interfaceC75403cz, C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        C24750yX.A0G(interfaceC75403cz, 1);
        C19H c19h = this.A08;
        if (interfaceC75403cz instanceof C4GU) {
            c19h.A00.A01(c28051Cd, interfaceC75403cz);
        }
        if (interfaceC75403cz instanceof C1Cv) {
            c19h.A02.A01(c28051Cd, interfaceC75403cz);
        }
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public void DH2(InterfaceC75403cz interfaceC75403cz, Set set) {
        C24750yX.A0G(set, 0);
        C24750yX.A0G(interfaceC75403cz, 1);
        C19H c19h = this.A08;
        for (Object obj : set) {
            if (interfaceC75403cz instanceof C4GU) {
                c19h.A00.A01(obj, interfaceC75403cz);
            }
            if (interfaceC75403cz instanceof C1Cv) {
                c19h.A02.A01(obj, interfaceC75403cz);
            }
        }
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public void DH3(InterfaceC75403cz interfaceC75403cz, C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        C24750yX.A0G(interfaceC75403cz, 1);
        C19H c19h = this.A08;
        if (interfaceC75403cz instanceof C4GU) {
            c19h.A01.A01(c28051Cd, interfaceC75403cz);
        }
        if (interfaceC75403cz instanceof C1Cv) {
            c19h.A03.A01(c28051Cd, interfaceC75403cz);
        }
    }

    @Override // com.facebook.prefs.shared.FbSharedPreferences
    public C48c edit() {
        return new C30731Pi(this);
    }
}
