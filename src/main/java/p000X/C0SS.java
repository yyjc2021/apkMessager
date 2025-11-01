package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0SS */
/* loaded from: classes.dex */
public class C0SS {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public final C0AE A06;
    public final C0AD A07;

    public final Object A03(Object obj) {
        C24750yX.A0G(obj, 0);
        synchronized (this.A06) {
            Object obj2 = this.A07.A00.get(obj);
            if (obj2 != null) {
                this.A01++;
                return obj2;
            }
            this.A03++;
            return null;
        }
    }

    public final void A04(Object obj) {
        Object objRemove;
        synchronized (this.A06) {
            objRemove = this.A07.A00.remove(obj);
            if (objRemove != null) {
                this.A05 -= A00(obj, objRemove);
            }
        }
        if (objRemove != null) {
            A06(obj, objRemove, false);
        }
    }

    public final void A05(Object obj, Object obj2) {
        Object objPut;
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, 1);
        synchronized (this.A06) {
            this.A04++;
            this.A05 += A00(obj, obj2);
            objPut = this.A07.A00.put(obj, obj2);
            if (objPut != null) {
                this.A05 -= A00(obj, objPut);
            }
        }
        if (objPut != null) {
            A06(obj, objPut, false);
        }
        A01(this, this.A02);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0056, code lost:
    
        throw p000X.AnonymousClass001.A0P("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C0SS c0ss, int i) {
        Object key;
        Object value;
        while (true) {
            synchronized (c0ss.A06) {
                int i2 = c0ss.A05;
                if (i2 < 0) {
                    break;
                }
                LinkedHashMap linkedHashMap = c0ss.A07.A00;
                if (linkedHashMap.isEmpty() && i2 != 0) {
                    break;
                }
                if (i2 > i && !linkedHashMap.isEmpty()) {
                    Set setEntrySet = linkedHashMap.entrySet();
                    C24750yX.A0C(setEntrySet);
                    Map.Entry entry = (Map.Entry) AbstractC12100Xa.A0O(setEntrySet);
                    if (entry == null) {
                        break;
                    }
                    key = entry.getKey();
                    value = entry.getValue();
                    C24750yX.A0G(key, 0);
                    linkedHashMap.remove(key);
                    c0ss.A05 -= c0ss.A00(key, value);
                    c0ss.A00++;
                } else {
                    break;
                }
            }
            c0ss.A06(key, value, true);
        }
    }

    public String toString() {
        String strA0e;
        synchronized (this.A06) {
            int i = this.A01;
            int i2 = this.A03;
            int i3 = i2 + i;
            int i4 = i3 != 0 ? (i * 100) / i3 : 0;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("LruCache[maxSize=");
            sbA0k.append(this.A02);
            sbA0k.append(",hits=");
            sbA0k.append(i);
            sbA0k.append(",misses=");
            sbA0k.append(i2);
            sbA0k.append(",hitRate=");
            sbA0k.append(i4);
            strA0e = AnonymousClass001.A0e("%]", sbA0k);
        }
        return strA0e;
    }

    public C0SS(int i) {
        this.A02 = i;
        if (i <= 0) {
            THX.A00("maxSize <= 0");
            throw C0RU.createAndThrow();
        }
        this.A07 = new C0AD(0);
        this.A06 = new C0AE();
    }

    private final int A00(Object obj, Object obj2) {
        int iA02 = A02(obj, obj2);
        if (iA02 >= 0) {
            return iA02;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Negative size: ");
        sbA0k.append(obj);
        sbA0k.append('=');
        String strA0b = AnonymousClass001.A0b(obj2, sbA0k);
        C24750yX.A0G(strA0b, 0);
        throw AnonymousClass001.A0P(strA0b);
    }

    public void A06(Object obj, Object obj2, boolean z) {
    }

    public int A02(Object obj, Object obj2) {
        return 1;
    }
}
