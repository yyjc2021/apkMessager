package p000X;

import com.facebook.common.util.TriState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;

/* renamed from: X.19N */
/* loaded from: classes2.dex */
public final class C19N implements C48N {
    public final C273418w A00 = C273518x.A00(65670);
    public final ReentrantReadWriteLock A02 = new ReentrantReadWriteLock(true);
    public final TreeMap A01 = new TreeMap();

    public final LinkedHashMap A00(Function1 function1) {
        ReentrantReadWriteLock.ReadLock lock = this.A02.readLock();
        lock.lock();
        try {
            TreeMap treeMap = this.A01;
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA10 = AnonymousClass001.A10(treeMap);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                if (AnonymousClass001.A1U(function1.invoke(entryA13))) {
                    linkedHashMapA10.put(entryA13.getKey(), entryA13.getValue());
                }
            }
            return linkedHashMapA10;
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.C48N
    public boolean AI3(C28051Cd c28051Cd) {
        ReentrantReadWriteLock.ReadLock lock = this.A02.readLock();
        lock.lock();
        try {
            return this.A01.containsKey(c28051Cd.A01());
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.C48N
    public Object AWL(C28051Cd c28051Cd) {
        ReentrantReadWriteLock.ReadLock lock = this.A02.readLock();
        lock.lock();
        try {
            return this.A01.get(c28051Cd.A01());
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.C48N
    public boolean Ac7(C28051Cd c28051Cd, boolean z) {
        Boolean bool;
        Object objAWL = AWL(c28051Cd);
        return (!(objAWL instanceof Boolean) || (bool = (Boolean) objAWL) == null) ? z : bool.booleanValue();
    }

    @Override // p000X.C48N
    public TriState AcA(C28051Cd c28051Cd) {
        Object objAWL = AWL(c28051Cd);
        return TriState.valueOf(objAWL instanceof Boolean ? (Boolean) objAWL : null);
    }

    @Override // p000X.C48N
    public double AkL(C28051Cd c28051Cd, double d) {
        Number number;
        Object objAWL = AWL(c28051Cd);
        return (!(objAWL instanceof Double) || (number = (Number) objAWL) == null) ? d : number.doubleValue();
    }

    @Override // p000X.C48N
    public TreeMap AmS(C28051Cd c28051Cd) {
        TreeMap treeMap = new TreeMap();
        ReentrantReadWriteLock.ReadLock lock = this.A02.readLock();
        lock.lock();
        try {
            SortedMap sortedMapTailMap = this.A01.tailMap(c28051Cd.A01());
            C24750yX.A0C(sortedMapTailMap);
            for (Map.Entry entry : sortedMapTailMap.entrySet()) {
                Object key = entry.getKey();
                C24750yX.A0C(key);
                String str = (String) key;
                String strA01 = c28051Cd.A01();
                C24750yX.A0C(strA01);
                C24750yX.A0G(str, 0);
                if (str.startsWith(strA01)) {
                    Object key2 = entry.getKey();
                    C24750yX.A0C(key2);
                    treeMap.put(new C28051Cd((String) key2), entry.getValue());
                }
            }
            return treeMap;
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.C48N
    public float Ap8(C28051Cd c28051Cd, float f) {
        Number number;
        Object objAWL = AWL(c28051Cd);
        return (!(objAWL instanceof Float) || (number = (Number) objAWL) == null) ? f : number.floatValue();
    }

    @Override // p000X.C48N
    public int Atr(C28051Cd c28051Cd, int i) {
        Number number;
        Object objAWL = AWL(c28051Cd);
        return (!(objAWL instanceof Integer) || (number = (Number) objAWL) == null) ? i : number.intValue();
    }

    @Override // p000X.C48N
    public Set AvC(C28051Cd c28051Cd) {
        Set setKeySet = AmS(c28051Cd).keySet();
        C24750yX.A0C(setKeySet);
        return setKeySet;
    }

    @Override // p000X.C48N
    public long AxM(C28051Cd c28051Cd, long j) {
        Number number;
        Object objAWL = AWL(c28051Cd);
        return (!(objAWL instanceof Long) || (number = (Number) objAWL) == null) ? j : number.longValue();
    }

    @Override // p000X.C48N
    public String BGP(C28051Cd c28051Cd, String str) {
        String str2;
        Object objAWL = AWL(c28051Cd);
        return (!(objAWL instanceof String) || (str2 = (String) objAWL) == null) ? str : str2;
    }

    @Override // p000X.C48N
    public String BGQ(C28051Cd c28051Cd) {
        Object objAWL = AWL(c28051Cd);
        if (objAWL instanceof String) {
            return (String) objAWL;
        }
        return null;
    }
}
