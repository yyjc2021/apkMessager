package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.LinkedListMultimap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.OgH */
/* loaded from: classes10.dex */
public abstract class AbstractC50880OgH implements C4G6 {
    public transient InterfaceC83833ut A00;
    public transient Collection A01;
    public transient Collection A02;
    public transient Map A03;
    public transient Set A04;

    public InterfaceC83833ut A09() {
        return new C103594st(this);
    }

    public Collection A0A() {
        return new C55227Rcs((LinkedListMultimap) this);
    }

    public Collection A0B() {
        return new C55228Rct((LinkedListMultimap) this);
    }

    public Iterator A0C() {
        throw AnonymousClass001.A0J("should never be called");
    }

    public Iterator A0D() {
        return new C123025qk(AS3().iterator());
    }

    public Map A0E() {
        POT pot = new POT();
        pot.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pot;
    }

    public Set A0F() {
        return new POf((LinkedListMultimap) this);
    }

    @Override // p000X.C4G6
    public Map AA8() {
        Map map = this.A03;
        if (map != null) {
            return map;
        }
        Map mapA0E = A0E();
        this.A03 = mapA0E;
        return mapA0E;
    }

    @Override // p000X.C4G6
    public boolean AI5(Object key, Object value) {
        Collection collection = (Collection) AA8().get(key);
        return collection != null && collection.contains(value);
    }

    @Override // p000X.C4G6
    public Collection AS3() {
        Collection collection = this.A01;
        if (collection != null) {
            return collection;
        }
        Collection collectionA0A = A0A();
        this.A01 = collectionA0A;
        return collectionA0A;
    }

    @Override // p000X.C4G6
    public InterfaceC83833ut Bd1() {
        InterfaceC83833ut interfaceC83833ut = this.A00;
        if (interfaceC83833ut != null) {
            return interfaceC83833ut;
        }
        InterfaceC83833ut interfaceC83833utA09 = A09();
        this.A00 = interfaceC83833utA09;
        return interfaceC83833utA09;
    }

    @Override // p000X.C4G6
    public void Cjv(Object key, Object value) {
        LinkedListMultimap.A00(null, (LinkedListMultimap) this, key, value);
    }

    @Override // p000X.C4G6
    public void Cjx(Iterable key, Object values) {
        Preconditions.checkNotNull(key);
        if (key instanceof Collection) {
            Collection collection = (Collection) key;
            if (collection.isEmpty()) {
                return;
            }
            AWR(values).addAll(collection);
            return;
        }
        Iterator it = key.iterator();
        if (it.hasNext()) {
            AbstractC29311Iu.A04(AWR(values), it);
        }
    }

    @Override // p000X.C4G6
    public void Cjy(C4G6 multimap) {
        for (Map.Entry entry : multimap.AS3()) {
            Cjv(entry.getKey(), entry.getValue());
        }
    }

    @Override // p000X.C4G6
    public boolean containsValue(Object value) {
        Iterator itA0u = C18O.A0u(AA8());
        while (itA0u.hasNext()) {
            if (((Collection) itA0u.next()).contains(value)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof C4G6) {
            return AA8().equals(((C4G6) object).AA8());
        }
        return false;
    }

    public int hashCode() {
        return AA8().hashCode();
    }

    @Override // p000X.C4G6
    public boolean isEmpty() {
        if (this instanceof LinkedListMultimap) {
            if (((LinkedListMultimap) this).A02 != null) {
                return false;
            }
        } else if (size() != 0) {
            return false;
        }
        return true;
    }

    @Override // p000X.C4G6
    public Set keySet() {
        Set set = this.A04;
        if (set != null) {
            return set;
        }
        Set setA0F = A0F();
        this.A04 = setA0F;
        return setA0F;
    }

    @Override // p000X.C4G6
    public boolean remove(Object key, Object value) {
        Collection collection = (Collection) AA8().get(key);
        return collection != null && collection.remove(value);
    }

    public String toString() {
        return AA8().toString();
    }

    @Override // p000X.C4G6
    public Collection values() {
        Collection collection = this.A02;
        if (collection != null) {
            return collection;
        }
        Collection collectionA0B = A0B();
        this.A02 = collectionA0B;
        return collectionA0B;
    }
}
