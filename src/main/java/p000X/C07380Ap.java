package p000X;

/* renamed from: X.0Ap */
/* loaded from: classes.dex */
public final class C07380Ap implements InterfaceC17500kW, InterfaceC12090Wz, InterfaceC17490kV {
    public final InterfaceC880948m A00;
    public final /* synthetic */ InterfaceC12090Wz A01;

    @Override // p000X.InterfaceC17490kV
    public InterfaceC17500kW AVh(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        return ((i == 0 || i == -3) && num == C0RG.A00) ? this : new C0O7(num, interfaceC09530Lf, this, i);
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        return this.A01.collect(interfaceC17470kT, interfaceC09350Kg);
    }

    public C07380Ap(InterfaceC880948m interfaceC880948m, InterfaceC12090Wz interfaceC12090Wz) {
        this.A01 = interfaceC12090Wz;
        this.A00 = interfaceC880948m;
    }
}
