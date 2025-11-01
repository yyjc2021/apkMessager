package p000X;

/* renamed from: X.R7i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54475R7i implements InterfaceC55696Rmx {
    public final /* synthetic */ R85 A00;

    public C54475R7i(R85 r85) {
        this.A00 = r85;
    }

    @Override // p000X.InterfaceC55696Rmx
    public void C6s(C54482R7p c54482R7p) {
        R85 r85 = this.A00;
        r85.A02 = c54482R7p;
        C53786QbC c53786QbC = r85.A03;
        if (c53786QbC != null) {
            if (c53786QbC.A09()) {
                R85.A01(r85);
            } else if (r85.A00 != null) {
                try {
                    r85.A03.A07("onFrameCaptured", r85.A08);
                } catch (Exception unused) {
                }
            }
        }
    }
}
