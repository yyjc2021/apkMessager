package p000X;

/* renamed from: X.0Ay */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC07450Ay {
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, C4CZ c4cz, InterfaceC17470kT interfaceC17470kT) throws Throwable {
        Object objA01 = A01(interfaceC09350Kg, c4cz, interfaceC17470kT, true);
        return objA01 != C0AY.A02 ? C0Es.A00 : objA01;
    }

    public static final C17460kS A03(C4CZ c4cz) {
        return new C17460kS(c4cz, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x007c A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:68:0x0036, B:70:0x003a, B:78:0x005c, B:84:0x0074, B:86:0x007c, B:81:0x006d, B:83:0x0071, B:77:0x0058), top: B:105:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x008e -> B:78:0x005c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(InterfaceC09350Kg interfaceC09350Kg, C4CZ c4cz, InterfaceC17470kT interfaceC17470kT, boolean z) throws Throwable {
        C0B2 c0b2;
        C43161ux c43161uxBcq;
        if (interfaceC09350Kg instanceof C0B2) {
            c0b2 = (C0B2) interfaceC09350Kg;
            int i = c0b2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0b2.label = i - Integer.MIN_VALUE;
            } else {
                c0b2 = new C0B2(interfaceC09350Kg);
            }
        }
        Object objA01 = c0b2.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c0b2.label;
        try {
            if (i2 == 0) {
                if (objA01 instanceof C0AK) {
                    C0AX.A01(objA01);
                }
                if (interfaceC17470kT instanceof C0B5) {
                    throw ((C0B5) interfaceC17470kT).A00;
                }
                c43161uxBcq = c4cz.Bcq();
            } else if (i2 == 1) {
                z = c0b2.Z$0;
                c43161uxBcq = (C43161ux) c0b2.L$2;
                c4cz = (C4CZ) c0b2.L$1;
                interfaceC17470kT = (InterfaceC17470kT) c0b2.L$0;
                if (objA01 instanceof C0AK) {
                    C0AX.A01(objA01);
                }
                if (((Boolean) objA01).booleanValue()) {
                    if (z) {
                        AbstractC111445Km.A00(null, c4cz);
                    }
                    return C0Es.A00;
                }
                Object objA00 = c43161uxBcq.A00();
                c0b2.L$0 = interfaceC17470kT;
                c0b2.L$1 = c4cz;
                c0b2.L$2 = c43161uxBcq;
                c0b2.Z$0 = z;
                c0b2.label = 2;
                if (interfaceC17470kT.emit(objA00, c0b2) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                z = c0b2.Z$0;
                c43161uxBcq = (C43161ux) c0b2.L$2;
                c4cz = (C4CZ) c0b2.L$1;
                interfaceC17470kT = (InterfaceC17470kT) c0b2.L$0;
                if (objA01 instanceof C0AK) {
                    C0AX.A01(objA01);
                }
            }
            c0b2.L$0 = interfaceC17470kT;
            c0b2.L$1 = c4cz;
            c0b2.L$2 = c43161uxBcq;
            c0b2.Z$0 = z;
            c0b2.label = 1;
            objA01 = c43161uxBcq.A01(c0b2);
            if (objA01 == c0ay) {
                return c0ay;
            }
            if (((Boolean) objA01).booleanValue()) {
            }
        } finally {
        }
    }
}
