package p000X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzt */
/* loaded from: classes11.dex */
public final class C59920Tzt<K, V> extends AbstractC21040qy<K, V> implements InterfaceC44807L6m<K, V> {
    public static final C59920Tzt A02;
    public int A00;
    public TVx A01;

    static {
        TVx tVx = TVx.A04;
        C24750yX.A0G(tVx, 1);
        C59920Tzt c59920Tzt = new C59920Tzt();
        c59920Tzt.A01 = tVx;
        c59920Tzt.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c59920Tzt;
    }

    @Override // p000X.AbstractC21040qy
    public int A00() {
        return this.A00;
    }

    @Override // p000X.AbstractC21040qy
    public /* bridge */ /* synthetic */ Collection A01() {
        C59913Tzm c59913Tzm = new C59913Tzm();
        c59913Tzm.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59913Tzm;
    }

    @Override // p000X.AbstractC21040qy
    public final Set A02() {
        U0C u0c = new U0C();
        u0c.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u0c;
    }

    @Override // p000X.AbstractC21040qy
    public /* bridge */ /* synthetic */ Set A03() {
        U0D u0d = new U0D();
        u0d.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u0d;
    }

    @Override // p000X.AbstractC21040qy, java.util.Map
    public boolean containsKey(Object obj) {
        return this.A01.A0F(obj, AnonymousClass001.A03(obj), 0);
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
            tVx = this.A01;
            tVx2 = ((C59921Tzu) obj).A02.A01;
            function2 = C60024U4k.A00;
        } else if (map instanceof U01) {
            tVx = this.A01;
            tVx2 = ((U01) obj).A02.A04;
            function2 = C60025U4l.A00;
        } else if (map instanceof C59920Tzt) {
            tVx = this.A01;
            tVx2 = ((C59920Tzt) obj).A01;
            function2 = C60026U4m.A00;
        } else {
            if (!(map instanceof U02)) {
                return super.equals(obj);
            }
            tVx = this.A01;
            tVx2 = ((U02) obj).A04;
            function2 = C60027U4n.A00;
        }
        return tVx.A0G(function2, tVx2);
    }

    @Override // p000X.AbstractC21040qy, java.util.Map
    public Object get(Object obj) {
        return this.A01.A09(AnonymousClass001.A03(obj), 0, obj);
    }
}
