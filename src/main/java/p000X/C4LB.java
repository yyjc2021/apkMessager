package p000X;

/* renamed from: X.4LB, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4LB implements InterfaceC90634Ku {
    public final InterfaceC93234Yj A00;

    public C4LB(InterfaceC93234Yj interfaceC93234Yj) {
        this.A00 = interfaceC93234Yj;
    }

    public abstract boolean A00();

    @Override // p000X.InterfaceC90634Ku
    public boolean Bae(CharSequence charSequence, int i) {
        if (i < 0 || charSequence.length() - i < 0) {
            throw new IllegalArgumentException();
        }
        InterfaceC93234Yj interfaceC93234Yj = this.A00;
        if (interfaceC93234Yj == null) {
            return A00();
        }
        int iAEv = interfaceC93234Yj.AEv(charSequence, i);
        if (iAEv == 0) {
            return true;
        }
        if (iAEv != 1) {
            return A00();
        }
        return false;
    }
}
