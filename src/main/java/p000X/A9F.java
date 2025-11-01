package p000X;

/* loaded from: classes5.dex */
public final class A9F implements InterfaceC22084AfR {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC22084AfR A01;
    public final /* synthetic */ A6J A02;

    public A9F(InterfaceC22084AfR interfaceC22084AfR, A6J a6j, int i) {
        this.A02 = a6j;
        this.A00 = i;
        this.A01 = interfaceC22084AfR;
    }

    @Override // p000X.InterfaceC22084AfR
    public /* bridge */ /* synthetic */ void CYM() {
        A6J a6j = this.A02;
        a6j.A01 = this.A00;
        A6J.A02(a6j);
        AHS ahsA08 = a6j.A08();
        if (ahsA08 != null) {
            a6j.A0E.A00(ahsA08);
        }
        this.A01.CYM();
    }

    @Override // p000X.InterfaceC22084AfR
    public void onFailure(Throwable th) {
        this.A01.onFailure(th);
    }
}
