package p000X;

import com.facebook.common.util.TriState;
import com.facebook.perf.background.BackgroundStartupDetector;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.3T2 */
/* loaded from: classes2.dex */
public final class C3T2 implements C48N {
    public C3BR A00;
    public final C273418w A02 = C273518x.A00(65666);
    public final C273418w A03 = C273518x.A00(65750);
    public final C273418w A01 = C273518x.A00(68421);
    public final ReentrantLock A06 = new ReentrantLock();
    public final ReentrantLock A05 = new ReentrantLock();
    public final Map A04 = Collections.synchronizedMap(C18N.A10());

    public static InterfaceC056402f A00(C4JC c4jc, C3T2 c3t2) {
        c4jc.A01();
        Map map = c3t2.A04;
        C24750yX.A0B(map);
        map.put(c4jc.A01(), true);
        return A01(c3t2).A00;
    }

    public static final C3BR A01(C3T2 c3t2) {
        LinkedHashMap linkedHashMapA10;
        C3BR c3br = c3t2.A00;
        if (c3br != null) {
            return c3br;
        }
        ReentrantLock reentrantLock = c3t2.A06;
        reentrantLock.lock();
        try {
            C3BR c3br2 = c3t2.A00;
            if (c3br2 == null) {
                InterfaceC056402f interfaceC056402fA00 = ((C056302e) C272118f.A01(66309)).A00("fbsharedprefs_startup_cache");
                String string = interfaceC056402fA00.getString("__keys", null);
                if (string == null) {
                    linkedHashMapA10 = C18N.A10();
                } else {
                    try {
                        Charset charset = StandardCharsets.UTF_8;
                        C24750yX.A0D(charset);
                        byte[] bytes = string.getBytes(charset);
                        C24750yX.A0C(bytes);
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                        try {
                            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                            try {
                                int i = dataInputStream.readInt();
                                linkedHashMapA10 = new LinkedHashMap(i);
                                for (int i2 = 0; i2 < i; i2++) {
                                    linkedHashMapA10.put(dataInputStream.readUTF(), AnonymousClass001.A0K());
                                }
                                dataInputStream.close();
                                byteArrayInputStream.close();
                            } finally {
                            }
                        } finally {
                        }
                    } catch (IOException e) {
                        C18960nH.A0H("FbSharedPreferencesStartupCache", "Failed to decode keys", e);
                        linkedHashMapA10 = C18N.A10();
                    }
                }
                HashSet hashSetA02 = A02(linkedHashMapA10);
                c3br2 = new C3BR();
                c3br2.A00 = interfaceC056402fA00;
                c3br2.A01 = linkedHashMapA10;
                c3br2.A02 = hashSetA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3t2.A00 = c3br2;
            }
            return c3br2;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final HashSet A02(Map map) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            if (AbstractC18140lj.A0d(strA0h, "p:", false)) {
                String strSubstring = strA0h.substring(2);
                C24750yX.A0C(strSubstring);
                hashSetA0x.add(strSubstring);
            }
        }
        return hashSetA0x;
    }

    public static final void A03(C06F c06f, Object obj, String str) {
        Object objValueOf;
        if (obj == null) {
            c06f.A07(str);
            return;
        }
        if (obj instanceof String) {
            c06f.A0A(str, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            c06f.A0C(str, AnonymousClass001.A1U(obj));
            return;
        }
        if (obj instanceof Integer) {
            c06f.A08(str, AnonymousClass001.A01(obj));
            return;
        }
        if (obj instanceof Long) {
            c06f.A09(str, AnonymousClass001.A07(obj));
            return;
        }
        if (obj instanceof Float) {
            float fA00 = C18N.A00(obj);
            C24750yX.A0G(str, 0);
            C06F.A03(c06f);
            objValueOf = Float.valueOf(fA00);
        } else {
            if (!(obj instanceof Double)) {
                C18960nH.A0N("FbSharedPreferencesStartupCache", "Dropping unsupported %s value for %s", AnonymousClass001.A0Y(obj), str);
                return;
            }
            double dDoubleValue = ((Number) obj).doubleValue();
            C24750yX.A0G(str, 0);
            C06F.A03(c06f);
            objValueOf = Double.valueOf(dDoubleValue);
        }
        c06f.A00.put(str, objValueOf);
    }

    public static final boolean A04(Object obj, long j) {
        if (obj != null && !(obj instanceof Boolean) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Double)) {
            if (!(obj instanceof String)) {
                return false;
            }
            if (j > 0 && ((String) obj).length() > j) {
                return false;
            }
        }
        return true;
    }

    public final void A05() {
        String string;
        if (!C24620yF.A02(BackgroundStartupDetector._coldStartMode)) {
            this.A04.clear();
            return;
        }
        C0M4 c0m4 = this.A01.A00;
        int i = ((C02P) C273418w.A0D(((C19A) c0m4.get()).A00)).ordinal() == 1 ? 100 : 0;
        ReentrantLock reentrantLock = this.A05;
        reentrantLock.lock();
        try {
            C0M4 c0m42 = this.A03.A00;
            ((C0Js) c0m42.get()).now();
            Iterator itA0t = C18O.A0t(A01(this).A01);
            while (itA0t.hasNext()) {
                String str = (String) C18N.A0o(itA0t);
                Map map = this.A04;
                if (map.size() > i) {
                    break;
                } else {
                    C18N.A1O(str, true, map);
                }
            }
            C06F c06fAQD = A01(this).A00.AQD();
            c06fAQD.A06();
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            long j = ((C02P) C273418w.A0D(((C19A) c0m4.get()).A00)).ordinal() == 1 ? C16320gt.A01(C18N.A0D()).A29 : 0L;
            Map map2 = this.A04;
            C24750yX.A0B(map2);
            synchronized (map2) {
                Iterator itA0v = C18O.A0v(map2);
                while (itA0v.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itA0v);
                    C24750yX.A0F(strA0h);
                    if (AbstractC18140lj.A0d(strA0h, "p:", false)) {
                        String strSubstring = strA0h.substring(2);
                        C24750yX.A0C(strSubstring);
                        TreeMap treeMapAmS = ((C19N) C273418w.A0D(this.A02)).AmS(new C28051Cd(strSubstring));
                        if (hashSetA0x.size() + treeMapAmS.size() > i) {
                            treeMapAmS.size();
                        } else {
                            if (!treeMapAmS.isEmpty()) {
                                Iterator itA10 = AnonymousClass001.A10(treeMapAmS);
                                while (itA10.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                    C4JC c4jc = (C4JC) entryA13.getKey();
                                    Object value = entryA13.getValue();
                                    C24750yX.A0C(c4jc.A01());
                                    if (!A04(value, j)) {
                                        break;
                                    }
                                }
                            }
                            treeMapAmS.size();
                            C18N.A1O(strA0h, true, linkedHashMapA10);
                            Iterator itA102 = AnonymousClass001.A10(treeMapAmS);
                            while (itA102.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                C28051Cd c28051Cd = (C28051Cd) entryA132.getKey();
                                Object value2 = entryA132.getValue();
                                String strA01 = c28051Cd.A01();
                                C24750yX.A0C(strA01);
                                if (hashSetA0x.add(strA01)) {
                                    hashSetA0x.size();
                                    A03(c06fAQD, value2, strA01);
                                }
                            }
                        }
                    } else {
                        Object objAWL = ((C19N) C273418w.A0D(this.A02)).AWL(new C28051Cd(strA0h));
                        if (A04(objAWL, j)) {
                            C18N.A1O(strA0h, true, linkedHashMapA10);
                            if (hashSetA0x.add(strA0h)) {
                                hashSetA0x.size();
                                A03(c06fAQD, objAWL, strA0h);
                            }
                        }
                    }
                    if (hashSetA0x.size() >= i) {
                        break;
                    }
                }
                map2.clear();
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        dataOutputStream.writeInt(linkedHashMapA10.size());
                        Iterator itA0t2 = C18O.A0t(linkedHashMapA10);
                        while (itA0t2.hasNext()) {
                            dataOutputStream.writeUTF((String) C18N.A0o(itA0t2));
                        }
                        string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        C24750yX.A0C(string);
                        dataOutputStream.close();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } finally {
                }
            } catch (IOException e) {
                C18960nH.A0H("FbSharedPreferencesStartupCache", "Failed to encode keys", e);
                string = "";
            }
            c06fAQD.A0A("__keys", string);
            c06fAQD.A05();
            InterfaceC056402f interfaceC056402f = A01(this).A00;
            HashSet hashSetA02 = A02(linkedHashMapA10);
            C24750yX.A0G(interfaceC056402f, 1);
            C3BR c3br = new C3BR();
            c3br.A00 = interfaceC056402f;
            c3br.A01 = linkedHashMapA10;
            c3br.A02 = hashSetA02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00 = c3br;
            ((C0Js) c0m42.get()).now();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void A06(Collection collection, Map map, boolean z) {
        if (map.isEmpty() && collection.isEmpty()) {
            return;
        }
        C06F c06fAQD = A01(this).A00.AQD();
        ReentrantLock reentrantLock = this.A05;
        reentrantLock.lock();
        try {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C28051Cd c28051Cd = (C28051Cd) entryA13.getKey();
                Object value = entryA13.getValue();
                if (A07(c28051Cd, false)) {
                    c28051Cd.A01();
                    C24750yX.A0F(c06fAQD);
                    String strA01 = c28051Cd.A01();
                    C24750yX.A0C(strA01);
                    A03(c06fAQD, value, strA01);
                }
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                C28051Cd c28051Cd2 = (C28051Cd) it.next();
                if (A07(c28051Cd2, false)) {
                    c28051Cd2.A01();
                    C24750yX.A0F(c06fAQD);
                    String strA012 = c28051Cd2.A01();
                    C24750yX.A0C(strA012);
                    c06fAQD.A07(strA012);
                }
            }
            if (z) {
                c06fAQD.A0D();
            } else {
                c06fAQD.A05();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean A07(C28051Cd c28051Cd, boolean z) {
        C24750yX.A0G(c28051Cd, 0);
        C3BR c3brA01 = A01(this);
        if (z) {
            return c3brA01.A02.contains(c28051Cd.A01());
        }
        if (c3brA01.A01.containsKey(c28051Cd.A01())) {
            return true;
        }
        Set set = A01(this).A02;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                String strA01 = c28051Cd.A01();
                C24750yX.A0C(strA01);
                if (C24750yX.A0W(strA0h, 1, strA01)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.C48N
    public boolean AI3(C28051Cd c28051Cd) {
        return A00(c28051Cd, this).contains(c28051Cd.A01());
    }

    @Override // p000X.C48N
    public Object AWL(C28051Cd c28051Cd) {
        return A00(c28051Cd, this).AYZ().get(c28051Cd.A01());
    }

    @Override // p000X.C48N
    public boolean Ac7(C28051Cd c28051Cd, boolean z) {
        return A00(c28051Cd, this).getBoolean(c28051Cd.A01(), z);
    }

    @Override // p000X.C48N
    public TriState AcA(C28051Cd c28051Cd) {
        return A00(c28051Cd, this).contains(c28051Cd.A01()) ? TriState.UNSET : TriState.valueOf(A01(this).A00.getBoolean(c28051Cd.A01(), false));
    }

    @Override // p000X.C48N
    public double AkL(C28051Cd c28051Cd, double d) {
        return A00(c28051Cd, this).AkM(c28051Cd.A01(), d);
    }

    @Override // p000X.C48N
    public TreeMap AmS(C28051Cd c28051Cd) {
        c28051Cd.A01();
        Map map = this.A04;
        C24750yX.A0B(map);
        map.put(AbstractC10760Rg.A0Z("p:", c28051Cd.A01()), AnonymousClass001.A0K());
        String strA01 = c28051Cd.A01();
        C24750yX.A0C(strA01);
        TreeMap treeMap = new TreeMap();
        Iterator itA10 = AnonymousClass001.A10(A01(this).A00.AYZ());
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            C24750yX.A0F(strA0j);
            C24750yX.A0G(strA0j, 0);
            if (strA0j.startsWith(strA01)) {
                treeMap.put(new C28051Cd(strA0j), value);
            }
        }
        return treeMap;
    }

    @Override // p000X.C48N
    public float Ap8(C28051Cd c28051Cd, float f) {
        return A00(c28051Cd, this).getFloat(c28051Cd.A01(), f);
    }

    @Override // p000X.C48N
    public int Atr(C28051Cd c28051Cd, int i) {
        return A00(c28051Cd, this).getInt(c28051Cd.A01(), i);
    }

    @Override // p000X.C48N
    public Set AvC(C28051Cd c28051Cd) {
        c28051Cd.A01();
        Map map = this.A04;
        C24750yX.A0B(map);
        map.put(AbstractC10760Rg.A0Z("p:", c28051Cd.A01()), AnonymousClass001.A0K());
        String strA01 = c28051Cd.A01();
        C24750yX.A0C(strA01);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator itA0t = C18O.A0t(A01(this).A00.AYZ());
        while (itA0t.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0t);
            C24750yX.A0F(strA0h);
            C24750yX.A0G(strA0h, 0);
            if (strA0h.startsWith(strA01)) {
                hashSetA0x.add(new C28051Cd(strA0h));
            }
        }
        return hashSetA0x;
    }

    @Override // p000X.C48N
    public long AxM(C28051Cd c28051Cd, long j) {
        return A00(c28051Cd, this).getLong(c28051Cd.A01(), j);
    }

    @Override // p000X.C48N
    public String BGP(C28051Cd c28051Cd, String str) {
        c28051Cd.A01();
        Map map = this.A04;
        C24750yX.A0B(map);
        C18N.A1O(c28051Cd.A01(), true, map);
        String string = A01(this).A00.getString(c28051Cd.A01(), str);
        C24750yX.A0C(string);
        return string;
    }

    @Override // p000X.C48N
    public String BGQ(C28051Cd c28051Cd) {
        return A00(c28051Cd, this).getString(c28051Cd.A01(), null);
    }
}
