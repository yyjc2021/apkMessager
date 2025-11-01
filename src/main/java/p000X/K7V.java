package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K7V implements InterfaceC163527kb {
    public InterfaceC44428KwW A00;

    public K7V(InterfaceC44428KwW interfaceC44428KwW) {
        this.A00 = interfaceC44428KwW;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC163527kb
    public void Bmk(C54Z c54z, Integer num) {
        C24750yX.A0I(c54z, num);
        this.A00.C8s(c54z.A00(), num);
    }

    @Override // p000X.InterfaceC163527kb
    public void Bmp(C54Z c54z, Integer num) {
        C24750yX.A0G(num, 1);
        this.A00.C90(c54z.A00(), num);
    }
}
