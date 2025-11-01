package p000X;

import android.app.Activity;
import android.app.Service;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.0a1 */
/* loaded from: classes.dex */
public final class C12430a1 {
    public static C12430a1 A0B;
    public int A00;
    public WeakReference A05;
    public final Object A07 = AnonymousClass001.A0S();
    public boolean A06 = false;
    public final Object A08 = AnonymousClass001.A0S();
    public final WeakHashMap A0A = new WeakHashMap();
    public final List A09 = AnonymousClass001.A0t();
    public C22750tt A02 = null;
    public C22740ts A01 = null;
    public C22770tv A04 = null;
    public C22760tu A03 = null;

    public synchronized int A03() {
        return ((WeakHashMap) this.A09.get(6)).size();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0067 A[Catch: all -> 0x00e3, TryCatch #0 {, blocks: (B:85:0x001e, B:87:0x0023, B:89:0x0029, B:91:0x0033, B:94:0x0039, B:100:0x0047, B:102:0x004d, B:106:0x005b, B:107:0x005d, B:109:0x0067, B:110:0x0078, B:116:0x0093, B:117:0x0099, B:119:0x00ac, B:118:0x009c, B:105:0x0056, B:120:0x00b0, B:122:0x00b5, B:124:0x00bb, B:126:0x00c0, B:128:0x00d4, B:130:0x00da), top: B:138:0x001c, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00b0 A[Catch: all -> 0x00e3, TryCatch #0 {, blocks: (B:85:0x001e, B:87:0x0023, B:89:0x0029, B:91:0x0033, B:94:0x0039, B:100:0x0047, B:102:0x004d, B:106:0x005b, B:107:0x005d, B:109:0x0067, B:110:0x0078, B:116:0x0093, B:117:0x0099, B:119:0x00ac, B:118:0x009c, B:105:0x0056, B:120:0x00b0, B:122:0x00b5, B:124:0x00bb, B:126:0x00c0, B:128:0x00d4, B:130:0x00da), top: B:138:0x001c, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x001e A[Catch: all -> 0x00e3, TRY_ENTER, TryCatch #0 {, blocks: (B:85:0x001e, B:87:0x0023, B:89:0x0029, B:91:0x0033, B:94:0x0039, B:100:0x0047, B:102:0x004d, B:106:0x005b, B:107:0x005d, B:109:0x0067, B:110:0x0078, B:116:0x0093, B:117:0x0099, B:119:0x00ac, B:118:0x009c, B:105:0x0056, B:120:0x00b0, B:122:0x00b5, B:124:0x00bb, B:126:0x00c0, B:128:0x00d4, B:130:0x00da), top: B:138:0x001c, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A04(Integer num, Object obj) {
        int i;
        boolean z;
        Object objA01;
        WeakReference weakReference;
        C067007p c067007p;
        Object obj2;
        C067007p c067007p2;
        Object objA012;
        Integer num2 = C0RG.A1G;
        if (num != num2) {
            this.A06 = true;
        }
        if (num == C0RG.A0C) {
            i = this.A00 + 1;
        } else {
            if (num == C0RG.A0u) {
                i = this.A00 - 1;
            }
            if (num == num2) {
                WeakReference weakReference2 = this.A05;
                if (weakReference2 == null || (obj2 = weakReference2.get()) == null || (c067007p2 = (C067007p) this.A0A.get(obj2)) == null) {
                    weakReference = new WeakReference(obj);
                    this.A05 = weakReference;
                    WeakHashMap weakHashMap = this.A0A;
                    c067007p = (C067007p) weakHashMap.get(obj);
                    if (c067007p != null) {
                        ((WeakHashMap) this.A09.get(c067007p.A00.intValue())).remove(obj);
                    }
                    ((WeakHashMap) this.A09.get(num.intValue())).put(obj, this.A07);
                    if (num != C0RG.A0j) {
                        if (c067007p != null) {
                            c067007p.A03 = false;
                            c067007p.A04 = false;
                            c067007p.A05 = false;
                            c067007p.A00 = num;
                        }
                        c067007p = new C067007p();
                        c067007p.A00 = num;
                        c067007p.A02 = null;
                        c067007p.A04 = false;
                        c067007p.A03 = false;
                        c067007p.A01 = null;
                    } else {
                        if (c067007p == null) {
                            c067007p = new C067007p();
                            c067007p.A00 = num;
                            c067007p.A02 = null;
                            c067007p.A04 = false;
                            c067007p.A03 = false;
                            c067007p.A01 = null;
                        }
                        c067007p.A00 = num;
                    }
                    weakHashMap.put(obj, c067007p);
                } else {
                    Integer num3 = c067007p2.A00;
                    boolean z2 = obj2 == obj;
                    int iCompareTo = num.compareTo(num3);
                    boolean z3 = iCompareTo < 0;
                    if (!z2) {
                        if (!z3) {
                        }
                        weakReference = new WeakReference(obj);
                        this.A05 = weakReference;
                    } else if (!z3 && iCompareTo != 0 && (objA012 = A01(num3, num, obj)) != null) {
                        weakReference = new WeakReference(objA012);
                        this.A05 = weakReference;
                    }
                    WeakHashMap weakHashMap2 = this.A0A;
                    c067007p = (C067007p) weakHashMap2.get(obj);
                    if (c067007p != null) {
                    }
                    ((WeakHashMap) this.A09.get(num.intValue())).put(obj, this.A07);
                    if (num != C0RG.A0j) {
                    }
                    weakHashMap2.put(obj, c067007p);
                }
            } else {
                WeakReference weakReference3 = this.A05;
                if (weakReference3 == null || obj != weakReference3.get()) {
                    z = false;
                } else {
                    this.A05 = null;
                    z = true;
                }
                List list = this.A09;
                Integer num4 = C0RG.A01;
                ((WeakHashMap) list.get(1)).remove(obj);
                this.A0A.remove(obj);
                if (z && (objA01 = A01(num4, num2, null)) != null) {
                    this.A05 = new WeakReference(objA01);
                }
            }
        }
        this.A00 = i;
        if (num == num2) {
        }
    }

    public static C12430a1 A00() {
        C12430a1 c12430a1;
        synchronized (C12430a1.class) {
            c12430a1 = A0B;
            if (c12430a1 == null) {
                c12430a1 = new C12430a1();
                A0B = c12430a1;
            }
        }
        return c12430a1;
    }

    private Object A01(Integer num, Integer num2, Object obj) {
        List list = this.A09;
        int iIntValue = num.intValue();
        AbstractMap abstractMap = (AbstractMap) list.get(iIntValue);
        Object key = null;
        if (abstractMap.size() > 1) {
            Iterator itA10 = AnonymousClass001.A10(abstractMap);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                if (entryA13.getKey() != obj) {
                    return entryA13.getKey();
                }
            }
            return null;
        }
        int iIntValue2 = num2.intValue();
        int i = iIntValue + 1;
        if (iIntValue2 == i) {
            return null;
        }
        while (i < iIntValue2) {
            Iterator it = ((AbstractMap) list.get(i)).entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(it);
                    if (entryA132.getKey() != obj) {
                        key = entryA132.getKey();
                        if (key != null) {
                            return key;
                        }
                    }
                }
            }
            i++;
        }
        return key;
    }

    public static String A02(Object obj) {
        return ((obj instanceof Activity) || (obj instanceof Service)) ? obj.getClass().getSimpleName() : obj.toString();
    }

    public C12430a1() {
        for (Integer num : C0RG.A00(13)) {
            this.A09.add(num.intValue(), new WeakHashMap());
        }
    }
}
