package p000X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzu */
/* loaded from: classes11.dex */
public final class C59921Tzu<K, V> extends AbstractC21040qy<K, V> implements InterfaceC44807L6m<K, V> {
    public static final C59921Tzu A03;
    public Object A00;
    public Object A01;
    public C59920Tzt A02;

    static {
        TKJ tkj = TKJ.A00;
        C59920Tzt c59920Tzt = C59920Tzt.A02;
        C24750yX.A0K(c59920Tzt, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        C24750yX.A0G(c59920Tzt, 3);
        C59921Tzu c59921Tzu = new C59921Tzu();
        c59921Tzu.A00 = tkj;
        c59921Tzu.A01 = tkj;
        c59921Tzu.A02 = c59920Tzt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c59921Tzu;
    }

    @Override // p000X.AbstractC21040qy
    public int A00() {
        return this.A02.size();
    }

    @Override // p000X.AbstractC21040qy
    public /* bridge */ /* synthetic */ Collection A01() {
        C59914Tzn c59914Tzn = new C59914Tzn();
        c59914Tzn.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59914Tzn;
    }

    @Override // p000X.AbstractC21040qy
    public final Set A02() {
        U0E u0e = new U0E();
        u0e.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u0e;
    }

    @Override // p000X.AbstractC21040qy
    public /* bridge */ /* synthetic */ Set A03() {
        U0F u0f = new U0F();
        u0f.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u0f;
    }

    @Override // p000X.AbstractC21040qy, java.util.Map
    public boolean containsKey(Object obj) {
        return this.A02.containsKey(obj);
    }

    @Override // p000X.AbstractC21040qy, java.util.Map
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
            tVx = this.A02.A01;
            tVx2 = ((C59921Tzu) obj).A02.A01;
            function2 = C60032U4s.A00;
        } else if (map instanceof U01) {
            tVx = this.A02.A01;
            tVx2 = ((U01) obj).A02.A04;
            function2 = C60033U4t.A00;
        } else if (map instanceof C59920Tzt) {
            tVx = this.A02.A01;
            tVx2 = ((C59920Tzt) obj).A01;
            function2 = C60034U4u.A00;
        } else {
            if (!(map instanceof U02)) {
                return super.equals(obj);
            }
            tVx = this.A02.A01;
            tVx2 = ((U02) obj).A04;
            function2 = C60035U4v.A00;
        }
        return tVx.A0G(function2, tVx2);
    }

    @Override // p000X.AbstractC21040qy, java.util.Map
    public Object get(Object obj) {
        C58389TCp c58389TCp = (C58389TCp) this.A02.get(obj);
        if (c58389TCp != null) {
            return c58389TCp.A02;
        }
        return null;
    }
}
