package p000X;

/* renamed from: X.DjV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28955DjV implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f1409$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C28955DjV(int i, Object obj, Object obj2, Object obj3) {
        this.f1409$t = i;
        this.A01 = obj3;
        this.A02 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f1409$t;
        InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A01;
        Object obj = this.A02;
        Object obj2 = this.A00;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 7;
                break;
            default:
                i = 10;
                break;
        }
        Object objCollect = interfaceC17500kW.collect(new C28965Djj(i, interfaceC17470kT, obj, obj2), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}
