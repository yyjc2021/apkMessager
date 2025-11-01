package p000X;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: X.8cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179838cq<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator A00 = new C187398ri(14);
    public final boolean allowNullValues;
    public final Comparator comparator;
    public C179878cx entrySet;
    public final C179848cr header;
    public C21682AWg keySet;
    public int modCount;
    public C179848cr root;
    public int size;

    public C179838cq(boolean z) {
        Comparator comparator = A00;
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator;
        this.allowNullValues = false;
        this.header = new C179848cr(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0026 A[PHI: r2 r5
      0x0026: PHI (r2v1 java.lang.Comparable) = (r2v0 java.lang.Comparable), (r2v3 java.lang.Comparable) binds: [B:16:0x0025, B:7:0x000f] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r5v2 X.8cr) = (r5v0 X.8cr), (r5v5 X.8cr) binds: [B:16:0x0025, B:7:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0011  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0020 -> B:7:0x000f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C179848cr A00(C179838cq c179838cq, Object obj, boolean z) {
        int iCompareTo;
        Comparable comparable;
        Comparator comparator = c179838cq.comparator;
        C179848cr c179848cr = c179838cq.root;
        C179848cr c179848cr2 = null;
        if (c179848cr == null) {
            iCompareTo = 0;
        } else if (comparator == A00) {
            comparable = (Comparable) obj;
            iCompareTo = comparable == null ? comparable.compareTo(c179848cr.A07) : comparator.compare(obj, c179848cr.A07);
            if (iCompareTo == 0) {
                C179848cr c179848cr3 = iCompareTo < 0 ? c179848cr.A01 : c179848cr.A05;
                if (c179848cr3 != null) {
                    c179848cr = c179848cr3;
                    if (comparable == null) {
                    }
                    if (iCompareTo == 0) {
                        return c179848cr;
                    }
                }
            }
        } else {
            comparable = null;
            if (iCompareTo == 0) {
            }
        }
        if (z) {
            C179848cr c179848cr4 = c179838cq.header;
            if (c179848cr != null) {
                c179848cr2 = new C179848cr(c179848cr, c179848cr4, c179848cr4.A04, obj, c179838cq.allowNullValues);
                if (iCompareTo < 0) {
                    c179848cr.A01 = c179848cr2;
                } else {
                    c179848cr.A05 = c179848cr2;
                }
                c179838cq.A04(c179848cr, true);
            } else {
                if (comparator == A00 && !(obj instanceof Comparable)) {
                    throw new ClassCastException(AbstractC10760Rg.A0Z(AnonymousClass001.A0Y(obj), " is not Comparable"));
                }
                c179848cr2 = new C179848cr(c179848cr, c179848cr4, c179848cr4.A04, obj, c179838cq.allowNullValues);
                c179838cq.root = c179848cr2;
            }
            c179838cq.size++;
            c179838cq.modCount++;
        }
        return c179848cr2;
    }

    private void A01(C179848cr c179848cr) {
        C179848cr c179848cr2 = c179848cr.A01;
        C179848cr c179848cr3 = c179848cr.A05;
        C179848cr c179848cr4 = c179848cr3.A01;
        C179848cr c179848cr5 = c179848cr3.A05;
        c179848cr.A05 = c179848cr4;
        if (c179848cr4 != null) {
            c179848cr4.A03 = c179848cr;
        }
        A03(c179848cr, c179848cr3);
        c179848cr3.A01 = c179848cr;
        c179848cr.A03 = c179848cr3;
        int iMax = Math.max(c179848cr2 != null ? c179848cr2.A00 : 0, c179848cr4 != null ? c179848cr4.A00 : 0) + 1;
        c179848cr.A00 = iMax;
        c179848cr3.A00 = Math.max(iMax, c179848cr5 != null ? c179848cr5.A00 : 0) + 1;
    }

    private void A02(C179848cr c179848cr) {
        C179848cr c179848cr2 = c179848cr.A01;
        C179848cr c179848cr3 = c179848cr.A05;
        C179848cr c179848cr4 = c179848cr2.A01;
        C179848cr c179848cr5 = c179848cr2.A05;
        c179848cr.A01 = c179848cr5;
        if (c179848cr5 != null) {
            c179848cr5.A03 = c179848cr;
        }
        A03(c179848cr, c179848cr2);
        c179848cr2.A05 = c179848cr;
        c179848cr.A03 = c179848cr2;
        int iMax = Math.max(c179848cr3 != null ? c179848cr3.A00 : 0, c179848cr5 != null ? c179848cr5.A00 : 0) + 1;
        c179848cr.A00 = iMax;
        c179848cr2.A00 = Math.max(iMax, c179848cr4 != null ? c179848cr4.A00 : 0) + 1;
    }

    private void A03(C179848cr c179848cr, C179848cr c179848cr2) {
        C179848cr c179848cr3 = c179848cr.A03;
        c179848cr.A03 = null;
        if (c179848cr2 != null) {
            c179848cr2.A03 = c179848cr3;
        }
        if (c179848cr3 == null) {
            this.root = c179848cr2;
        } else if (c179848cr3.A01 == c179848cr) {
            c179848cr3.A01 = c179848cr2;
        } else {
            c179848cr3.A05 = c179848cr2;
        }
    }

    private void A04(C179848cr c179848cr, boolean z) {
        while (c179848cr != null) {
            C179848cr c179848cr2 = c179848cr.A01;
            C179848cr c179848cr3 = c179848cr.A05;
            int i = c179848cr2 != null ? c179848cr2.A00 : 0;
            int i2 = c179848cr3 != null ? c179848cr3.A00 : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                C179848cr c179848cr4 = c179848cr3.A01;
                C179848cr c179848cr5 = c179848cr3.A05;
                int i4 = (c179848cr4 != null ? c179848cr4.A00 : 0) - (c179848cr5 != null ? c179848cr5.A00 : 0);
                if (i4 != -1 && (i4 != 0 || z)) {
                    A02(c179848cr3);
                }
                A01(c179848cr);
            } else if (i3 == 2) {
                C179848cr c179848cr6 = c179848cr2.A01;
                C179848cr c179848cr7 = c179848cr2.A05;
                int i5 = (c179848cr6 != null ? c179848cr6.A00 : 0) - (c179848cr7 != null ? c179848cr7.A00 : 0);
                if (i5 != 1 && (i5 != 0 || z)) {
                    A01(c179848cr2);
                }
                A02(c179848cr);
            } else if (i3 == 0) {
                c179848cr.A00 = i + 1;
            } else {
                c179848cr.A00 = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                } else {
                    c179848cr = c179848cr.A03;
                }
            }
            if (z) {
                return;
            } else {
                c179848cr = c179848cr.A03;
            }
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    public void A05(C179848cr c179848cr, boolean z) {
        int i;
        if (z) {
            C179848cr c179848cr2 = c179848cr.A04;
            c179848cr2.A02 = c179848cr.A02;
            c179848cr.A02.A04 = c179848cr2;
        }
        C179848cr c179848cr3 = c179848cr.A01;
        C179848cr c179848cr4 = c179848cr.A05;
        C179848cr c179848cr5 = c179848cr.A03;
        int i2 = 0;
        if (c179848cr3 != null) {
            if (c179848cr4 != null) {
                if (c179848cr3.A00 > c179848cr4.A00) {
                    for (C179848cr c179848cr6 = c179848cr3.A05; c179848cr6 != null; c179848cr6 = c179848cr6.A05) {
                        c179848cr3 = c179848cr6;
                    }
                } else {
                    c179848cr3 = c179848cr4;
                    for (C179848cr c179848cr7 = c179848cr4.A01; c179848cr7 != null; c179848cr7 = c179848cr7.A01) {
                        c179848cr3 = c179848cr7;
                    }
                }
                A05(c179848cr3, false);
                C179848cr c179848cr8 = c179848cr.A01;
                if (c179848cr8 != null) {
                    i = c179848cr8.A00;
                    c179848cr3.A01 = c179848cr8;
                    c179848cr8.A03 = c179848cr3;
                    c179848cr.A01 = null;
                } else {
                    i = 0;
                }
                C179848cr c179848cr9 = c179848cr.A05;
                if (c179848cr9 != null) {
                    i2 = c179848cr9.A00;
                    c179848cr3.A05 = c179848cr9;
                    c179848cr9.A03 = c179848cr3;
                    c179848cr.A05 = null;
                }
                c179848cr3.A00 = Math.max(i, i2) + 1;
                A03(c179848cr, c179848cr3);
                return;
            }
            A03(c179848cr, c179848cr3);
            c179848cr.A01 = null;
        } else if (c179848cr4 != null) {
            A03(c179848cr, c179848cr4);
            c179848cr.A05 = null;
        } else {
            A03(c179848cr, null);
        }
        A04(c179848cr5, false);
        this.size--;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        C179848cr c179848cr = this.header;
        c179848cr.A04 = c179848cr;
        c179848cr.A02 = c179848cr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        C179848cr c179848crA00 = null;
        if (obj == null) {
            return false;
        }
        try {
            c179848crA00 = A00(this, obj, false);
        } catch (ClassCastException unused) {
        }
        return c179848crA00 != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        C179878cx c179878cx = this.entrySet;
        if (c179878cx != null) {
            return c179878cx;
        }
        C179878cx c179878cx2 = new C179878cx(this);
        this.entrySet = c179878cx2;
        return c179878cx2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        C179848cr c179848crA00 = null;
        if (obj != null) {
            try {
                c179848crA00 = A00(this, obj, false);
            } catch (ClassCastException unused) {
            }
        }
        if (c179848crA00 != null) {
            return c179848crA00.A06;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        C21682AWg c21682AWg = this.keySet;
        if (c21682AWg != null) {
            return c21682AWg;
        }
        C21682AWg c21682AWg2 = new C21682AWg(this);
        this.keySet = c21682AWg2;
        return c21682AWg2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw AnonymousClass001.A0R(AnonymousClass000.A00(136));
        }
        if (obj2 == null && !this.allowNullValues) {
            throw AnonymousClass001.A0R("value == null");
        }
        C179848cr c179848crA00 = A00(this, obj, true);
        Object obj3 = c179848crA00.A06;
        c179848crA00.A06 = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        C179848cr c179848crA00 = null;
        if (obj != null) {
            try {
                c179848crA00 = A00(this, obj, false);
            } catch (ClassCastException unused) {
            }
        }
        if (c179848crA00 != null) {
            A05(c179848crA00, true);
        }
        if (c179848crA00 != null) {
            return c179848crA00.A06;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public C179838cq() {
        Comparator comparator = A00;
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator;
        this.allowNullValues = true;
        this.header = new C179848cr(true);
    }
}
