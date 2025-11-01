package p000X;

/* renamed from: X.Kba, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43248Kba implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f2479$t;
    public final Object A00;
    public final Object A01;

    public C43248Kba(Object obj, Object obj2, int i) {
        this.f2479$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f2479$t;
        InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A00;
        Object obj = this.A01;
        switch (i2) {
            case 0:
                i = 4;
                break;
            case 1:
                i = 10;
                break;
            case 2:
                i = 15;
                break;
            case 3:
                i = 16;
                break;
            case 4:
                i = 19;
                break;
            default:
                i = 20;
                break;
        }
        Object objCollect = interfaceC17500kW.collect(new C43258Kbm(obj, interfaceC17470kT, i), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}
