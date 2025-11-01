package p000X;

/* renamed from: X.0BM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0BM implements InterfaceC17470kT {
    public final /* synthetic */ C03G A00;
    public final /* synthetic */ C07460Az A01;
    public final /* synthetic */ InterfaceC17470kT A02;

    public C0BM(C03G c03g, C07460Az c07460Az, InterfaceC17470kT interfaceC17470kT) {
        this.A01 = c07460Az;
        this.A00 = c03g;
        this.A02 = interfaceC17470kT;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0OI c0oi;
        if (interfaceC09350Kg instanceof C0OI) {
            c0oi = (C0OI) interfaceC09350Kg;
            int i = c0oi.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0oi.label = i - Integer.MIN_VALUE;
            } else {
                c0oi = new C0OI(interfaceC09350Kg, this);
            }
        }
        Object obj2 = c0oi.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c0oi.label;
        if (i2 == 0) {
            if (obj2 instanceof C0AK) {
                C0AX.A01(obj2);
            }
            C07460Az c07460Az = this.A01;
            Object objInvoke = c07460Az.A00.invoke(obj);
            C03G c03g = this.A00;
            Object obj3 = c03g.element;
            if (obj3 == AbstractC07280Ac.A01 || !((Boolean) c07460Az.A01.invoke(obj3, objInvoke)).booleanValue()) {
                c03g.element = objInvoke;
                InterfaceC17470kT interfaceC17470kT = this.A02;
                c0oi.label = 1;
                if (interfaceC17470kT.emit(obj, c0oi) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            if (obj2 instanceof C0AK) {
                C0AX.A01(obj2);
            }
        }
        return C0Es.A00;
    }
}
