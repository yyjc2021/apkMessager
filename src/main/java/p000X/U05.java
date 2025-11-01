package p000X;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlinx.collections.immutable.PersistentSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U05<E> extends AbstractC22560ta<E> implements PersistentSet.Builder<E>, Collection, C0SL, C0SM {
    public Object A00;
    public Object A01;
    public U02 A02;
    public U0G A03;

    public static void A00(Object obj, Object obj2, Object obj3, AbstractMap abstractMap) {
        TCJ tcj = new TCJ();
        tcj.A01 = obj;
        tcj.A00 = obj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractMap.put(obj3, tcj);
    }

    @Override // p000X.AbstractC22560ta
    public int A01() {
        return this.A02.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC22560ta, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        U02 u02 = this.A02;
        if (u02.containsKey(obj)) {
            return false;
        }
        if (isEmpty()) {
            this.A00 = obj;
            this.A01 = obj;
            u02.put(obj, new TCJ());
            return true;
        }
        V v = u02.get(this.A01);
        C24750yX.A0F(v);
        A00(((TCJ) v).A01, obj, this.A01, u02);
        A00(this.A01, TKJ.A00, obj, u02);
        this.A01 = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.A02.clear();
        TKJ tkj = TKJ.A00;
        this.A00 = tkj;
        this.A01 = tkj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.A02.containsKey(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        TVx tVx;
        TVx tVx2;
        Function2 function2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (set instanceof U0G) {
            tVx = this.A02.A04;
            tVx2 = ((U0G) obj).A02.A01;
            function2 = U52.A00;
        } else {
            if (!(set instanceof U05)) {
                return super.equals(obj);
            }
            tVx = this.A02.A04;
            tVx2 = ((U05) obj).A02.A04;
            function2 = U53.A00;
        }
        return tVx.A0G(function2, tVx2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        Object obj = this.A00;
        U02 u02 = this.A02;
        C24750yX.A0G(u02, 2);
        U5X u5x = new U5X();
        ((Tx8) u5x).A01 = obj;
        ((Tx8) u5x).A02 = u02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u5x.A02 = this;
        u5x.A00 = u02.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        Object obj2;
        U02 u02 = this.A02;
        TCJ tcj = (TCJ) u02.remove(obj);
        if (tcj == null) {
            return false;
        }
        Object obj3 = tcj.A01;
        TKJ tkj = TKJ.A00;
        if (obj3 != tkj) {
            V v = u02.get(obj3);
            C24750yX.A0F(v);
            obj2 = tcj.A00;
            A00(((TCJ) v).A01, obj2, obj3, u02);
        } else {
            obj2 = tcj.A00;
            this.A00 = obj2;
        }
        if (tcj.A00 == tkj) {
            this.A01 = tcj.A01;
            return true;
        }
        V v2 = u02.get(obj2);
        C24750yX.A0F(v2);
        A00(tcj.A01, ((TCJ) v2).A00, obj2, u02);
        return true;
    }
}
