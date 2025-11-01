package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.2L6 */
/* loaded from: classes2.dex */
public final class C2L6 extends AbstractC88674Bj implements Serializable {
    public static final long serialVersionUID = 1;
    public final Map _children;

    public C2L6(C38941mF c38941mF) {
        super(c38941mF);
        this._children = new LinkedHashMap();
    }

    private Map A00(AbstractC90784Lo abstractC90784Lo) {
        if (abstractC90784Lo._config._datatypeFeatures.A00(EnumC38771ly.WRITE_PROPERTIES_SORTED) && !this._children.isEmpty()) {
            Map map = this._children;
            if (!(map instanceof TreeMap)) {
                return new TreeMap(map);
            }
        }
        return this._children;
    }

    private void A01(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, boolean z, boolean z2) {
        Iterator itA12 = AnonymousClass001.A12(A00(abstractC90784Lo));
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) entryA13.getValue();
            if (!z || !abstractC38141kx.A0U() || !abstractC38141kx.A02()) {
                if (!z2 || !abstractC38141kx.A0a()) {
                    c4mk.A16(AnonymousClass001.A0j(entryA13));
                    abstractC38141kx.Cvg(c4mk, abstractC90784Lo);
                }
            }
        }
    }

    @Override // p000X.C4Fz
    public boolean A02() {
        return this._children.isEmpty();
    }

    @Override // p000X.AbstractC38141kx
    public int A08() {
        return this._children.size();
    }

    @Override // p000X.AbstractC38141kx
    public AbstractC38141kx A0E(int i) {
        return null;
    }

    @Override // p000X.AbstractC38141kx
    public AbstractC38141kx A0F(String str) {
        AbstractC38141kx abstractC38141kxA0F = (AbstractC38141kx) this._children.get(str);
        if (abstractC38141kxA0F == null) {
            Iterator itA0u = C18O.A0u(this._children);
            while (itA0u.hasNext()) {
                abstractC38141kxA0F = ((AbstractC38141kx) itA0u.next()).A0F(str);
                if (abstractC38141kxA0F != null) {
                }
            }
            return null;
        }
        return abstractC38141kxA0F;
    }

    @Override // p000X.AbstractC38141kx
    public AbstractC38141kx A0G(String str) {
        return (AbstractC38141kx) this._children.get(str);
    }

    @Override // p000X.AbstractC38141kx
    public AbstractC38141kx A0H(String str) {
        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) this._children.get(str);
        return abstractC38141kx == null ? C126875yP.A00 : abstractC38141kx;
    }

    @Override // p000X.AbstractC38141kx
    public EnumC56012eo A0I() {
        return EnumC56012eo.OBJECT;
    }

    @Override // p000X.AbstractC38141kx
    public Iterator A0O() {
        return C18O.A0u(this._children);
    }

    @Override // p000X.AbstractC38141kx
    public Iterator A0P() {
        return C18O.A0v(this._children);
    }

    @Override // p000X.AbstractC38141kx
    public Iterator A0Q() {
        return this._children.entrySet().iterator();
    }

    @Override // p000X.AbstractC38141kx
    public final boolean A0Y() {
        return true;
    }

    @Override // p000X.AbstractC38141kx
    /* renamed from: A0h */
    public C2L6 A0D() {
        C2L6 c2l6 = new C2L6(this._nodeFactory);
        Iterator itA12 = AnonymousClass001.A12(this._children);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c2l6._children.put(entryA13.getKey(), ((AbstractC38141kx) entryA13.getValue()).A0D());
        }
        return c2l6;
    }

    @Deprecated
    public void A0i(AbstractC38141kx abstractC38141kx, String str) {
        if (abstractC38141kx == null) {
            abstractC38141kx = C105504xM.A00;
        }
        this._children.put(str, abstractC38141kx);
    }

    public void A0j(Integer num, String str) {
        this._children.put(str, num == null ? C105504xM.A00 : C2R8.A00(num.intValue()));
    }

    public void A0k(Long l, String str) {
        this._children.put(str, l == null ? C105504xM.A00 : new C2L9(l.longValue()));
    }

    public void A0l(String str, double d) {
        this._children.put(str, new C110555Gj(d));
    }

    public void A0m(String str, float f) {
        C91994Rk c91994Rk = new C91994Rk();
        c91994Rk._value = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this._children.put(str, c91994Rk);
    }

    public void A0n(String str, int i) {
        this._children.put(str, C2R8.A00(i));
    }

    public void A0o(String str, long j) {
        this._children.put(str, new C2L9(j));
    }

    public void A0p(String str, Boolean bool) {
        this._children.put(str, bool == null ? C105504xM.A00 : bool.booleanValue() ? C77863jZ.A01 : C77863jZ.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.4xM] */
    public void A0q(String str, Float f) {
        C91994Rk c91994Rk;
        if (f == null) {
            c91994Rk = C105504xM.A00;
        } else {
            float fFloatValue = f.floatValue();
            C91994Rk c91994Rk2 = new C91994Rk();
            c91994Rk2._value = fFloatValue;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c91994Rk = c91994Rk2;
        }
        this._children.put(str, c91994Rk);
    }

    public void A0r(String str, String str2) {
        this._children.put(str, str2 == null ? C105504xM.A00 : C2R9.A00(str2));
    }

    public void A0s(String str, boolean z) {
        this._children.put(str, z ? C77863jZ.A01 : C77863jZ.A00);
    }

    @Override // p000X.InterfaceC89754Go
    public EnumC39391nP AAH() {
        return EnumC39391nP.A06;
    }

    @Override // p000X.InterfaceC89754Go
    public /* bridge */ /* synthetic */ InterfaceC89754Go AWA(String str) {
        return A0G(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0024  */
    @Override // p000X.C45C, p000X.C4L4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        if (abstractC90784Lo != null) {
            EnumC38901mB enumC38901mB = EnumC38901mB.WRITE_EMPTY_JSON_ARRAYS;
            C38791m0 c38791m0 = abstractC90784Lo._config;
            boolean zA0I = c38791m0.A0I(enumC38901mB);
            boolean z = !zA0I;
            boolean zA00 = c38791m0._datatypeFeatures.A00(EnumC38771ly.WRITE_NULL_PROPERTIES);
            boolean z2 = !zA00;
            if (zA0I && zA00) {
                c4mk.A13(this);
                for (Map.Entry entry : A00(abstractC90784Lo).entrySet()) {
                    C4Fz c4Fz = (C4Fz) entry.getValue();
                    c4mk.A16((String) entry.getKey());
                    c4Fz.Cvg(c4mk, abstractC90784Lo);
                }
            } else {
                c4mk.A13(this);
                A01(c4mk, abstractC90784Lo, z, z2);
            }
        }
        c4mk.A0j();
    }

    @Override // p000X.C4L4
    public void Cvi(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc) {
        boolean z;
        boolean z2;
        if (abstractC90784Lo != null) {
            EnumC38901mB enumC38901mB = EnumC38901mB.WRITE_EMPTY_JSON_ARRAYS;
            C38791m0 c38791m0 = abstractC90784Lo._config;
            z = !c38791m0.A0I(enumC38901mB);
            z2 = !c38791m0._datatypeFeatures.A00(EnumC38771ly.WRITE_NULL_PROPERTIES);
        } else {
            z = false;
            z2 = false;
        }
        C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, abstractC111145Jc.A03(EnumC39391nP.A06, this));
        if (z || z2) {
            A01(c4mk, abstractC90784Lo, z, z2);
        } else {
            Iterator itA12 = AnonymousClass001.A12(A00(abstractC90784Lo));
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C4Fz c4Fz = (C4Fz) entryA13.getValue();
                c4mk.A16(AnonymousClass001.A0j(entryA13));
                c4Fz.Cvg(c4mk, abstractC90784Lo);
            }
        }
        abstractC111145Jc.A02(c4mk, c4ulA01);
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C2L6)) {
            return false;
        }
        return this._children.equals(((C2L6) obj)._children);
    }

    @Override // p000X.C45C
    public int hashCode() {
        return this._children.hashCode();
    }
}
