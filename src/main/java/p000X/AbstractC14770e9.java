package p000X;

/* renamed from: X.0e9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC14770e9 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0AY A00(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, InterfaceC17470kT interfaceC17470kT) {
        C15030eZ c15030eZ;
        if (interfaceC09350Kg instanceof C15030eZ) {
            c15030eZ = (C15030eZ) interfaceC09350Kg;
            int i = c15030eZ.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c15030eZ.label = i - Integer.MIN_VALUE;
            } else {
                c15030eZ = new C15030eZ(interfaceC09350Kg);
            }
        }
        Object obj3 = c15030eZ.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c15030eZ.label;
        if (i2 == 0) {
            C0AX.A01(obj3);
            c15030eZ.L$0 = obj2;
            c15030eZ.label = 1;
            if (interfaceC17470kT.emit(obj, c15030eZ) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            obj2 = c15030eZ.L$0;
            C0AX.A01(obj3);
        }
        throw new C11600Uy(obj2);
    }
}
