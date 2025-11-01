package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1WD */
/* loaded from: classes2.dex */
public final class C1WD extends AbstractC22375Akb {
    public static final C273418w A04 = C273518x.A00(16494);
    public static final C273418w A05 = C273518x.A00(16431);
    public static final long A06 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) C273518x.A00(131091).A00.get())).AxI(36594762042771909L);
    public final C273418w A00;
    public final C1WE A01;
    public final InterfaceC90274Jd A02;
    public final InterfaceC09490Kz A03;

    public C1WD() {
        super((QuickPerformanceLogger) A04.A00.get(), (ScheduledExecutorService) A05.A00.get(), A06);
        this.A00 = C273318u.A00(65552);
        this.A01 = new C1WE(this);
        this.A02 = new C62272rx(this, 2);
        this.A03 = new InterfaceC09490Kz() { // from class: X.1WF
            public C1WF() {
            }

            @Override // p000X.InterfaceC09490Kz
            public void CG9(String str) {
                C24750yX.A0G(str, 0);
                FbUserSession fbUserSession = C19p.A07;
                C1WD c1wd = this.A00;
                C273418w c273418w = C1WD.A05;
                C1BN.A06((InterfaceC90234Iy) C273418w.A0D(c1wd.A00));
                AbstractC22375Akb.A01(c1wd, new C22410AlA(str, c1wd, 19));
            }

            @Override // p000X.InterfaceC09490Kz
            public void CGA(String str) {
                C24750yX.A0G(str, 0);
                C1WD c1wd = this.A00;
                C273418w c273418w = C1WD.A05;
                AbstractC22375Akb.A01(c1wd, new C22410AlA(str, c1wd, 21));
            }

            @Override // p000X.InterfaceC09490Kz
            public void CGB() {
                FbUserSession fbUserSession = C19p.A07;
                C1WD c1wd = this.A00;
                C273418w c273418w = C1WD.A05;
                C1BN.A06((InterfaceC90234Iy) c1wd.A00.A00.get());
                AbstractC22375Akb.A01(c1wd, new C22396Akw(c1wd, 0));
            }

            @Override // p000X.InterfaceC09490Kz
            public void CGC(String str) {
                C24750yX.A0G(str, 0);
                C1WD c1wd = this.A00;
                C273418w c273418w = C1WD.A05;
                AbstractC22375Akb.A01(c1wd, new C22410AlA(str, c1wd, 18));
            }

            @Override // p000X.InterfaceC09490Kz
            public void D1V(String str) {
                C24750yX.A0G(str, 0);
                C1WD c1wd = this.A00;
                C273418w c273418w = C1WD.A05;
                AbstractC22375Akb.A01(c1wd, new C22410AlA(str, c1wd, 20));
            }

            @Override // p000X.InterfaceC09490Kz
            public void D1W(int i, String str) {
            }
        };
    }

    @Override // p000X.AbstractC22375Akb
    public void A02() {
        C1WJ c1wjA00 = C1WI.A00();
        C1WE c1we = this.A01;
        C24750yX.A0G(c1we, 0);
        List list = c1wjA00.A00;
        synchronized (list) {
            list.remove(c1we);
        }
    }
}
