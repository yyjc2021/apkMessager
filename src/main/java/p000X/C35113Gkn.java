package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gkn */
/* loaded from: classes7.dex */
public final class C35113Gkn implements InterfaceC162367ic {
    public final InterfaceC44599KzJ A00;
    public final C35111Gkl A01;

    @NeverInline
    public C35113Gkn(C149806yJ c149806yJ) {
        C24750yX.A0G(c149806yJ, 1);
        C35111Gkl c35111Gkl = new C35111Gkl();
        c35111Gkl.A00 = c149806yJ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c35111Gkl;
        this.A00 = c35111Gkl;
    }

    @Override // p000X.InterfaceC162367ic
    public InterfaceC44599KzJ AnR() {
        return this.A00;
    }
}
