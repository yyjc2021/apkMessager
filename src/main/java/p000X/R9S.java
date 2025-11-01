package p000X;

import android.view.Surface;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R9S implements InterfaceC56023RuT {
    public AtomicReference A00 = new AtomicReference();

    public R9S() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static InterfaceC56023RuT A00(R9S r9s) {
        return (InterfaceC56023RuT) r9s.A00.get();
    }

    @Override // p000X.InterfaceC56023RuT
    public C53860QhX AIR(C52294Pk8 c52294Pk8, EnumC51121OkR enumC51121OkR) {
        C24750yX.A0G(enumC51121OkR, 0);
        return A00(this).AIR(c52294Pk8, enumC51121OkR);
    }

    @Override // p000X.InterfaceC56023RuT
    public void AQg() {
        A00(this).AQg();
    }

    @Override // p000X.InterfaceC56023RuT
    public C116065d4 AiJ() {
        return A00(this).AiJ();
    }

    @Override // p000X.InterfaceC56023RuT
    public C132086Jm BDJ() {
        C132086Jm c132086JmBDJ = A00(this).BDJ();
        C24750yX.A0C(c132086JmBDJ);
        return c132086JmBDJ;
    }

    @Override // p000X.InterfaceC56023RuT
    public boolean BNA() {
        return A00(this).BNA();
    }

    @Override // p000X.InterfaceC56023RuT
    public C132016Je BNP() {
        return A00(this).BNP();
    }

    @Override // p000X.InterfaceC56023RuT
    public void C1n(C132756Mc c132756Mc) {
        A00(this).C1n(c132756Mc);
    }

    @Override // p000X.InterfaceC56023RuT
    public void C2A(Surface surface) {
        C24750yX.A0G(surface, 0);
        A00(this).C2A(surface);
    }

    @Override // p000X.InterfaceC56023RuT
    public void C2H(int i, long j) {
        A00(this).C2H(i, j);
    }

    @Override // p000X.InterfaceC56023RuT
    public void C2I(int i, long j) {
        A00(this).C2I(i, j);
    }

    @Override // p000X.InterfaceC56023RuT
    public void Cqd(C52294Pk8 c52294Pk8, EnumC51121OkR enumC51121OkR) {
        C24750yX.A0G(enumC51121OkR, 0);
        A00(this).Cqd(c52294Pk8, enumC51121OkR);
    }

    @Override // p000X.InterfaceC56023RuT
    public void CxC(C132066Jk c132066Jk) {
        A00(this).CxC(c132066Jk);
    }

    @Override // p000X.InterfaceC56023RuT
    public void CyK(boolean z, String str) {
        C24750yX.A0G(str, 1);
        A00(this).CyK(z, str);
    }

    @Override // p000X.InterfaceC56023RuT
    public void D4z(String str) {
        A00(this).D4z(str);
    }

    @Override // p000X.InterfaceC56023RuT
    public void D6C() {
        A00(this).D6C();
    }

    @Override // p000X.InterfaceC56023RuT
    public void DHa(long j) {
        A00(this).DHa(j);
    }

    @Override // p000X.InterfaceC56023RuT
    public void DI6(C6P2 c6p2) {
        C24750yX.A0G(c6p2, 0);
        A00(this).DI6(c6p2);
    }

    @Override // p000X.InterfaceC56023RuT
    public void DJe(long j) {
        A00(this).DJe(j);
    }

    @Override // p000X.InterfaceC56023RuT
    public long getId() {
        return A00(this).getId();
    }
}
