package p000X;

/* renamed from: X.0O7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0O7 extends AbstractC09140Jd {
    @Override // p000X.AbstractC09230Jo
    public InterfaceC17500kW A08() {
        return ((AbstractC09140Jd) this).A00;
    }

    @Override // p000X.AbstractC09230Jo
    public AbstractC09230Jo A09(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        return new C0O7(num, interfaceC09530Lf, ((AbstractC09140Jd) this).A00, i);
    }

    @Override // p000X.AbstractC09140Jd
    public Object A0A(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Object objCollect = ((AbstractC09140Jd) this).A00.collect(interfaceC17470kT, interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}
