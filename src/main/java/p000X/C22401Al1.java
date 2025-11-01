package p000X;

/* renamed from: X.Al1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22401Al1 implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f881$t;
    public final Object A00;

    public C22401Al1(InterfaceC17500kW interfaceC17500kW, int i) {
        this.f881$t = i;
        this.A00 = interfaceC17500kW;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f881$t;
        InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A00;
        switch (i2) {
            case 0:
                i = 4;
                break;
            case 1:
                i = 5;
                break;
            default:
                i = 63;
                break;
        }
        Object objCollect = interfaceC17500kW.collect(C22412AlC.A00(interfaceC17470kT, i), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}
