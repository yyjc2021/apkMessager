package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KET implements InterfaceC44527Ky9 {
    public C44101wk A00;
    public C40444JEn A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.InterfaceC44527Ky9
    public boolean BSw() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44527Ky9
    public boolean BYo() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44527Ky9
    public void D5p(List list, boolean z, boolean z2) {
        this.A02 = z;
        this.A03 = z2;
        C44101wk c44101wk = this.A00;
        if (c44101wk.A0V() != null) {
            c44101wk.A0S(AbstractC22352AkD.A0U(new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2), list}, 0), "updateState:NTTypeaheadResultsSection.onUpdateState");
        }
    }
}
