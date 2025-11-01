package p000X;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.20I, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C20I {
    public static final C20J A0A = new C20J();
    public C20K A00;
    public Map A01;
    public final HashSet A02;
    public final Map A03;
    public final Map A04;
    public final Map A05;
    public final Map A06;
    public final Map A07;
    public final Map A08;
    public final Map A09;

    public C20I(C20I c20i) {
        Map map;
        C20K c20k = c20i != null ? c20i.A00 : new C20K();
        this.A06 = new HashMap(4);
        this.A04 = new HashMap(4);
        this.A05 = new HashMap();
        this.A03 = new HashMap(4);
        this.A07 = new HashMap();
        this.A02 = new HashSet();
        this.A09 = new HashMap();
        this.A08 = new HashMap();
        this.A00 = c20k;
        if (c20i != null) {
            synchronized (c20i) {
                Map map2 = c20i.A06;
                Map map3 = this.A06;
                for (Map.Entry entry : map2.entrySet()) {
                    map3.put(entry.getKey(), AbstractC12100Xa.A0g((List) entry.getValue()));
                }
                Map map4 = c20i.A03;
                Map map5 = this.A03;
                for (Map.Entry entry2 : map4.entrySet()) {
                    map5.put(entry2.getKey(), (List) entry2.getValue());
                }
                Map map6 = c20i.A08;
                Map map7 = this.A08;
                for (Map.Entry entry3 : map6.entrySet()) {
                    map7.put(entry3.getKey(), (List) entry3.getValue());
                }
                Map map8 = c20i.A09;
                Map map9 = this.A09;
                for (Map.Entry entry4 : map8.entrySet()) {
                    map9.put(entry4.getKey(), AbstractC12100Xa.A0g((List) entry4.getValue()));
                }
                Map map10 = c20i.A04;
                Map map11 = this.A04;
                for (Map.Entry entry5 : map10.entrySet()) {
                    map11.put(entry5.getKey(), AbstractC12100Xa.A0g((List) entry5.getValue()));
                }
            }
            synchronized (c20i) {
                map = c20i.A07;
            }
            synchronized (this) {
                Map map12 = this.A07;
                map12.clear();
                map12.putAll(map);
            }
            Map mapA03 = c20i.A03();
            if (!mapA03.isEmpty()) {
                synchronized (this) {
                    this.A05.putAll(mapA03);
                }
            }
            Map map13 = c20i.A01;
            if (map13 != null) {
                synchronized (c20i) {
                    this.A01 = new HashMap(map13);
                }
            }
        }
    }

    private final void A00(Map map) {
        Object obj;
        Map map2;
        Object obj2;
        synchronized (this) {
            Map map3 = this.A06;
            if (map3.isEmpty() && this.A04.isEmpty()) {
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                List list = (List) entry.getValue();
                synchronized (this) {
                    obj = map3.get(key);
                    map2 = this.A04;
                    obj2 = map2.get(key);
                }
                List list2 = (List) obj;
                List list3 = (List) obj2;
                if (list2 == null) {
                    if (list3 != null) {
                        list3.removeAll(list);
                    }
                } else if (list2.size() == list.size()) {
                    synchronized (this) {
                        map3.remove(key);
                        map2.remove(key);
                    }
                } else {
                    list2.removeAll(list);
                    if (list3 != null) {
                        list3.removeAll(list);
                    }
                }
            }
        }
    }

    private final void A01(Map map) {
        if (map.isEmpty()) {
            return;
        }
        Map map2 = this.A09;
        if (map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Collection<?> collection = (Collection) entry.getValue();
            synchronized (this) {
                Object obj = map2.get(key);
                Collection collection2 = (Collection) obj;
                if (collection2 != null && !collection2.isEmpty()) {
                    List list = (List) obj;
                    list.removeAll(collection);
                    if (list.isEmpty()) {
                        map2.remove(key);
                    }
                }
            }
        }
    }

    public final synchronized HashSet A02() {
        HashSet hashSet;
        hashSet = new HashSet();
        hashSet.addAll(this.A03.keySet());
        hashSet.addAll(this.A06.keySet());
        hashSet.addAll(this.A09.keySet());
        hashSet.addAll(this.A08.keySet());
        return hashSet;
    }

    public final synchronized Map A03() {
        return this.A05;
    }

    public final synchronized Set A04(int i) {
        C0GJ c0gj;
        c0gj = new C0GJ();
        Iterator it = this.A03.entrySet().iterator();
        while (it.hasNext()) {
            c0gj.add(new C2JH(i, AnonymousClass001.A0j(AnonymousClass001.A13(it)), -1));
        }
        Iterator it2 = this.A06.entrySet().iterator();
        while (it2.hasNext()) {
            c0gj.add(new C2JH(i, (String) ((Map.Entry) it2.next()).getKey(), -1));
        }
        Iterator it3 = this.A09.entrySet().iterator();
        while (it3.hasNext()) {
            Iterator it4 = ((List) C18P.A0g(it3)).iterator();
            while (it4.hasNext()) {
                c0gj.add(((C5UF) it4.next()).A01);
            }
        }
        Iterator it5 = this.A08.entrySet().iterator();
        while (it5.hasNext()) {
            Iterator it6 = ((List) C18P.A0g(it5)).iterator();
            while (it6.hasNext()) {
                c0gj.add(((C5UF) it6.next()).A01);
            }
        }
        return C0MC.A04(c0gj);
    }

    public final void A05() {
        synchronized (this) {
            Map map = this.A03;
            A00(map);
            C20J.A01(this);
            Map map2 = this.A08;
            A01(map2);
            map.clear();
            map2.clear();
        }
    }

    public final void A06(C20I c20i) {
        Map map;
        Map map2;
        C24750yX.A0G(c20i, 0);
        synchronized (c20i) {
            map = c20i.A03;
        }
        A00(map);
        C20J.A01(c20i);
        synchronized (c20i) {
            map2 = c20i.A07;
        }
        synchronized (this) {
            Map map3 = this.A07;
            map3.clear();
            map3.putAll(map2);
        }
        Map mapA03 = c20i.A03();
        if (!mapA03.isEmpty()) {
            synchronized (this) {
                this.A05.putAll(mapA03);
            }
        }
        A01(c20i.A08);
    }

    public final synchronized void A07(C2IG c2ig, String str) {
        this.A02.add(str);
        this.A07.put(str, c2ig);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean A08() {
        boolean z;
        if (this.A06.isEmpty() && this.A09.isEmpty()) {
            z = false;
            if (!this.A08.isEmpty()) {
            }
        } else {
            z = true;
        }
        return z;
    }
}
