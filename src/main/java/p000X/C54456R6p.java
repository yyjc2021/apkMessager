package p000X;

/* renamed from: X.R6p, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54456R6p implements InterfaceC55934Rsl {
    public volatile InterfaceC55686Rmn A00;

    @Override // p000X.InterfaceC55934Rsl
    public void C6u() {
    }

    @Override // p000X.InterfaceC55934Rsl
    public void D5F(Integer num) {
    }

    @Override // p000X.InterfaceC55934Rsl
    public void DBf(InterfaceC55686Rmn interfaceC55686Rmn) {
        this.A00 = interfaceC55686Rmn;
    }

    @Override // p000X.InterfaceC55934Rsl
    public void onFrameAvailable() {
        InterfaceC55686Rmn interfaceC55686Rmn = this.A00;
        if (interfaceC55686Rmn != null) {
            interfaceC55686Rmn.Cpw();
        }
    }

    @Override // p000X.InterfaceC55934Rsl
    public void stop() {
        this.A00 = null;
    }
}
