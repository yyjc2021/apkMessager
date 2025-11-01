package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.06G */
/* loaded from: classes.dex */
public final class C06G<E> extends AbstractSet<E> implements Set<E>, Cloneable, Serializable {
    public static final Object A03 = new Object() { // from class: X.06H
        public boolean equals(Object obj) {
            return obj == this;
        }

        public int hashCode() {
            return 0;
        }
    };
    public static final Object[] A04 = new Object[0];
    public static final long serialVersionUID = 0;
    public transient Object[] A02;
    public int mSize = 0;
    public transient int A00 = 0;
    public transient int A01 = 0;

    public C06G() {
        float f = 0.0f / 0.75f;
        int i = (int) f;
        if (i < 0) {
            throw AnonymousClass001.A0T(StringFormatUtil.formatStrLocaleSafe("adjustedCapacity = %d, capacity = %d, LOAD_FACTOR = %s, (capacity / LOAD_FACTOR) = %s", Integer.valueOf(i), 0, Float.toString(0.75f), Float.toString(f)));
        }
        this.A02 = i == 0 ? A04 : new Object[i];
    }

    public static int A01(Object[] objArr, Object obj) {
        int length = objArr.length;
        int iA00 = A00(obj, length);
        int i = iA00;
        do {
            Object obj2 = objArr[i];
            if (obj2 == null || obj2 == obj || obj2.equals(obj)) {
                break;
            }
            i++;
            if (i == length) {
                i = 0;
            }
        } while (i != iA00);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.mSize = 0;
        Arrays.fill(this.A02, (Object) null);
        this.A00++;
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Set) {
                Set set = (Set) obj;
                if (size() == set.size()) {
                    for (Object obj2 : this.A02) {
                        if (obj2 == null || set.contains(obj2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public int hashCode() {
        int iA02 = A02(-1);
        int iHashCode = 0;
        while (iA02 >= 0) {
            iHashCode += this.A02[iA02].hashCode();
            iA02 = A02(iA02);
        }
        return iHashCode;
    }

    public int A02(int i) {
        Object[] objArr;
        do {
            i++;
            objArr = this.A02;
            if (i >= objArr.length) {
                return Integer.MIN_VALUE;
            }
        } while (objArr[i] == null);
        return i;
    }

    @NeverInline
    public Object A03(int i) {
        Object obj = this.A02[i];
        if (obj == null) {
            throw AnonymousClass001.A14();
        }
        if (obj == A03) {
            return null;
        }
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        if (this.mSize >= this.A01) {
            this.A00++;
            Object[] objArr = this.A02;
            int length = objArr.length * 2;
            int i = length != 0 ? length : 2;
            Object[] objArr2 = new Object[i];
            for (Object obj2 : objArr) {
                if (obj2 != null) {
                    objArr2[A01(objArr2, obj2)] = obj2;
                }
            }
            this.A02 = objArr2;
            this.A01 = (int) (i * 0.75f);
        }
        if (obj == null) {
            obj = A03;
        }
        int length2 = this.A02.length;
        int iA00 = A00(obj, length2);
        while (true) {
            Object[] objArr3 = this.A02;
            Object obj3 = objArr3[iA00];
            if (obj3 == null) {
                this.mSize++;
                this.A00++;
                objArr3[iA00] = obj;
                return true;
            }
            if (obj3 == obj || obj3.equals(obj)) {
                break;
            }
            iA00++;
            if (iA00 == length2) {
                iA00 = 0;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.A02;
        if (objArr.length == 0) {
            return false;
        }
        if (obj == null) {
            obj = A03;
        }
        return objArr[A01(objArr, obj)] != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.mSize == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new Iterator(this) { // from class: X.0By
            public int A00;
            public int A01;
            public int A02;
            public boolean A03;
            public final C06G A04;
            public final Object[] A05;

            public C07710By(C06G this) {
                this.A04 = this;
                this.A05 = this.A02;
                this.A01 = this.A00;
                int iA02 = this.A02(-1);
                this.A00 = iA02;
                this.A02 = iA02;
                this.A03 = false;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.A00 >= 0;
            }

            @Override // java.util.Iterator
            public final Object next() {
                if (this.A01 != this.A04.A00) {
                    throw new ConcurrentModificationException();
                }
                int i = this.A00;
                if (i < 0) {
                    throw AnonymousClass001.A14();
                }
                Object[] objArr = this.A05;
                Object obj = objArr[i];
                if (obj == C06G.A03) {
                    obj = null;
                }
                this.A02 = i;
                this.A03 = true;
                while (true) {
                    i++;
                    if (i >= objArr.length) {
                        i = -1;
                        break;
                    }
                    if (objArr[i] != null) {
                        break;
                    }
                }
                this.A00 = i;
                return obj;
            }

            @Override // java.util.Iterator
            public final void remove() {
                int i = this.A01;
                C06G c06g = this.A04;
                if (i != c06g.A00) {
                    throw new ConcurrentModificationException();
                }
                if (!this.A03) {
                    throw new IllegalStateException();
                }
                this.A03 = false;
                Object[] objArr = this.A05;
                c06g.remove(objArr[this.A02]);
                this.A01++;
                int i2 = this.A02;
                while (true) {
                    if (i2 >= objArr.length) {
                        i2 = -1;
                        break;
                    } else if (objArr[i2] != null) {
                        break;
                    } else {
                        i2++;
                    }
                }
                this.A00 = i2;
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        Object obj2;
        Object[] objArr = this.A02;
        if (objArr.length != 0) {
            if (obj == null) {
                obj = A03;
            }
            int iA01 = A01(objArr, obj);
            Object[] objArr2 = this.A02;
            if (objArr2[iA01] != null) {
                int length = objArr2.length;
                while (true) {
                    int i = iA01;
                    while (true) {
                        iA01++;
                        if (iA01 >= length) {
                            iA01 = 0;
                        }
                        Object[] objArr3 = this.A02;
                        obj2 = objArr3[iA01];
                        if (obj2 == null) {
                            this.A00++;
                            this.mSize--;
                            objArr3[i] = null;
                            return true;
                        }
                        int iA00 = A00(obj2, length);
                        boolean z = iA00 > i;
                        if (iA01 >= i) {
                            if (z) {
                                break;
                            }
                        } else if (z) {
                            continue;
                        }
                        if (iA00 <= iA01) {
                        }
                    }
                    this.A02[i] = obj2;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.mSize;
    }

    public static int A00(Object obj, int i) {
        int iHashCode = obj.hashCode();
        int i2 = iHashCode + ((iHashCode << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return ((i6 ^ (i6 >>> 16)) & Integer.MAX_VALUE) % i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        objectInputStream.readFloat();
        this.A02 = new Object[i];
        this.mSize = 0;
        int i2 = objectInputStream.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            add(objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.A02.length);
        objectOutputStream.writeFloat(0.75f);
        objectOutputStream.writeInt(size());
        int iA02 = A02(-1);
        while (iA02 >= 0) {
            Object obj = this.A02[iA02];
            if (obj == A03) {
                obj = null;
            }
            objectOutputStream.writeObject(obj);
            iA02 = A02(iA02);
        }
    }

    public Object clone() {
        try {
            C06G c06g = (C06G) super.clone();
            Object[] objArr = new Object[this.A02.length];
            c06g.A02 = objArr;
            Object[] objArr2 = this.A02;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            return c06g;
        } catch (CloneNotSupportedException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        int size = size();
        if (objArr.length < size) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
        }
        int iA02 = A02(-1);
        int i = 0;
        while (iA02 >= 0) {
            int i2 = i + 1;
            Object obj = this.A02[iA02];
            if (obj == A03) {
                obj = null;
            }
            objArr[i] = obj;
            iA02 = A02(iA02);
            i = i2;
        }
        if (objArr.length > size) {
            objArr[size] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('{');
        int iA02 = A02(-1);
        boolean z = true;
        while (iA02 >= 0) {
            Object obj = this.A02[iA02];
            if (!z) {
                AnonymousClass001.A1G(sbA0k);
            }
            if (obj == A03) {
                obj = StrictModeDI.empty;
            }
            sbA0k.append(obj);
            iA02 = A02(iA02);
            z = false;
        }
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        int size = size();
        if (size == 0) {
            return A04;
        }
        Object[] objArr = new Object[size];
        int iA02 = A02(-1);
        int i = 0;
        while (iA02 >= 0) {
            int i2 = i + 1;
            Object obj = this.A02[iA02];
            if (obj == A03) {
                obj = null;
            }
            objArr[i] = obj;
            iA02 = A02(iA02);
            i = i2;
        }
        return objArr;
    }
}
