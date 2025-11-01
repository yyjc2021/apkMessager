package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.0Af */
/* loaded from: classes.dex */
public final class C07310Af extends AbstractC09140Jd {
    public final Function3 A00;

    @Override // p000X.AbstractC09140Jd
    public Object A0A(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00 = AbstractC42831uN.A00(interfaceC09350Kg, new C0BJ(null, interfaceC17470kT, this));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }

    @Override // p000X.AbstractC09230Jo
    public AbstractC09230Jo A09(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        return new C07310Af(num, interfaceC09530Lf, this.A00, ((AbstractC09140Jd) this).A00, i);
    }

    public C07310Af(Integer num, InterfaceC09530Lf interfaceC09530Lf, Function3 function3, InterfaceC17500kW interfaceC17500kW, int i) {
        super(num, interfaceC09530Lf, interfaceC17500kW, i);
        this.A00 = function3;
    }
}
