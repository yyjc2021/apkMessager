package p000X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlinx.collections.immutable.PersistentMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U01<K, V> extends AbstractC21700s5<K, V> implements PersistentMap.Builder<K, V>, InterfaceC21290rP {
    public Object A00;
    public Object A01;
    public U02 A02;
    public C59921Tzu A03;

    @Override // p000X.AbstractC21700s5
    public int A00() {
        return this.A02.size();
    }

    @Override // p000X.AbstractC21700s5
    public Collection A01() {
        C59924Tzx c59924Tzx = new C59924Tzx();
        c59924Tzx.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59924Tzx;
    }

    @Override // p000X.AbstractC21700s5
    public Set A02() {
        U5K u5k = new U5K();
        u5k.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5k;
    }

    @Override // p000X.AbstractC21700s5
    public Set A03() {
        U08 u08 = new U08();
        u08.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u08;
    }

    public InterfaceC44807L6m A04() {
        C59920Tzt c59920TztA04 = this.A02.A04();
        C59921Tzu c59921Tzu = this.A03;
        if (c59920TztA04 != c59921Tzu.A02) {
            Object obj = this.A00;
            Object obj2 = this.A01;
            c59921Tzu = new C59921Tzu();
            c59921Tzu.A00 = obj;
            c59921Tzu.A01 = obj2;
            c59921Tzu.A02 = c59920TztA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A03 = c59921Tzu;
        return c59921Tzu;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.A02.clear();
        TKJ tkj = TKJ.A00;
        this.A00 = tkj;
        this.A01 = tkj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.A02.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        TVx tVx;
        TVx tVx2;
        Function2 function2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        if (map instanceof C59921Tzu) {
            tVx = this.A02.A04;
            tVx2 = ((C59921Tzu) obj).A02.A01;
            function2 = C60036U4w.A00;
        } else if (map instanceof U01) {
            tVx = this.A02.A04;
            tVx2 = ((U01) obj).A02.A04;
            function2 = C60037U4x.A00;
        } else if (map instanceof C59920Tzt) {
            tVx = this.A02.A04;
            tVx2 = ((C59920Tzt) obj).A01;
            function2 = C60038U4y.A00;
        } else {
            if (!(map instanceof U02)) {
                return TIV.A01(this, map);
            }
            tVx = this.A02.A04;
            tVx2 = ((U02) obj).A04;
            function2 = C60039U4z.A00;
        }
        return tVx.A0G(function2, tVx2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        C58389TCp c58389TCp = (C58389TCp) this.A02.get(obj);
        if (c58389TCp != null) {
            return c58389TCp.A02;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return entrySet().hashCode();
    }

    @Override // p000X.AbstractC21700s5, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        Object obj3;
        C58389TCp c58389TCp;
        U02 u02 = this.A02;
        C58389TCp c58389TCp2 = (C58389TCp) u02.get(obj);
        if (c58389TCp2 != null) {
            obj3 = c58389TCp2.A02;
            if (obj3 == obj2) {
                return obj2;
            }
            c58389TCp = new C58389TCp(obj2, c58389TCp2.A01, c58389TCp2.A00);
        } else {
            obj3 = null;
            if (!isEmpty()) {
                Object obj4 = this.A01;
                Object obj5 = u02.get(obj4);
                C24750yX.A0F(obj5);
                C58389TCp c58389TCp3 = (C58389TCp) obj5;
                u02.put(obj4, new C58389TCp(c58389TCp3.A02, c58389TCp3.A01, obj));
                u02.put(obj, new C58389TCp(obj2, obj4, TKJ.A00));
                this.A01 = obj;
                return null;
            }
            this.A00 = obj;
            this.A01 = obj;
            TKJ tkj = TKJ.A00;
            c58389TCp = new C58389TCp(obj2, tkj, tkj);
        }
        u02.put(obj, c58389TCp);
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Object obj2;
        U02 u02 = this.A02;
        C58389TCp c58389TCp = (C58389TCp) u02.remove(obj);
        if (c58389TCp == null) {
            return null;
        }
        Object obj3 = c58389TCp.A01;
        Object obj4 = TKJ.A00;
        if (obj3 != obj4) {
            Object obj5 = u02.get(obj3);
            C24750yX.A0F(obj5);
            C58389TCp c58389TCp2 = (C58389TCp) obj5;
            obj2 = c58389TCp.A00;
            u02.put(obj3, new C58389TCp(c58389TCp2.A02, c58389TCp2.A01, obj2));
        } else {
            obj2 = c58389TCp.A00;
            this.A00 = obj2;
        }
        if (obj2 != obj4) {
            Object obj6 = u02.get(obj2);
            C24750yX.A0F(obj6);
            C58389TCp c58389TCp3 = (C58389TCp) obj6;
            u02.put(obj2, new C58389TCp(c58389TCp3.A02, obj3, c58389TCp3.A00));
        } else {
            this.A01 = obj3;
        }
        return c58389TCp.A02;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        C58389TCp c58389TCp = (C58389TCp) this.A02.get(obj);
        if (c58389TCp == null || !C24750yX.areEqual(c58389TCp.A02, obj2)) {
            return false;
        }
        remove(obj);
        return true;
    }
}
