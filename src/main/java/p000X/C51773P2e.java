package p000X;

/* renamed from: X.P2e, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51773P2e extends P38 implements InterfaceC56145Rwk {
    public final InterfaceC55686Rmn A00;
    public final InterfaceC55934Rsl A01;

    public C51773P2e(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        this.A00 = new C54454R6n(this, 3);
        this.A01 = new C54457R6q(((InterfaceC56157Rww) ((P38) this).A00.AfK(InterfaceC56157Rww.A00)).Aqv("Lite-SurfacePipe-Thread"));
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        return InterfaceC56145Rwk.A00;
    }

    @Override // p000X.InterfaceC56145Rwk
    public InterfaceC55934Rsl B9a() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56145Rwk
    public void D5E(int i) {
        this.A01.D5F(i > 0 ? Integer.valueOf(i) : null);
    }
}
