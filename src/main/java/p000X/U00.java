package p000X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class U00<K, V> extends AbstractC21700s5<K, V> implements PersistentMap.Builder<K, V>, InterfaceC21290rP {
    public int A00;
    public int A01;
    public C59919Tzs A02;
    public TW8 A03;
    public C57378SmI A04;
    public Object A05;

    @Override // p000X.AbstractC21700s5
    public int A00() {
        return this.A01;
    }

    @Override // p000X.AbstractC21700s5
    public Collection A01() {
        C59922Tzv c59922Tzv = new C59922Tzv();
        c59922Tzv.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59922Tzv;
    }

    @Override // p000X.AbstractC21700s5
    public Set A02() {
        U04 u04 = new U04();
        u04.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u04;
    }

    @Override // p000X.AbstractC21700s5
    public Set A03() {
        U06 u06 = new U06();
        u06.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u06;
    }

    public void A04(int i) {
        this.A01 = i;
        this.A00++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        TW8 tw8 = TW8.A04;
        C24750yX.A0K(tw8, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.A03 = tw8;
        A04(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.A03.A0L(obj, AnonymousClass001.A03(obj), 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.A03.A0K(AnonymousClass001.A03(obj), 0, obj);
    }

    @Override // p000X.AbstractC21700s5, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.A05 = null;
        this.A03 = this.A03.A0H(this, obj, obj2, AbstractC56224RyX.A0C(obj), 0);
        return this.A05;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0009  */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.Tzs] */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void putAll(Map map) {
        U00 u00;
        S52 s52;
        if (map instanceof C59919Tzs) {
            ?? r6 = (C59919Tzs) map;
            s52 = r6;
            if (r6 == 0) {
                if (!(map instanceof U00) || (u00 = (U00) map) == null) {
                    super.putAll(map);
                    return;
                }
                S57 s57 = (S57) u00;
                TW8 tw8 = s57.A03;
                S52 s522 = s57.A00;
                TW8 tw82 = s522.A00;
                S52 s523 = s522;
                if (tw8 != tw82) {
                    s57.A04 = new C57378SmI();
                    s523 = new S52(tw8, s57.size());
                }
                s57.A00 = s523;
                s52 = s523;
            }
        }
        TGE tge = new TGE();
        tge.A00 = 0;
        int size = size();
        TW8 tw83 = this.A03;
        TW8 tw84 = s52.A00;
        C24750yX.A0K(tw84, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.A03 = tw83.A0F(this, tw84, tge, 0);
        int size2 = (s52.size() + size) - tge.A00;
        if (size != size2) {
            A04(size2);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.A05 = null;
        TW8 tw8A0G = this.A03.A0G(this, obj, AnonymousClass001.A03(obj), 0);
        if (tw8A0G == null) {
            tw8A0G = TW8.A04;
            C24750yX.A0K(tw8A0G, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.A03 = tw8A0G;
        return this.A05;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int size = size();
        TW8 tw8A0I = this.A03.A0I(this, obj, obj2, AnonymousClass001.A03(obj), 0);
        if (tw8A0I == null) {
            tw8A0I = TW8.A04;
            C24750yX.A0K(tw8A0I, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.A03 = tw8A0I;
        if (size == size()) {
            return false;
        }
        return true;
    }
}
