package p000X;

/* renamed from: X.2Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49002Eb implements InterfaceC90494Kf {
    public final C48992Ea A00;

    public C49002Eb(C48992Ea c48992Ea) {
        this.A00 = c48992Ea;
    }

    @Override // p000X.InterfaceC90494Kf
    public void Bua() {
    }

    @Override // p000X.InterfaceC90494Kf
    public void C3k(C54112bA c54112bA) {
        this.A00.A03(c54112bA.A03, 1, c54112bA.A00);
    }

    @Override // p000X.InterfaceC90494Kf
    public void C8U(C54112bA c54112bA) {
        C48992Ea c48992Ea = this.A00;
        Integer num = C0RG.A0E;
        long jNow = c48992Ea.A00.now();
        ThreadLocal threadLocal = c48992Ea.A03;
        Number number = (Number) threadLocal.get();
        if (number != null) {
            long jLongValue = number.longValue();
            if (jLongValue > 0) {
                C48992Ea.A00(c48992Ea, num, jNow - jLongValue);
                threadLocal.remove();
            }
        }
        C48992Ea.A00(c48992Ea, C0RG.A00, 1L);
    }

    @Override // p000X.InterfaceC90494Kf
    public void CFY(C54112bA c54112bA) {
        C48992Ea c48992Ea = this.A00;
        C48992Ea.A00(c48992Ea, C0RG.A01, 1L);
        c48992Ea.A03.remove();
    }

    @Override // p000X.InterfaceC90494Kf
    public void CO7(C54112bA c54112bA) {
        C48992Ea.A00(this.A00, C0RG.A0B, 1L);
    }

    @Override // p000X.InterfaceC90494Kf
    public void Cez(C54112bA c54112bA) {
        C48992Ea.A00(this.A00, C0RG.A0D, 1L);
    }

    @Override // p000X.InterfaceC90494Kf
    public void Cf0(C54112bA c54112bA) {
        C48992Ea.A00(this.A00, C0RG.A0A, 1L);
    }

    @Override // p000X.InterfaceC90494Kf
    public void Cf3(C54112bA c54112bA) {
    }
}
