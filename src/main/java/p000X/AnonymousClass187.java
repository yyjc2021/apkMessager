package p000X;

/* renamed from: X.187, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass187 implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f73$t;
    public final Object A00;

    public AnonymousClass187(Object obj, int i) {
        this.f73$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Object objCollect = this.f73$t != 0 ? ((InterfaceC17500kW) this.A00).collect(new C271517y(interfaceC17470kT, 1), interfaceC09350Kg) : interfaceC17470kT.emit(this.A00, interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}
