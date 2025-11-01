package p000X;

import java.util.AbstractCollection;

/* loaded from: classes6.dex */
public final class DNM implements InterfaceC88664Bi {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C25220BsX A01;

    public DNM(C2JG c2jg, C25220BsX c25220BsX) {
        this.A00 = c2jg;
        this.A01 = c25220BsX;
    }

    @Override // p000X.InterfaceC88664Bi
    public void C4R() {
    }

    @Override // p000X.InterfaceC88664Bi
    public void CYD(C0MK c0mk) {
        if (!((AbstractCollection) c0mk.first).isEmpty()) {
            this.A00.A05(E3Z.A00(c0mk, 16));
        } else if (AbstractC22353AkE.A1a(this.A00.A00())) {
            C26151CUg c26151CUg = this.A01.A05;
            AbstractC22353AkE.A0I(c26151CUg.A03).postValue(DNP.A00);
        }
    }

    @Override // p000X.InterfaceC88664Bi
    public /* synthetic */ void onSuccess() {
    }
}
