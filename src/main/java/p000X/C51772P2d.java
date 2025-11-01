package p000X;

/* renamed from: X.P2d, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51772P2d extends P38 implements InterfaceC56145Rwk {
    public final InterfaceC55686Rmn A00;
    public final InterfaceC55934Rsl A01;

    public C51772P2d(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        this.A00 = new C54454R6n(this, 2);
        this.A01 = new C54456R6p();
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
