package p000X;

import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes8.dex */
public final class K31 implements InterfaceC12360Yu {
    public boolean A00;
    public final /* synthetic */ TabLayout A01;

    public K31(TabLayout tabLayout) {
        this.A01 = tabLayout;
    }

    @Override // p000X.InterfaceC12360Yu
    public void BoF(C0X5 c0x5, C0X5 c0x52, ViewPager viewPager) {
        TabLayout tabLayout = this.A01;
        if (tabLayout.A0J == viewPager) {
            tabLayout.A06(c0x52, this.A00);
        }
    }
}
