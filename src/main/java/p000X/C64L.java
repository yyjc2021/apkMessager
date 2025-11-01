package p000X;

/* renamed from: X.64L, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C64L extends C64K implements InterfaceC48722Cv {
    public final int A00;
    public final int A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C64L(C2Rn c2Rn) {
        super(c2Rn);
        C24750yX.A0G(c2Rn, 1);
        ((C64K) this).A00 = -1;
        ((C64K) this).A01 = 0;
        this.A01 = c2Rn.A01;
        this.A00 = c2Rn.A00;
    }

    @Override // p000X.InterfaceC48722Cv
    public int ArQ() {
        return this.A00;
    }

    @Override // p000X.InterfaceC48722Cv
    public int BOh() {
        return this.A01;
    }
}
