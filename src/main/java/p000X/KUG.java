package p000X;

import com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator;

/* loaded from: classes8.dex */
public final class KUG implements Runnable {
    public static final String __redex_internal_original_name = "TabbedViewPagerIndicator$onPageSelected$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ TabbedViewPagerIndicator A01;

    public KUG(TabbedViewPagerIndicator tabbedViewPagerIndicator, int i) {
        this.A01 = tabbedViewPagerIndicator;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TabbedViewPagerIndicator tabbedViewPagerIndicator = this.A01;
        boolean z = tabbedViewPagerIndicator.A04;
        int i = this.A00;
        if (z) {
            tabbedViewPagerIndicator.smoothScrollTo(TabbedViewPagerIndicator.A00(tabbedViewPagerIndicator, i), 0);
        } else {
            TabbedViewPagerIndicator.A03(tabbedViewPagerIndicator, i);
        }
        TabbedViewPagerIndicator.TabsContainer tabsContainerA04 = tabbedViewPagerIndicator.A04();
        tabsContainerA04.A03 = 0;
        tabsContainerA04.A04 = 0;
        tabsContainerA04.invalidate();
    }
}
