package p000X;

import android.database.DataSetObserver;
import androidx.viewpager.widget.PagerTabStrip;
import androidx.viewpager.widget.ViewPager;

/* renamed from: X.Hhf */
/* loaded from: classes8.dex */
public final class C37046Hhf extends DataSetObserver implements InterfaceC12370Yv, InterfaceC12360Yu {
    public int A00;
    public final /* synthetic */ PagerTabStrip A01;

    public C37046Hhf(PagerTabStrip pagerTabStrip) {
        this.A01 = pagerTabStrip;
    }

    @Override // p000X.InterfaceC12360Yu
    public void BoF(C0X5 c0x5, C0X5 c0x52, ViewPager viewPager) {
        this.A01.A03(c0x5, c0x52);
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
        if (f > 0.5f) {
            i++;
        }
        this.A01.A01(i, f, false);
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ6(int i) {
        if (this.A00 == 0) {
            PagerTabStrip pagerTabStrip = this.A01;
            pagerTabStrip.A02(pagerTabStrip.A0B.A0J(), pagerTabStrip.A0B.A0I());
            float f = pagerTabStrip.A00;
            pagerTabStrip.A01(pagerTabStrip.A0B.A0I(), f >= 0.0f ? f : 0.0f, true);
        }
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        PagerTabStrip pagerTabStrip = this.A01;
        pagerTabStrip.A02(pagerTabStrip.A0B.A0J(), pagerTabStrip.A0B.A0I());
        float f = pagerTabStrip.A00;
        pagerTabStrip.A01(pagerTabStrip.A0B.A0I(), f >= 0.0f ? f : 0.0f, true);
    }
}
