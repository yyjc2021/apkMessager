package p000X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.forker.Process;
import com.facebook.systrace.Systrace;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;

/* renamed from: X.Ja5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40975Ja5 {
    public final Rect A00 = AbstractC36435HSq.A0Y();

    public int A01(ReboundViewPager reboundViewPager, float f) {
        double d = f;
        return (int) (reboundViewPager.A0K() ? Math.ceil(d) : Math.floor(d));
    }

    public int A02(ReboundViewPager reboundViewPager, float f) {
        double d = f;
        return (int) (reboundViewPager.A0K() ? Math.floor(d) : Math.ceil(d));
    }

    public boolean A03(ReboundViewPager reboundViewPager, float f, float f2) {
        int childCount = reboundViewPager.getChildCount();
        if (childCount != 0) {
            int iMin = Integer.MAX_VALUE;
            int iMax = Process.WAIT_RESULT_STOPPED;
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = reboundViewPager.getChildAt(i);
                    Rect rect = this.A00;
                    childAt.getHitRect(rect);
                    if (rect.contains(Math.round(f), Math.round(f2))) {
                        break;
                    }
                    iMin = Math.min(iMin, rect.left);
                    iMax = Math.max(iMax, rect.right);
                    i++;
                } else if (f < iMin || f > iMax) {
                }
            }
            return true;
        }
        return false;
    }

    public void A04(View view, InterfaceC44381Kvj interfaceC44381Kvj, float f, int i) {
        if (Systrace.A0F(1L)) {
            AbstractC19600oL.A01("BaseSimpleItemPositioner.positionItemAtOffset");
        }
        try {
            float fB4I = interfaceC44381Kvj.B4I() * f;
            ReboundViewPager reboundViewPager = (ReboundViewPager) interfaceC44381Kvj;
            float f2 = fB4I + (f * reboundViewPager.A00);
            if (reboundViewPager.A0G == C0RG.A01) {
                view.setTranslationY(f2);
            } else {
                view.setTranslationX(f2);
            }
            if (Systrace.A0F(1L)) {
                AbstractC19600oL.A00();
            }
        } catch (Throwable th) {
            AbstractC36438HSt.A12();
            throw th;
        }
    }
}
