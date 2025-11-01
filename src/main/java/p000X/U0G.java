package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlinx.collections.immutable.PersistentSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U0G<E> extends AbstractC20780qW<E> implements PersistentSet<E>, Collection, C0SI {
    public static final U0G A03;
    public Object A00;
    public Object A01;
    public C59920Tzt A02;

    static {
        TKJ tkj = TKJ.A00;
        C59920Tzt c59920Tzt = C59920Tzt.A02;
        C24750yX.A0K(c59920Tzt, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        C24750yX.A0G(c59920Tzt, 3);
        U0G u0g = new U0G();
        u0g.A00 = tkj;
        u0g.A01 = tkj;
        u0g.A02 = c59920Tzt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = u0g;
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A02.size();
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.A02.containsKey(obj);
    }

    @Override // p000X.AbstractC20780qW, java.util.Collection, java.util.Set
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
            tVx = this.A02.A01;
            tVx2 = ((U0G) obj).A02.A01;
            function2 = U50.A00;
        } else {
            if (!(set instanceof U05)) {
                return super.equals(obj);
            }
            tVx = this.A02.A01;
            tVx2 = ((U05) obj).A02.A04;
            function2 = U51.A00;
        }
        return tVx.A0G(function2, tVx2);
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        Object obj = this.A00;
        C59920Tzt c59920Tzt = this.A02;
        C24750yX.A0G(c59920Tzt, 2);
        Tx8 tx8 = new Tx8();
        tx8.A01 = obj;
        tx8.A02 = c59920Tzt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tx8;
    }
}
