package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes10.dex */
public final class RZZ implements InterfaceC44503Kxl {
    public final AbstractC24230xQ A00;

    public RZZ(AbstractC24230xQ abstractC24230xQ) {
        this.A00 = abstractC24230xQ;
    }

    @Override // p000X.InterfaceC44503Kxl
    @NeverInline
    public Object DGB(Object obj, Object obj2) {
        AbstractC24230xQ abstractC24230xQ = this.A00;
        Object obj3 = abstractC24230xQ.get(obj);
        if (obj3 == null) {
            abstractC24230xQ.A02(obj, obj2);
        } else if (!obj3.equals(obj2)) {
            return obj3;
        }
        return null;
    }

    @Override // p000X.InterfaceC44503Kxl
    public String getName() {
        return this.A00.name;
    }
}
