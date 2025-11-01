package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.KBn */
/* loaded from: classes8.dex */
public final class C42541KBn implements InterfaceC44520Ky2 {
    public final /* synthetic */ C37786HxS A00;

    public C42541KBn(C37786HxS c37786HxS) {
        this.A00 = c37786HxS;
    }

    @Override // p000X.InterfaceC44520Ky2
    public void CL6(int i) {
        C37744Hvw c37744Hvw = this.A00.A05;
        if (c37744Hvw == null) {
            C24750yX.A0O("locationSharingPresenter");
            throw C0RU.createAndThrow();
        }
        c37744Hvw.A0G(i);
    }

    @Override // p000X.InterfaceC44520Ky2
    public void CTO() {
        C37744Hvw c37744Hvw = this.A00.A05;
        if (c37744Hvw == null) {
            C24750yX.A0O("locationSharingPresenter");
            throw C0RU.createAndThrow();
        }
        c37744Hvw.A0C();
    }

    @Override // p000X.InterfaceC44520Ky2
    public void CX4() {
        C37744Hvw c37744Hvw = this.A00.A05;
        if (c37744Hvw == null) {
            C24750yX.A0O("locationSharingPresenter");
            throw C0RU.createAndThrow();
        }
        ImmutableList immutableListM410of = ImmutableList.m410of();
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            AbstractC37745Hvx.A07(c37744Hvw, immutableListM410of, "POINTS_OF_INTEREST_UPDATED");
            c37744Hvw.A0G(0);
        }
    }
}
