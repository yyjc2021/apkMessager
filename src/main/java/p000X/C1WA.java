package p000X;

import com.facebook.messaging.analytics.ttrc.surface.connectivity.event.ConnectionStateUpdate;

/* renamed from: X.1WA */
/* loaded from: classes2.dex */
public final class C1WA implements InterfaceC09490Kz, InterfaceC90274Jd {
    public final C273418w A01 = C273518x.A00(67666);
    public final C46Z A00 = new C46Z() { // from class: X.1WC
        @Override // p000X.C46Z
        public void BxR() {
            C1ON.A00().Cjl(new ConnectionStateUpdate(EnumC41891sT.A03, C0RG.A01));
        }

        @Override // p000X.C46Z
        public void BxU() {
            C1ON.A00().Cjl(new ConnectionStateUpdate(EnumC41891sT.A03, C0RG.A00));
        }

        @Override // p000X.C46Z
        public void C0r(Integer num, String str) {
            C1ON.A00().Cjl(new ConnectionStateUpdate(EnumC41891sT.A03, C0RG.A0C));
        }
    };

    @Override // p000X.InterfaceC90274Jd
    public void Bu8(String str, int i, String str2) {
    }

    @Override // p000X.InterfaceC90274Jd
    public void Bu9() {
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuA(String str, String str2, int i, int i2, int i3, int i4, int i5) {
        C1ON.A00().Cjl(new ConnectionStateUpdate(EnumC41891sT.A02, i4 == 0 ? C0RG.A0C : C0RG.A0N));
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuB(int i, int i2, int i3) {
        C1ON.A00().Cjl(new ConnectionStateUpdate(EnumC41891sT.A02, C0RG.A00));
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuC(int i, int i2, String str, int i3, String str2) {
        C1ON.A00().Cjl(new ConnectionStateUpdate(EnumC41891sT.A02, C0RG.A01));
    }

    @Override // p000X.InterfaceC09490Kz
    public void CG9(String str) {
        C1ON.A00().Cjl(new ConnectionStateUpdate(EnumC41891sT.A04, C0RG.A0N));
    }

    @Override // p000X.InterfaceC09490Kz
    public void CGA(String str) {
        C1ON.A00().Cjl(new ConnectionStateUpdate(EnumC41891sT.A04, C0RG.A00));
    }

    @Override // p000X.InterfaceC09490Kz
    public void CGB() {
        C1ON.A00().Cjl(new ConnectionStateUpdate(EnumC41891sT.A04, C0RG.A01));
    }

    @Override // p000X.InterfaceC09490Kz
    public void CGC(String str) {
        C1ON.A00().Cjl(new ConnectionStateUpdate(EnumC41891sT.A04, C0RG.A0C));
    }

    @Override // p000X.InterfaceC09490Kz
    public void D1V(String str) {
    }

    @Override // p000X.InterfaceC09490Kz
    public void D1W(int i, String str) {
    }
}
