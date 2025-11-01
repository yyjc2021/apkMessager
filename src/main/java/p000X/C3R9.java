package p000X;

/* renamed from: X.3R9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3R9 implements InterfaceC78153k7, C4BQ {
    public C1071651o A00;

    @Override // p000X.InterfaceC78153k7
    public void A6H(C4BQ c4bq) {
        this.A00.A6H(c4bq);
    }

    @Override // p000X.InterfaceC78153k7
    public Integer BOI() {
        return this.A00.A00;
    }

    @Override // p000X.InterfaceC78153k7
    public void Bki(Integer num) {
        C24750yX.A0G(num, 0);
        this.A00.Bki(num);
    }

    @Override // p000X.C4BQ
    public void CG4(Integer num) {
        C24750yX.A0G(num, 0);
        int iIntValue = num.intValue();
        Bki(iIntValue != 0 ? iIntValue != 1 ? C0RG.A0C : C0RG.A01 : C0RG.A00);
    }

    @Override // p000X.InterfaceC78153k7
    public void Cos(C4BQ c4bq) {
        this.A00.Cos(c4bq);
    }
}
