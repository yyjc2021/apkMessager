package p000X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlinx.collections.immutable.PersistentMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U02<K, V> extends AbstractC21700s5<K, V> implements PersistentMap.Builder<K, V>, InterfaceC21290rP {
    public int A00;
    public int A01;
    public Object A02;
    public C59920Tzt A03;
    public TVx A04;
    public C57731SuC A05;

    @Override // p000X.AbstractC21700s5
    public int A00() {
        return this.A01;
    }

    @Override // p000X.AbstractC21700s5
    public Collection A01() {
        C59923Tzw c59923Tzw = new C59923Tzw();
        c59923Tzw.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59923Tzw;
    }

    @Override // p000X.AbstractC21700s5
    public Set A02() {
        U5J u5j = new U5J();
        u5j.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5j;
    }

    @Override // p000X.AbstractC21700s5
    public Set A03() {
        U07 u07 = new U07();
        u07.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u07;
    }

    public C59920Tzt A04() {
        TVx tVx = this.A04;
        C59920Tzt c59920Tzt = this.A03;
        if (tVx != c59920Tzt.A01) {
            this.A05 = new C57731SuC();
            int size = size();
            C24750yX.A0G(tVx, 1);
            c59920Tzt = new C59920Tzt();
            c59920Tzt.A01 = tVx;
            c59920Tzt.A00 = size;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A03 = c59920Tzt;
        return c59920Tzt;
    }

    public void A05(int i) {
        this.A01 = i;
        this.A00++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        TVx tVx = TVx.A04;
        C24750yX.A0K(tVx, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.A04 = tVx;
        A05(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.A04.A0F(obj, AnonymousClass001.A03(obj), 0);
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
        if (map instanceof C59920Tzt) {
            tVx = this.A04;
            tVx2 = ((C59920Tzt) obj).A01;
            function2 = C60028U4o.A00;
        } else if (map instanceof U02) {
            tVx = this.A04;
            tVx2 = ((U02) obj).A04;
            function2 = C60029U4p.A00;
        } else if (map instanceof C59921Tzu) {
            tVx = this.A04;
            tVx2 = ((C59921Tzu) obj).A02.A01;
            function2 = C60030U4q.A00;
        } else {
            if (!(map instanceof U01)) {
                return TIV.A01(this, map);
            }
            tVx = this.A04;
            tVx2 = ((U01) obj).A02.A04;
            function2 = C60031U4r.A00;
        }
        return tVx.A0G(function2, tVx2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.A04.A09(AnonymousClass001.A03(obj), 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return entrySet().hashCode();
    }

    @Override // p000X.AbstractC21700s5, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.A02 = null;
        this.A04 = this.A04.A0B(obj, obj2, this, AbstractC56224RyX.A0C(obj), 0);
        return this.A02;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        U02 u02;
        C59920Tzt c59920TztA04;
        C24750yX.A0G(map, 0);
        if (!(map instanceof C59920Tzt) || (c59920TztA04 = (C59920Tzt) map) == null) {
            if (!(map instanceof U02) || (u02 = (U02) map) == null) {
                super.putAll(map);
                return;
            }
            c59920TztA04 = u02.A04();
        }
        TGR tgr = new TGR();
        tgr.A00 = 0;
        int size = size();
        TVx tVx = this.A04;
        TVx tVx2 = c59920TztA04.A01;
        C24750yX.A0K(tVx2, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.A04 = tVx.A0E(this, tVx2, tgr, 0);
        int size2 = (c59920TztA04.size() + size) - tgr.A00;
        if (size != size2) {
            A05(size2);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.A02 = null;
        TVx tVxA0D = this.A04.A0D(obj, this, AnonymousClass001.A03(obj), 0);
        if (tVxA0D == null) {
            tVxA0D = TVx.A04;
            C24750yX.A0K(tVxA0D, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.A04 = tVxA0D;
        return this.A02;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int size = size();
        TVx tVxA0C = this.A04.A0C(obj, obj2, this, AnonymousClass001.A03(obj), 0);
        if (tVxA0C == null) {
            tVxA0C = TVx.A04;
            C24750yX.A0K(tVxA0C, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.A04 = tVxA0C;
        if (size == size()) {
            return false;
        }
        return true;
    }
}
