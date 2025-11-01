package p000X;

import android.view.animation.Animation;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;

/* renamed from: X.Gaw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractAnimationAnimationListenerC34524Gaw implements Animation.AnimationListener {
    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        FFx fFx = (FFx) this;
        if (fFx.f1744$t == 0) {
            C30607EVz c30607EVz = (C30607EVz) fFx.A00;
            TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = c30607EVz.A0K.A0N;
            if (tokenizedAutoCompleteTextView != null) {
                tokenizedAutoCompleteTextView.requestFocus();
            }
            C34229GDq c34229GDq = c30607EVz.A0K;
            TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView2 = c34229GDq.A0N;
            if (tokenizedAutoCompleteTextView2 != null) {
                c34229GDq.A04.showSoftInput(tokenizedAutoCompleteTextView2, 1);
                return;
            }
            return;
        }
        LTU ltu = (LTU) fFx.A00;
        while (true) {
            int i = ltu.A00;
            if (i <= 0) {
                return;
            }
            int i2 = i - 1;
            ltu.A00 = i2;
            ltu.A0a[Math.min(i2, 3)].setActivated(false);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
