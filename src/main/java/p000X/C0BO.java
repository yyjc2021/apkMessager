package p000X;

/* renamed from: X.0BO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0BO implements InterfaceC17470kT {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC43091uq A01;

    public C0BO(InterfaceC43091uq interfaceC43091uq, int i) {
        this.A01 = interfaceC43091uq;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0BT c0bt;
        if (interfaceC09350Kg instanceof C0BT) {
            c0bt = (C0BT) interfaceC09350Kg;
            int i = c0bt.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0bt.label = i - Integer.MIN_VALUE;
            } else {
                c0bt = new C0BT(interfaceC09350Kg, this);
            }
        }
        Object obj2 = c0bt.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c0bt.label;
        if (i2 == 0) {
            if (obj2 instanceof C0AK) {
                C0AX.A01(obj2);
            }
            InterfaceC43091uq interfaceC43091uq = this.A01;
            C0BU c0bu = new C0BU(this.A00, obj);
            c0bt.label = 1;
            if (interfaceC43091uq.Cuo(c0bu, c0bt) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                if (obj2 instanceof C0AK) {
                    C0AX.A01(obj2);
                }
                return C0Es.A00;
            }
            C0AX.A01(obj2);
        }
        c0bt.label = 2;
        if (AbstractC43261vF.A00(c0bt) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }
}
