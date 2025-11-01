package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2Og */
/* loaded from: classes2.dex */
public final class C51192Og<K, V> implements Map<K, V>, Cloneable, Serializable {
    public static final Object A07 = new Object() { // from class: X.2Oh
        public boolean equals(Object obj) {
            return obj == this;
        }

        public int hashCode() {
            return 0;
        }
    };
    public static final long serialVersionUID = 5491530837953731070L;
    public transient int A00;
    public transient int A01;
    public transient int A02;
    public transient Object[] A03;
    public transient Collection A04;
    public transient Set A05;
    public transient Set A06;

    public C51192Og(int i) {
        if (i < 0) {
            throw AbstractC10760Rg.A05("Invalid capacity: ", " (must not be less than zero).", i);
        }
        int i2 = 4;
        if (i >= 4) {
            i2 = 268435456;
            if (i <= 268435456) {
                int i3 = i - 1;
                int i4 = i3 | (i3 >>> 1);
                int i5 = i4 | (i4 >>> 2);
                int i6 = i5 | (i5 >>> 4);
                int i7 = i6 | (i6 >>> 8);
                i2 = (i7 | (i7 >>> 16)) + 1;
            }
        }
        A03(i2);
    }

    public static int A00(C51192Og c51192Og, Object obj) {
        if (c51192Og.A01 != 0) {
            if (obj == null) {
                obj = A07;
            }
            int iA01 = c51192Og.A01(obj);
            while (true) {
                Object obj2 = c51192Og.A03[iA01 << 1];
                if (obj2 == null) {
                    break;
                }
                if (obj2 == obj || obj2.equals(obj)) {
                    break;
                }
                iA01 = (iA01 + 1) & ((c51192Og.A03.length >>> 1) - 1);
            }
            return iA01;
        }
        return -1;
    }

    private int A01(Object obj) {
        int iHashCode = obj.hashCode();
        int i = iHashCode + ((iHashCode << 15) ^ (-12931));
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = i4 + (i4 << 2) + (i4 << 14);
        return (i5 ^ (i5 >>> 16)) & ((this.A03.length >>> 1) - 1);
    }

    private void A02(int i) {
        if (((i - 1) & i) != 0) {
            throw AnonymousClass001.A0L("New capacity must be a power of two.");
        }
        Object[] objArr = this.A03;
        int length = objArr.length >>> 1;
        if (i <= length) {
            throw AnonymousClass001.A0L("New capacity must be greater than current capacity.");
        }
        if (i > 268435456) {
            throw AnonymousClass001.A0L("New capacity is greater than maximum capacity.");
        }
        int i2 = this.A01;
        A03(i);
        if (i2 > 0) {
            int i3 = 0;
            for (int i4 = 0; i4 < length && i3 < i2; i4++) {
                Object obj = objArr[i4 << 1];
                if (obj != null) {
                    put(obj, objArr[(i4 << 1) + 1]);
                    i3++;
                }
            }
        }
    }

    private void A03(int i) {
        if (((i - 1) & i) != 0) {
            throw AnonymousClass001.A0L("Capacity must be a power of two.");
        }
        this.A02 = (i >> 1) + (i >> 2);
        this.A01 = 0;
        this.A03 = new Object[i * 2];
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(C51192Og c51192Og, int i) {
        Object[] objArr = c51192Og.A03;
        if (objArr[i << 1] == null) {
            throw AnonymousClass001.A14();
        }
        int i2 = i + 1;
        while (true) {
            int length = i2 & ((objArr.length >>> 1) - 1);
            if (objArr[length << 1] == null) {
                int i3 = i << 1;
                objArr[i3] = null;
                objArr[i3 + 1] = null;
                c51192Og.A01--;
                c51192Og.A00++;
                return;
            }
            if (i != length) {
                Object obj = objArr[length << 1];
                if (obj == null) {
                    throw AnonymousClass001.A14();
                }
                int iA01 = c51192Og.A01(obj);
                if (i < length) {
                    if (iA01 <= i) {
                        Object[] objArr2 = c51192Og.A03;
                        int i4 = i << 1;
                        int i5 = length << 1;
                        objArr2[i4] = objArr2[i5];
                        objArr2[i4 + 1] = objArr2[i5 + 1];
                        i = length;
                    }
                } else if (iA01 <= i) {
                }
                if (iA01 > length) {
                }
            }
            i2 = length + 1;
            objArr = c51192Og.A03;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        objectInputStream.readFloat();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw AbstractC10760Rg.A03("Invalid capacity: ", i);
        }
        int i2 = 4;
        if (i >= 4) {
            i2 = 268435456;
            if (i <= 268435456) {
                int i3 = i - 1;
                int i4 = i3 | (i3 >>> 1);
                int i5 = i4 | (i4 >>> 2);
                int i6 = i5 | (i5 >>> 4);
                int i7 = i6 | (i6 >>> 8);
                i2 = (i7 | (i7 >>> 16)) + 1;
            }
        }
        A03(i2);
        int i8 = objectInputStream.readInt();
        if (i8 < 0) {
            throw new InvalidObjectException(AbstractC10760Rg.A0V("Invalid size: ", i8));
        }
        for (int i9 = 0; i9 < i8; i9++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeFloat(0.75f);
        objectOutputStream.writeInt(this.A03.length >>> 1);
        objectOutputStream.writeInt(this.A01);
        int iA05 = A05(-1);
        while (iA05 >= 0) {
            objectOutputStream.writeObject(A06(iA05));
            objectOutputStream.writeObject(A07(iA05));
            iA05 = A05(iA05);
        }
    }

    public int A05(int i) {
        if (this.A01 <= 0) {
            return -1;
        }
        Object[] objArr = this.A03;
        int length = objArr.length >>> 1;
        do {
            i++;
            if (i >= length) {
                return -1;
            }
        } while (objArr[i << 1] == null);
        return i;
    }

    public Object A06(int i) {
        Object obj = this.A03[i << 1];
        if (obj == null) {
            throw AnonymousClass001.A14();
        }
        if (obj == A07) {
            return null;
        }
        return obj;
    }

    public Object A07(int i) {
        Object[] objArr = this.A03;
        int i2 = i << 1;
        if (objArr[i2] != null) {
            return objArr[i2 + 1];
        }
        throw AnonymousClass001.A14();
    }

    @Override // java.util.Map
    public void clear() {
        this.A01 = 0;
        Arrays.fill(this.A03, (Object) null);
        this.A00++;
    }

    public Object clone() {
        try {
            C51192Og c51192Og = (C51192Og) super.clone();
            Object[] objArr = new Object[this.A03.length];
            c51192Og.A03 = objArr;
            Object[] objArr2 = this.A03;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            return c51192Og;
        } catch (CloneNotSupportedException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return A00(this, obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            Object[] objArr = this.A03;
            int length = objArr.length >>> 1;
            for (int i = 0; i < length; i++) {
                if (objArr[(i << 1) + 1] != null || objArr[i << 1] == null) {
                }
            }
            return false;
        }
        int length2 = this.A03.length >>> 1;
        for (int i2 = 0; i2 < length2; i2++) {
            Object obj2 = this.A03[(i2 << 1) + 1];
            if (obj2 == null || (obj2 != obj && !obj2.equals(obj))) {
            }
        }
        return false;
        return true;
    }

    @Override // java.util.Map
    public Set entrySet() {
        Set set = this.A05;
        if (set != null) {
            return set;
        }
        C79813nH c79813nH = new AbstractSet<Map.Entry<K, V>>() { // from class: X.3nH
            public C79813nH() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                C51192Og c51192Og = this.A00;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iA00 = C51192Og.A00(c51192Og, key);
                if (iA00 < 0) {
                    return false;
                }
                Object obj2 = c51192Og.A03[(iA00 << 1) + 1];
                return value == null ? obj2 == null : value.equals(obj2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return this.A00.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new C79823nI(this.A00);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                C51192Og c51192Og = this.A00;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iA00 = C51192Og.A00(c51192Og, key);
                if (iA00 < 0) {
                    return false;
                }
                Object obj2 = c51192Og.A03[(iA00 << 1) + 1];
                if (value == null) {
                    if (obj2 != null) {
                        return false;
                    }
                } else if (!value.equals(obj2)) {
                    return false;
                }
                C51192Og.A04(c51192Og, iA00);
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.A00.size();
            }
        };
        this.A05 = c79813nH;
        return c79813nH;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (size() == map.size()) {
                    int iA05 = A05(-1);
                    while (iA05 >= 0) {
                        Object objA06 = A06(iA05);
                        Object objA07 = A07(iA05);
                        if (map.containsKey(objA06)) {
                            Object obj2 = map.get(objA06);
                            if (obj2 == null) {
                                if (objA07 == null) {
                                    iA05 = A05(iA05);
                                }
                            } else if (obj2.equals(objA07)) {
                                iA05 = A05(iA05);
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iA00 = A00(this, obj);
        if (iA00 >= 0) {
            return this.A03[(iA00 << 1) + 1];
        }
        return null;
    }

    @Override // java.util.Map
    public int hashCode() {
        int iA05 = A05(-1);
        int iA00 = 0;
        while (iA05 >= 0) {
            iA00 += AnonymousClass001.A00(A06(iA05)) ^ AnonymousClass001.A00(A07(iA05));
            iA05 = A05(iA05);
        }
        return iA00;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.A01 == 0;
    }

    @Override // java.util.Map
    public Set keySet() {
        Set set = this.A06;
        if (set != null) {
            return set;
        }
        AbstractSet<K> abstractSet = new AbstractSet<K>() { // from class: X.3ba
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return this.A00.containsKey(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return this.A00.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new C667530g(this.A00);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                int size = size();
                this.A00.remove(obj);
                return size() != size;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.A00.size();
            }
        };
        this.A06 = abstractSet;
        return abstractSet;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            obj = A07;
        }
        int iA01 = A01(obj);
        while (true) {
            Object[] objArr = this.A03;
            Object obj3 = objArr[iA01 << 1];
            if (obj3 == null) {
                int i = this.A01;
                if (i == 268435456) {
                    throw AnonymousClass001.A0P("Maximum capacity reached, cannot add new item.");
                }
                if (i >= this.A02) {
                    A02((objArr.length >>> 1) * 2);
                    iA01 = A01(obj);
                }
                while (true) {
                    Object[] objArr2 = this.A03;
                    int i2 = iA01 << 1;
                    if (objArr2[i2] == null) {
                        objArr2[i2] = obj;
                        objArr2[i2 + 1] = obj2;
                        this.A01++;
                        this.A00++;
                        return null;
                    }
                    iA01 = (iA01 + 1) & ((objArr2.length >>> 1) - 1);
                }
            } else {
                if (obj3 == obj || obj3.equals(obj)) {
                    break;
                }
                iA01 = (iA01 + 1) & ((this.A03.length >>> 1) - 1);
            }
        }
        int i3 = (iA01 << 1) + 1;
        Object[] objArr3 = this.A03;
        Object obj4 = objArr3[i3];
        objArr3[i3] = obj2;
        return obj4;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        if (map.size() != 0) {
            if (map.size() > size() && map.size() > (this.A03.length >>> 1)) {
                int size = map.size() - 1;
                int i = size | (size >>> 1);
                int i2 = i | (i >>> 2);
                int i3 = i2 | (i2 >>> 4);
                int i4 = i3 | (i3 >>> 8);
                A02((i4 | (i4 >>> 16)) + 1);
            }
            for (Map.Entry<K, V> entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // java.util.Map
    @NeverInline
    public Object remove(Object obj) {
        int iA00 = A00(this, obj);
        if (iA00 < 0) {
            return null;
        }
        Object objA07 = A07(iA00);
        A04(this, iA00);
        return objA07;
    }

    @Override // java.util.Map
    public int size() {
        return this.A01;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{");
        int iA05 = A05(-1);
        boolean z = true;
        while (iA05 >= 0) {
            if (!z) {
                AnonymousClass001.A1G(sbA0k);
            }
            Object objA06 = A06(iA05);
            if (objA06 == null) {
                objA06 = StrictModeDI.empty;
            }
            sbA0k.append(objA06);
            sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
            sbA0k.append(A07(iA05));
            iA05 = A05(iA05);
            z = false;
        }
        return C18O.A0n(sbA0k);
    }

    @Override // java.util.Map
    public Collection values() {
        Collection collection = this.A04;
        if (collection != null) {
            return collection;
        }
        C51202Oi c51202Oi = new AbstractCollection<V>() { // from class: X.2Oi
            public C51202Oi() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public boolean contains(Object obj) {
                return this.A00.containsValue(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public boolean isEmpty() {
                return this.A00.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public Iterator iterator() {
                return new C51212Oj(this.A00);
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public int size() {
                return this.A00.size();
            }
        };
        this.A04 = c51202Oi;
        return c51202Oi;
    }

    public C51192Og() {
        this(4);
    }
}
