package p000X;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator;

/* renamed from: X.Jzb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42218Jzb implements View.OnClickListener {
    public final int A00;
    public final /* synthetic */ TabbedViewPagerIndicator A01;

    public ViewOnClickListenerC42218Jzb(TabbedViewPagerIndicator tabbedViewPagerIndicator, int i) {
        this.A01 = tabbedViewPagerIndicator;
        this.A00 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(1718283390);
        ViewPager viewPager = this.A01.A03;
        if (viewPager == null) {
            i = -1556737676;
        } else {
            viewPager.A0S(this.A00, true);
            i = 19763456;
        }
        C0DX.A0B(i, iA05);
    }
}
