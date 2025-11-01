package p000X;

import com.google.common.base.Supplier;

/* loaded from: classes10.dex */
public final class RE7 implements Supplier {

    /* renamed from: $t */
    public final int f3185$t;
    public final Object A00;
    public final Object A01;

    public RE7(Object obj, Object obj2, int i) {
        this.f3185$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        if (3 - this.f3185$t == 0) {
            return new RHV((InterfaceC55766Rp1) this.A01, ((C52703Prv) this.A00).A04);
        }
        try {
            return (InterfaceC56092Rvh) ((Class) this.A00).getConstructor(InterfaceC55766Rp1.class).newInstance((InterfaceC55766Rp1) this.A01);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
