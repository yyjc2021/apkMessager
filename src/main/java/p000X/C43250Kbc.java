package p000X;

/* renamed from: X.Kbc */
/* loaded from: classes8.dex */
public final class C43250Kbc implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f2480$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C43250Kbc(C41610JkQ c41610JkQ, String str, InterfaceC17500kW interfaceC17500kW, int i) {
        this.f2480$t = i;
        this.A00 = interfaceC17500kW;
        this.A01 = c41610JkQ;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Object objCollect = ((InterfaceC17500kW) this.A00).collect(new C43254Kbh(this.A01, interfaceC17470kT, this.A02, this.f2480$t != 0 ? 3 : 1), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}
