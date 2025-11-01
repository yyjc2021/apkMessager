package p000X;

import android.view.View;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;

/* loaded from: classes8.dex */
public final class KXP implements Runnable {
    public static final String __redex_internal_original_name = "SlidingViewGroup$slideToAnchor$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ SlidingViewGroup A02;
    public final /* synthetic */ boolean A03;

    public KXP(View view, SlidingViewGroup slidingViewGroup, int i, boolean z) {
        this.A02 = slidingViewGroup;
        this.A01 = view;
        this.A03 = z;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        SlidingViewGroup slidingViewGroup = this.A02;
        InterfaceC44231KtD interfaceC44231KtD = slidingViewGroup.A06;
        if (interfaceC44231KtD != null) {
            int height = slidingViewGroup.getHeight();
            View view = this.A01;
            int iB6c = interfaceC44231KtD.B6c(view, height);
            EnumC39713Iti enumC39713Iti = slidingViewGroup.A09;
            if (enumC39713Iti != null) {
                int measuredHeight = enumC39713Iti instanceof I0K ? height - iB6c : iB6c - view.getMeasuredHeight();
                C42035JuG c42035JuG = slidingViewGroup.A0A;
                if (c42035JuG != null) {
                    int i = c42035JuG.A03;
                    if (this.A03) {
                        view.offsetTopAndBottom(AbstractC36435HSq.A0N(view, measuredHeight));
                        AbstractC186008pI.A00(view);
                        return;
                    }
                    int i2 = this.A00;
                    c42035JuG.A09 = view;
                    c42035JuG.A02 = -1;
                    if (C42035JuG.A09(c42035JuG, measuredHeight, 0, 0, i2)) {
                        slidingViewGroup.postInvalidateOnAnimation();
                        return;
                    }
                    AbstractC40271J7q abstractC40271J7q = slidingViewGroup.A07;
                    if (abstractC40271J7q == null || i != 0) {
                        return;
                    }
                    abstractC40271J7q.A01(interfaceC44231KtD);
                }
            }
        }
    }
}
