package p000X;

/* renamed from: X.DjT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28953DjT implements InterfaceC17500kW {
    public final /* synthetic */ InterfaceC17500kW A00;
    public final /* synthetic */ String[] A01;

    public C28953DjT(InterfaceC17500kW interfaceC17500kW, String[] strArr) {
        this.A00 = interfaceC17500kW;
        this.A01 = strArr;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Object objCollect = this.A00.collect(new C22376Akc(this.A01, interfaceC17470kT, 0), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}
