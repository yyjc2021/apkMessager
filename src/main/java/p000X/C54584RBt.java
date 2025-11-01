package p000X;

/* renamed from: X.RBt */
/* loaded from: classes10.dex */
public final class C54584RBt implements InterfaceC55735Rna {
    public final QYO A00;
    public final InterfaceC55825RqL A01;

    public C54584RBt(QYO qyo, InterfaceC55825RqL interfaceC55825RqL) {
        C24750yX.A0G(interfaceC55825RqL, 2);
        this.A00 = qyo;
        this.A01 = interfaceC55825RqL;
    }

    @Override // p000X.InterfaceC55735Rna
    public InterfaceC55826RqM AJN(C54044Qmv c54044Qmv, boolean z) {
        return z ? new C54580RBp() : new C54579RBo(c54044Qmv, this.A00, this.A01);
    }
}
