package p000X;

/* renamed from: X.0R1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0R1 implements InterfaceC17470kT {
    public final /* synthetic */ C4KY A00;

    public C0R1(C4KY c4ky) {
        this.A00 = c4ky;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0R5 c0r5;
        if (interfaceC09350Kg instanceof C0R5) {
            c0r5 = (C0R5) interfaceC09350Kg;
            int i = c0r5.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0r5.label = i - Integer.MIN_VALUE;
            } else {
                c0r5 = new C0R5(interfaceC09350Kg, this);
            }
        }
        Object obj2 = c0r5.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c0r5.label;
        if (i2 == 0) {
            if (obj2 instanceof C0AK) {
                C0AX.A01(obj2);
            }
            C4KY c4ky = this.A00;
            if (obj == null) {
                obj = AbstractC07280Ac.A01;
            }
            c0r5.label = 1;
            if (c4ky.Cuo(obj, c0r5) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj2);
        }
        return C0Es.A00;
    }
}
