package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.widget.text.BetterEditTextView;

/* renamed from: X.JmA */
/* loaded from: classes8.dex */
public final class C41707JmA {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public ViewGroup A05;
    public LinearLayout A06;
    public RecyclerView A07;
    public ViewPager A08;
    public FbUserSession A09;
    public C2D2 A0A;
    public C2D2 A0B;
    public TabbedViewPagerIndicator A0C;
    public SlidingViewGroup A0D;
    public BPD A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C40622JLq A0I;
    public JVM A0J;
    public JN3 A0K;
    public C37627Hu0 A0L;
    public C40429JDy A0M;
    public MontageBackgroundColor A0N;
    public BetterEditTextView A0O;
    public Runnable A0P;
    public static final InterfaceC44231KtD A0R = JIR.A00;
    public static final InterfaceC44231KtD A0Q = K61.A00;
    public static final float[] A0S = {30.0f, 30.0f, 30.0f, 30.0f, 0.0f, 0.0f, 0.0f, 0.0f};

    public static final void A00(C41707JmA c41707JmA) {
        ViewGroup viewGroup = c41707JmA.A05;
        int height = viewGroup.getHeight() - c41707JmA.A01;
        int iMin = Math.min(viewGroup.getHeight(), viewGroup.getWidth());
        if (height == c41707JmA.A00 && iMin == c41707JmA.A02) {
            return;
        }
        c41707JmA.A00 = height;
        c41707JmA.A02 = iMin;
        SlidingViewGroup slidingViewGroup = c41707JmA.A0D;
        ViewGroup.LayoutParams layoutParams = slidingViewGroup.getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
        layoutParams.width = c41707JmA.A02;
        layoutParams.height = c41707JmA.A00;
        slidingViewGroup.setLayoutParams(layoutParams);
    }

    public final void A01() {
        SlidingViewGroup slidingViewGroup = this.A0D;
        slidingViewGroup.A03(A0R, slidingViewGroup.A02, false);
    }
}
