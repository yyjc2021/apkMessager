package p000X;

/* renamed from: X.4qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102754qv implements InterfaceC161897hr {
    public final C102684qn A00;
    public final InterfaceC161337gx A01;

    public C102754qv(C102684qn c102684qn, InterfaceC161337gx interfaceC161337gx) {
        C24750yX.A0G(c102684qn, 1);
        C24750yX.A0G(interfaceC161337gx, 2);
        this.A00 = c102684qn;
        this.A01 = interfaceC161337gx;
    }

    @Override // p000X.InterfaceC161897hr
    public void DDV(C5KQ c5kq, int i) {
        InterfaceC161337gx interfaceC161337gx = this.A01;
        ((C102044pc) interfaceC161337gx).A01.execute(new L8X(this.A00, c5kq, i, false));
    }
}
