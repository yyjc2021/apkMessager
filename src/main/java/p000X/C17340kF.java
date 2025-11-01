package p000X;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.0kF */
/* loaded from: classes.dex */
public class C17340kF {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public final int A06;
    public final LinkedHashMap A07;

    /* JADX WARN: Code restructure failed: missing block: B:65:0x005f, code lost:
    
        throw p000X.AnonymousClass001.A0P(p000X.AbstractC10760Rg.A0Z(p000X.AnonymousClass001.A0Y(r5), ".sizeOf() is reporting inconsistent results!"));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C17340kF c17340kF, int i) {
        Object key;
        Object value;
        synchronized (c17340kF) {
            if (c17340kF.A02 <= i) {
                return;
            }
            int i2 = 0;
            while (true) {
                synchronized (c17340kF) {
                    int i3 = c17340kF.A02;
                    if (i3 < 0) {
                        break;
                    }
                    LinkedHashMap linkedHashMap = c17340kF.A07;
                    if (linkedHashMap.isEmpty() && i3 != 0) {
                        break;
                    }
                    if ((i2 >= 0 && i3 <= i) || linkedHashMap.isEmpty()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                    key = entry.getKey();
                    value = entry.getValue();
                    linkedHashMap.remove(key);
                    c17340kF.A02--;
                    c17340kF.A00++;
                    i2++;
                }
                c17340kF.A07(key, value, true);
            }
        }
    }

    public final synchronized int A01() {
        return this.A07.size();
    }

    public final synchronized int A02() {
        return this.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0043 A[Catch: all -> 0x0077, TryCatch #0 {, blocks: (B:73:0x003d, B:80:0x0075, B:75:0x0043, B:77:0x0049, B:78:0x0070), top: B:93:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(Object obj, Object obj2) {
        LinkedHashMap linkedHashMap;
        Object objPut;
        Object key;
        Object value;
        if (obj == null || obj2 == null) {
            throw AnonymousClass001.A0R("key == null || value == null");
        }
        synchronized (this) {
            this.A05++;
            this.A02++;
            linkedHashMap = this.A07;
            objPut = linkedHashMap.put(obj, obj2);
            if (objPut != null) {
                this.A02--;
            }
        }
        if (objPut != null) {
            A07(obj, objPut, false);
        }
        int i = this.A01;
        int i2 = this.A06;
        A00(this, i);
        synchronized (this) {
            if (linkedHashMap.size() <= i2) {
                return objPut;
            }
            int i3 = 0;
            while (true) {
                synchronized (this) {
                    if (i3 >= 0) {
                        if (linkedHashMap.size() <= i2) {
                            break;
                        }
                        if (linkedHashMap.isEmpty()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                        key = entry.getKey();
                        value = entry.getValue();
                        linkedHashMap.remove(key);
                        this.A02--;
                        this.A00++;
                        i3++;
                    }
                }
                A07(key, value, true);
            }
            return objPut;
        }
    }

    public final synchronized LinkedHashMap A06() {
        return new LinkedHashMap(this.A07);
    }

    public final synchronized String toString() {
        int i;
        int i2;
        int i3;
        i = this.A03;
        i2 = this.A04;
        i3 = i2 + i;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.A01), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3 != 0 ? (i * 100) / i3 : 0));
    }

    public final Object A03(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0R("key == null");
        }
        synchronized (this) {
            Object obj2 = this.A07.get(obj);
            if (obj2 != null) {
                this.A03++;
                return obj2;
            }
            this.A04++;
            return null;
        }
    }

    public final Object A04(Object obj) {
        Object objRemove;
        if (obj == null) {
            throw AnonymousClass001.A0R("key == null");
        }
        synchronized (this) {
            objRemove = this.A07.remove(obj);
            if (objRemove != null) {
                this.A02--;
            }
        }
        if (objRemove != null) {
            A07(obj, objRemove, false);
        }
        return objRemove;
    }

    public C17340kF(int i) {
        if (i <= 0) {
            throw AnonymousClass001.A0L("maxEntries <= 0");
        }
        this.A01 = Integer.MAX_VALUE;
        this.A06 = i;
        this.A07 = new LinkedHashMap(0, 0.75f, true);
    }

    public void A07(Object obj, Object obj2, boolean z) {
    }
}
