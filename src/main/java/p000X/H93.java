package p000X;

import android.view.View;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;

/* loaded from: classes7.dex */
public final class H93 implements InterfaceC44584Kz4 {

    /* renamed from: $t */
    public final int f2056$t;
    public final Object A00;

    public H93(EI1 ei1, int i) {
        this.f2056$t = i;
        this.A00 = ei1;
    }

    @Override // p000X.InterfaceC44584Kz4
    public /* synthetic */ void CIz(int i, int i2) {
    }

    @Override // p000X.InterfaceC44584Kz4
    public /* synthetic */ void CJ7(int i, int i2) {
    }

    @Override // p000X.InterfaceC44584Kz4
    public void CRp(Integer num, float f) {
        ReboundViewPager reboundViewPager;
        switch (this.f2056$t) {
            case 0:
                reboundViewPager = ((EI1) this.A00).A0D;
                break;
            case 1:
                reboundViewPager = ((EI1) this.A00).A0E;
                break;
            default:
                return;
        }
        if (reboundViewPager != null) {
            reboundViewPager.A0G(f, true);
        }
    }

    @Override // p000X.InterfaceC44584Kz4
    public /* synthetic */ void CS2(Integer num, Integer num2) {
    }

    @Override // p000X.InterfaceC44584Kz4
    public /* synthetic */ void CeK(View view) {
    }
}
