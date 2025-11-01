package p000X;

/* renamed from: X.0OG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0OG implements InterfaceC17470kT {
    public final /* synthetic */ C03G A00;
    public final /* synthetic */ InterfaceC17470kT A01;

    public C0OG(C03G c03g, InterfaceC17470kT interfaceC17470kT) {
        this.A01 = interfaceC17470kT;
        this.A00 = c03g;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C0OH c0oh;
        C0OG c0og;
        if (interfaceC09350Kg instanceof C0OH) {
            c0oh = (C0OH) interfaceC09350Kg;
            int i = c0oh.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0oh.label = i - Integer.MIN_VALUE;
            } else {
                c0oh = new C0OH(interfaceC09350Kg, this);
            }
        }
        Object obj2 = c0oh.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c0oh.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c0og = (C0OG) c0oh.L$0;
            try {
                C0AX.A01(obj2);
                return C0Es.A00;
            } catch (Throwable th) {
                th = th;
                c0og.A00.element = th;
                throw th;
            }
        }
        if (obj2 instanceof C0AK) {
            C0AX.A01(obj2);
        }
        try {
            InterfaceC17470kT interfaceC17470kT = this.A01;
            c0oh.L$0 = this;
            c0oh.label = 1;
            if (interfaceC17470kT.emit(obj, c0oh) == c0ay) {
                return c0ay;
            }
            return C0Es.A00;
        } catch (Throwable th2) {
            th = th2;
            c0og = this;
            c0og.A00.element = th;
            throw th;
        }
    }
}
