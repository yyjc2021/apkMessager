package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KEU implements InterfaceC44527Ky9 {
    public boolean A00 = true;
    public boolean A01 = false;
    public final /* synthetic */ C41681s6 A02;

    public KEU(C41681s6 c41681s6) {
        this.A02 = c41681s6;
    }

    @Override // p000X.InterfaceC44527Ky9
    public boolean BSw() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44527Ky9
    public boolean BYo() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44527Ky9
    public void D5p(List list, boolean z, boolean z2) {
        this.A00 = z;
        this.A01 = z2;
        C41681s6 c41681s6 = this.A02;
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC22352AkD.A0U(new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2), list}, 0), "updateState:NTTypeaheadResultsComponent.onUpdateState");
        }
    }
}
