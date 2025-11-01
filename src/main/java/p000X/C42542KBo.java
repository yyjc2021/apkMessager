package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.KBo */
/* loaded from: classes8.dex */
public final class C42542KBo implements InterfaceC44520Ky2 {
    public final /* synthetic */ C37785HxR A00;

    public C42542KBo(C37785HxR c37785HxR) {
        this.A00 = c37785HxR;
    }

    @Override // p000X.InterfaceC44520Ky2
    public void CL6(int i) {
        this.A00.A06.A0G(i);
    }

    @Override // p000X.InterfaceC44520Ky2
    public void CTO() {
        this.A00.A06.A0C();
    }

    @Override // p000X.InterfaceC44520Ky2
    public void CX4() {
        C37744Hvw c37744Hvw = this.A00.A06;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            AbstractC37745Hvx.A07(c37744Hvw, immutableListM410of, "POINTS_OF_INTEREST_UPDATED");
            c37744Hvw.A0G(0);
        }
    }
}
