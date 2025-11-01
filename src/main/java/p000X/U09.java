package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U09<E> extends AbstractC20780qW<E> implements UE1<E> {
    public static final U09 A03;
    public final C59919Tzs A00;
    public final Object A01;
    public final Object A02;

    static {
        C58478TIi c58478TIi = C58478TIi.A00;
        C59919Tzs c59919Tzs = C59919Tzs.A02;
        C24750yX.A0K(c59919Tzs, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        A03 = new U09(c59919Tzs, c58478TIi, c58478TIi);
    }

    public U09(C59919Tzs c59919Tzs, Object obj, Object obj2) {
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = c59919Tzs;
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.A00.containsKey(obj);
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        Object obj = this.A01;
        C59919Tzs c59919Tzs = this.A00;
        Tx7 tx7 = new Tx7();
        tx7.A00 = obj;
        tx7.A01 = c59919Tzs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tx7;
    }
}
