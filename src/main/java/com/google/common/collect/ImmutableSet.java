package com.google.common.collect;

import com.facebook.media.attachment.Kaleidoscope;
import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44809L6o;
import p000X.AbstractC63002tA;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C1AH;
import p000X.C1F6;
import p000X.C27C;
import p000X.L76;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
    public static final long serialVersionUID = 912559;
    public transient ImmutableList A00;

    public class SerializedForm implements Serializable {
        public static final long serialVersionUID = 0;
        public Object[] elements;

        public Object readResolve() {
            return ImmutableSet.A09(this.elements);
        }
    }

    public static int A00(int setSize) {
        int iHighestOneBit;
        int iMax = Math.max(setSize, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
            while (iHighestOneBit * 0.7d < iMax) {
                iHighestOneBit <<= 1;
            }
        } else {
            iHighestOneBit = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
            Preconditions.checkArgument(iMax < 1073741824, AbstractC44809L6o.A00(361));
        }
        return iHighestOneBit;
    }

    public static C1F6 A01(int expectedSize) {
        L76.A00(expectedSize, "expectedSize");
        C1F6 c1f6 = new C1F6();
        if (expectedSize < 0) {
            L76.A00(expectedSize, "initialCapacity");
            throw C0RU.createAndThrow();
        }
        c1f6.A02 = new Object[expectedSize];
        ((AbstractC63002tA) c1f6).A00 = 0;
        c1f6.A01 = new Object[A00(expectedSize)];
        return c1f6;
    }

    public static ImmutableSet A02(Iterable elements) {
        if (elements instanceof Collection) {
            return A08((Collection) elements);
        }
        Iterator it = elements.iterator();
        if (!it.hasNext()) {
            return RegularImmutableSet.A05;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return new SingletonImmutableSet(next);
        }
        C1F6 c1f6 = new C1F6();
        c1f6.A08(next);
        while (it.hasNext()) {
            c1f6.A08(it.next());
        }
        return c1f6.build();
    }

    public static ImmutableSet A03(Object e1, Object e2) {
        return A0A(new Object[]{e1, e2}, 2);
    }

    public static ImmutableSet A04(Object e1, Object e2, Object e3) {
        return A0A(new Object[]{e1, e2, e3}, 3);
    }

    public static ImmutableSet A05(Object e1, Object e2, Object e3, Object e4) {
        return A0A(new Object[]{e1, e2, e3, e4}, 4);
    }

    public static ImmutableSet A06(Object e1, Object e2, Object e3, Object e4, Object e5) {
        return A0A(new Object[]{e1, e2, e3, e4, e5}, 5);
    }

    public static ImmutableSet A07(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object... others) {
        int length = others.length;
        int i = length + 6;
        Object[] objArr = new Object[i];
        objArr[0] = e1;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        System.arraycopy(others, 0, objArr, 6, length);
        return A0A(objArr, i);
    }

    public static ImmutableSet A08(Collection elements) {
        if ((elements instanceof ImmutableSet) && !(elements instanceof SortedSet)) {
            ImmutableSet immutableSet = (ImmutableSet) elements;
            if (!immutableSet.A0I()) {
                return immutableSet;
            }
        }
        Object[] array = elements.toArray();
        return A0A(array, array.length);
    }

    public static ImmutableSet A09(Object[] elements) {
        int length = elements.length;
        return length != 0 ? length != 1 ? A0A((Object[]) elements.clone(), length) : new SingletonImmutableSet(elements[0]) : RegularImmutableSet.A05;
    }

    public static ImmutableSet A0A(Object[] n, int elements) {
        Object obj;
        Object[] objArrCopyOf = n;
        if (elements == 0) {
            return RegularImmutableSet.A05;
        }
        if (elements != 1) {
            int iA00 = A00(elements);
            Object[] objArr = new Object[iA00];
            int i = iA00 - 1;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < elements; i4++) {
                Object obj2 = objArrCopyOf[i4];
                if (obj2 == null) {
                    throw AnonymousClass001.A0R(AbstractC10760Rg.A0V("at index ", i4));
                }
                int iHashCode = obj2.hashCode();
                int iA01 = C1AH.A01(iHashCode);
                while (true) {
                    int i5 = iA01 & i;
                    Object obj3 = objArr[i5];
                    if (obj3 == null) {
                        objArrCopyOf[i3] = obj2;
                        objArr[i5] = obj2;
                        i2 += iHashCode;
                        i3++;
                        break;
                    }
                    if (!obj3.equals(obj2)) {
                        iA01++;
                    }
                }
            }
            Arrays.fill(objArrCopyOf, i3, elements, (Object) null);
            if (i3 != 1) {
                if (A00(i3) < iA00 / 2) {
                    return A0A(objArrCopyOf, i3);
                }
                int length = objArrCopyOf.length;
                if (i3 < (length >> 1) + (length >> 2)) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                }
                return new RegularImmutableSet(objArrCopyOf, objArr, i2, i, i3);
            }
            obj = objArrCopyOf[0];
        } else {
            obj = n[0];
        }
        obj.getClass();
        return new SingletonImmutableSet(obj);
    }

    public static SingletonImmutableSet A0B(Object e1) {
        return new SingletonImmutableSet(e1);
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public ImmutableList A0K() {
        return ImmutableList.asImmutableList(toArray());
    }

    public boolean A0L() {
        return (this instanceof RegularImmutableSet) || (this instanceof ImmutableEnumSet);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList asList() {
        ImmutableList immutableList = this.A00;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList immutableListA0K = A0K();
        this.A00 = immutableListA0K;
        return immutableListA0K;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if ((object instanceof ImmutableSet) && A0L() && ((ImmutableSet) object).A0L() && hashCode() != object.hashCode()) {
            return false;
        }
        return C27C.A08(object, this);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C27C.A00(this);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        Object[] array = toArray();
        SerializedForm serializedForm = new SerializedForm();
        serializedForm.elements = array;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return serializedForm;
    }
}
