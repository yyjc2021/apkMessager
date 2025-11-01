package p000X;

/* renamed from: X.R7h */
/* loaded from: classes10.dex */
public final class C54474R7h implements InterfaceC55696Rmx {
    public final /* synthetic */ R84 A00;

    public C54474R7h(R84 r84) {
        this.A00 = r84;
    }

    @Override // p000X.InterfaceC55696Rmx
    public void C6s(C54482R7p c54482R7p) {
        R84 r84 = this.A00;
        r84.A01 = c54482R7p;
        C53786QbC c53786QbC = r84.A02;
        if (c53786QbC != null) {
            if (c53786QbC.A09()) {
                R84.A00(r84);
            } else if (r84.A00 != null) {
                try {
                    r84.A02.A07("onFrameCaptured", r84.A07);
                } catch (Exception unused) {
                }
            }
        }
    }
}
