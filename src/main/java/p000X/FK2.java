package p000X;

import android.view.View;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;

/* loaded from: classes7.dex */
public final class FK2 extends C39384Io5 {
    public float A00;
    public float A01;
    public int A02;
    public int A03;

    private final float A00(float f) {
        float fAbs = Math.abs(f);
        return fAbs <= 1.0f ? (float) AbstractC33477FqG.A00(fAbs, this.A00, this.A01) : this.A01;
    }

    @Override // p000X.AbstractC40975Ja5
    public /* bridge */ /* synthetic */ void A04(View view, InterfaceC44381Kvj interfaceC44381Kvj, float f, int i) {
        ReboundViewPager reboundViewPager = (ReboundViewPager) interfaceC44381Kvj;
        C24750yX.A0G(reboundViewPager, 0);
        float fA00 = A00(f);
        if (view.getHeight() == 0) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC34520Gas(view, this, fA00));
        } else {
            view.setScaleX(fA00);
            view.setScaleY(fA00);
            view.setPivotX(0.0f);
            view.setPivotY(view.getHeight() / 2.0f);
        }
        float f2 = f - ((int) f);
        if (Math.abs(f2) >= 0.5d) {
            f2 = f2 < 0.0f ? f2 + 1.0f : f2 - 1.0f;
        }
        int iRound = Math.round(f - f2);
        float fA002 = A00(f2);
        float f3 = this.A03;
        float f4 = fA002 * f3;
        float f5 = this.A02;
        float width = (reboundViewPager.getWidth() / 2.0f) + ((f2 - 0.5f) * f4) + (f5 * f2);
        float fA003 = A00(1.0f + f2) * f3;
        float f6 = width + f4 + f5;
        float fA004 = (width - f5) - (A00(f2 - 1.0f) * f3);
        if (iRound != 0) {
            if (iRound == 1) {
                width = f6;
            } else if (iRound == -1) {
                width = fA004;
            } else if (iRound > 0) {
                width = f6 + fA003 + (r8 * (iRound - 1)) + (f3 * this.A01 * (iRound - 2));
            } else {
                width = fA004 + (r8 * r1) + (f3 * this.A01 * (iRound + 1));
            }
        }
        if (reboundViewPager.A0K()) {
            width = (width + f4) - reboundViewPager.getWidth();
        }
        view.setTranslationX(width);
        view.setAlpha(Math.abs((double) f) <= 0.5d ? 1.0f : 0.5f);
    }
}
