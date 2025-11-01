package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.3i9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77173i9 extends AbstractC88674Bj implements Serializable {
    public static final long serialVersionUID = 1;
    public final List _children;

    public C77173i9(C38941mF c38941mF) {
        super(c38941mF);
        this._children = new ArrayList();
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
    public /* bridge */ /* synthetic */ AbstractC38141kx A0D() {
        C77173i9 c77173i9 = new C77173i9(this._nodeFactory, this._children.size());
        Iterator it = this._children.iterator();
        while (it.hasNext()) {
            c77173i9._children.add(((AbstractC38141kx) it.next()).A0D());
        }
        return c77173i9;
    }

    @Override // p000X.AbstractC38141kx
    @NeverInline
    public AbstractC38141kx A0E(int i) {
        if (i < 0 || i >= this._children.size()) {
            return null;
        }
        return (AbstractC38141kx) this._children.get(i);
    }

    @Override // p000X.AbstractC38141kx
    public AbstractC38141kx A0F(String str) {
        Iterator it = this._children.iterator();
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kxA0F = ((AbstractC38141kx) it.next()).A0F(str);
            if (abstractC38141kxA0F != null) {
                return abstractC38141kxA0F;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC38141kx
    public AbstractC38141kx A0G(String str) {
        return null;
    }

    @Override // p000X.AbstractC38141kx
    public AbstractC38141kx A0H(String str) {
        return C126875yP.A00;
    }

    @Override // p000X.AbstractC38141kx
    public EnumC56012eo A0I() {
        return EnumC56012eo.ARRAY;
    }

    @Override // p000X.AbstractC38141kx
    public Iterator A0O() {
        return this._children.listIterator();
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0U() {
        return true;
    }

    public void A0h(AbstractC38141kx abstractC38141kx) {
        if (abstractC38141kx == null) {
            abstractC38141kx = C105504xM.A00;
        }
        this._children.add(abstractC38141kx);
    }

    public void A0i(String str) {
        this._children.add(str == null ? C105504xM.A00 : C2R9.A00(str));
    }

    @Override // p000X.InterfaceC89754Go
    public EnumC39391nP AAH() {
        return EnumC39391nP.A05;
    }

    @Override // p000X.InterfaceC89754Go
    public /* bridge */ /* synthetic */ InterfaceC89754Go AWA(String str) {
        return null;
    }

    @Override // p000X.C4L4
    public void Cvi(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc) {
        C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, abstractC111145Jc.A03(EnumC39391nP.A05, this));
        Iterator it = this._children.iterator();
        while (it.hasNext()) {
            ((C45C) ((AbstractC38141kx) it.next())).Cvg(c4mk, abstractC90784Lo);
        }
        abstractC111145Jc.A02(c4mk, c4ulA01);
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C77173i9)) {
            return false;
        }
        return this._children.equals(((C77173i9) obj)._children);
    }

    @Override // p000X.C45C
    public int hashCode() {
        return this._children.hashCode();
    }

    public C77173i9(C38941mF c38941mF, int i) {
        super(c38941mF);
        this._children = AnonymousClass001.A0u(i);
    }
}
