package p000X;

/* renamed from: X.0UZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0UZ implements InterfaceC17470kT {
    public final /* synthetic */ InterfaceC880948m A00;
    public final /* synthetic */ C4KY A01;
    public final /* synthetic */ C0BA A02;
    public final /* synthetic */ OXN A03;

    public C0UZ(InterfaceC880948m interfaceC880948m, C4KY c4ky, C0BA c0ba, OXN oxn) {
        this.A00 = interfaceC880948m;
        this.A03 = oxn;
        this.A01 = c4ky;
        this.A02 = c0ba;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    @Override // p000X.InterfaceC17470kT
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        C11360Ua c11360Ua;
        C0UZ c0uz;
        if (interfaceC09350Kg instanceof C11360Ua) {
            c11360Ua = (C11360Ua) interfaceC09350Kg;
            int i = c11360Ua.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c11360Ua.label = i - Integer.MIN_VALUE;
            } else {
                c11360Ua = new C11360Ua(interfaceC09350Kg, this);
            }
        }
        Object obj = c11360Ua.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c11360Ua.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            InterfaceC880948m interfaceC880948m = this.A00;
            if (interfaceC880948m != null) {
                AbstractC42861uR.A02(interfaceC880948m);
            }
            OXN oxn = this.A03;
            c11360Ua.L$0 = this;
            c11360Ua.L$1 = interfaceC17500kW;
            c11360Ua.label = 1;
            if (oxn.A3m(c11360Ua) == c0ay) {
                return c0ay;
            }
            c0uz = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            interfaceC17500kW = (InterfaceC17500kW) c11360Ua.L$1;
            c0uz = (C0UZ) c11360Ua.L$0;
            C0AX.A01(obj);
        }
        AbstractC42681u7.A02(null, null, new C11370Ub(null, interfaceC17500kW, c0uz.A02, c0uz.A03), c0uz.A01, 3);
        return C0Es.A00;
    }
}
