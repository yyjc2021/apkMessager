package p000X;

/* renamed from: X.0Ad */
/* loaded from: classes.dex */
public final class C07290Ad implements C0WF, InterfaceC17500kW, InterfaceC17490kV {
    public final InterfaceC880948m A00;
    public final /* synthetic */ C0WF A01;

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0019, code lost:
    
        if (r2 == p000X.C0RG.A00) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0009  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0017  */
    @Override // p000X.InterfaceC17490kV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC17500kW AVh(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        if (i >= 0) {
            if (i < 2) {
                if (num != C0RG.A01) {
                    if (i == 0) {
                    }
                }
                return this;
            }
            return new C0O7(num, interfaceC09530Lf, this, i);
        }
        if (i != -2) {
            if (i == -3) {
            }
            return new C0O7(num, interfaceC09530Lf, this, i);
        }
        if (num != C0RG.A01) {
        }
        return this;
    }

    @Override // p000X.InterfaceC12090Wz, p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        return this.A01.collect(interfaceC17470kT, interfaceC09350Kg);
    }

    @Override // p000X.C0WF
    public Object getValue() {
        return this.A01.getValue();
    }

    public C07290Ad(InterfaceC880948m interfaceC880948m, C0WF c0wf) {
        this.A01 = c0wf;
        this.A00 = interfaceC880948m;
    }
}
