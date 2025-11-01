package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.DKo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28069DKo implements InterfaceC44437Kwf {
    public final /* synthetic */ InterfaceC09350Kg A00;

    public C28069DKo(InterfaceC09350Kg interfaceC09350Kg) {
        this.A00 = interfaceC09350Kg;
    }

    @Override // p000X.InterfaceC44437Kwf
    public void CXh(C2D2 c2d2) {
        InterfaceC09350Kg interfaceC09350Kg = this.A00;
        C2D2 c2d2A07 = c2d2.A07();
        C0V c0v = new C0V();
        c0v.A00 = c2d2A07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC09350Kg.resumeWith(c0v);
    }

    @Override // p000X.InterfaceC44437Kwf
    public void onFailure(Throwable th) {
        this.A00.resumeWith(new C0W(th));
    }
}
