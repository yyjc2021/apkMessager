package p000X;

import android.view.Menu;
import android.view.MenuItem;

/* renamed from: X.K1q */
/* loaded from: classes8.dex */
public final class C42285K1q implements InterfaceC44545KyR {
    public InterfaceC44545KyR A00;
    public final /* synthetic */ HZ0 A01;

    public C42285K1q(HZ0 hz0, InterfaceC44545KyR interfaceC44545KyR) {
        this.A01 = hz0;
        this.A00 = interfaceC44545KyR;
    }

    @Override // p000X.InterfaceC44545KyR
    public boolean BnW(MenuItem menuItem, J85 j85) {
        return this.A00.BnW(menuItem, j85);
    }

    @Override // p000X.InterfaceC44545KyR
    public boolean ByY(Menu menu, J85 j85) {
        return this.A00.ByY(menu, j85);
    }

    @Override // p000X.InterfaceC44545KyR
    public void C0A(J85 j85) {
        this.A00.C0A(j85);
        HZ0 hz0 = this.A01;
        if (hz0.A0B != null) {
            hz0.A0A.getDecorView().removeCallbacks(hz0.A0Q);
        }
        if (hz0.A0M != null) {
            C0VG c0vg = hz0.A0O;
            if (c0vg != null) {
                c0vg.A01();
            }
            C0VG c0vgA03 = C0AH.A03(hz0.A0M);
            c0vgA03.A03(0.0f);
            hz0.A0O = c0vgA03;
            c0vgA03.A08(new C37410Hq3(this, 2));
        }
        hz0.A0L = null;
        hz0.A09.requestApplyInsets();
        hz0.A0V();
    }

    @Override // p000X.InterfaceC44545KyR
    public boolean CLh(Menu menu, J85 j85) {
        this.A01.A09.requestApplyInsets();
        return this.A00.CLh(menu, j85);
    }
}
