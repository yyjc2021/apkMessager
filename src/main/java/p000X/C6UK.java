package p000X;

/* renamed from: X.6UK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UK extends C79Z implements InterfaceC162557iv {
    public boolean A00;
    public boolean A01;
    public final InterfaceC164967n3 A02;
    public final InterfaceC165037nE A03;

    public C6UK(InterfaceC163697ks interfaceC163697ks, InterfaceC165037nE interfaceC165037nE, InterfaceC164967n3 interfaceC164967n3) {
        interfaceC163697ks.Cm5(this);
        this.A03 = interfaceC165037nE;
        this.A02 = interfaceC164967n3;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000c  */
    @Override // p000X.InterfaceC162557iv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DCX(boolean z) {
        boolean z2;
        if (z || !this.A00) {
            z2 = false;
        } else {
            z2 = true;
            if (!this.A01) {
            }
        }
        this.A00 = z;
        if (z2) {
            this.A03.Clu("delayed_update");
            this.A01 = false;
        }
    }
}
