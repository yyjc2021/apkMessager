package p000X;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class CFR extends AH3 {
    public C207799ta A00;
    public WeakReference A01;
    public boolean A02;

    @Override // p000X.AH3, p000X.InterfaceC22232AiA
    public void BrY(EnumC105054wK enumC105054wK) {
        C24750yX.A0G(enumC105054wK, 0);
        C9W0 c9w0 = (C9W0) this.A01.get();
        if (c9w0 != null) {
            c9w0.A0E = false;
        }
    }

    @Override // p000X.AH3, p000X.InterfaceC22232AiA
    public void CKH(long j) {
        C9W0 c9w0 = (C9W0) this.A01.get();
        if (c9w0 != null) {
            c9w0.A0E = true;
        }
    }

    @Override // p000X.AH3, p000X.InterfaceC22232AiA
    public void CXI(C6IQ c6iq) {
        C24750yX.A0G(c6iq, 0);
        C9W0 c9w0 = (C9W0) this.A01.get();
        if (c9w0 != null) {
            c9w0.A0E = false;
        }
        if (!this.A02 || c9w0 == null) {
            return;
        }
        c9w0.A0E();
    }
}
