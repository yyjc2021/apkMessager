package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2lq */
/* loaded from: classes2.dex */
public final class C59192lq implements InterfaceC76443fK {
    public long A00;
    public long A01;
    public C86033zW A02;
    public InterfaceC76443fK A03;
    public C3Aq A04;

    @Override // p000X.InterfaceC76443fK
    public int Ad0() {
        return 2;
    }

    @Override // p000X.InterfaceC76443fK
    public synchronized C86033zW B1j() {
        InterfaceC76443fK interfaceC76443fK = this.A03;
        if (interfaceC76443fK == null) {
            return null;
        }
        long jNanoTime = (System.nanoTime() - this.A00) / 1000000000;
        C86033zW c86033zWB1j = this.A02;
        if (c86033zWB1j == null || jNanoTime >= 2) {
            c86033zWB1j = interfaceC76443fK.B1j();
            this.A02 = c86033zWB1j;
            this.A00 = System.nanoTime();
        }
        return c86033zWB1j;
    }

    @Override // p000X.InterfaceC76443fK
    public synchronized C3Aq BJe() {
        InterfaceC76443fK interfaceC76443fK = this.A03;
        if (interfaceC76443fK == null) {
            return null;
        }
        long jNanoTime = (System.nanoTime() - this.A01) / 1000000000;
        C3Aq c3AqBJe = this.A04;
        if (c3AqBJe == null || jNanoTime >= 2) {
            c3AqBJe = interfaceC76443fK.BJe();
            this.A04 = c3AqBJe;
            this.A01 = System.nanoTime();
        }
        return c3AqBJe;
    }

    @Override // p000X.InterfaceC76443fK
    public int BOm() {
        return 12;
    }

    @Override // p000X.InterfaceC76443fK
    public void CyO(InterfaceC76443fK interfaceC76443fK) {
        this.A03 = interfaceC76443fK;
    }

    @Override // p000X.InterfaceC76443fK
    public boolean isEnabled() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153650604082286L);
    }
}
