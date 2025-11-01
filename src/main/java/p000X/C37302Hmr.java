package p000X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;

/* renamed from: X.Hmr */
/* loaded from: classes8.dex */
public final class C37302Hmr extends FrameLayout {
    public View.OnClickListener A00;
    public final View A01;
    public final View A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37302Hmr(Context context, View view, int i, boolean z) {
        super(context);
        C18P.A1I(context, view);
        this.A01 = view;
        View view2 = new View(context);
        AbstractC165617oR.A11(view2, i);
        K07.A01(view2, this, 54);
        view2.setAlpha(0.0f);
        this.A02 = view2;
        addView(view2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, z ? -1 : -2);
        layoutParams.gravity = 80;
        AbstractC36439HSu.A1B(view);
        addView(view, layoutParams);
    }

    public final void A00() {
        AbstractC165627oS.A0I(this.A02).setDuration(250L).start();
        View view = this.A01;
        AbstractC36436HSr.A0u(new C36896Hf6((Object) this, 26), view.animate().translationY(AbstractC36435HSq.A05(view)).setInterpolator(new AccelerateInterpolator()).setDuration(250L));
        View.OnClickListener onClickListener = this.A00;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public final void A01() {
        setFocusableInTouchMode(true);
        requestFocus();
        AbstractC36438HSt.A0W(this.A02).setDuration(250L).start();
        this.A01.getViewTreeObserver().addOnPreDrawListener(new K13(this, 2));
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        if (i != 4 || keyEvent.getAction() != 1) {
            return super.onKeyUp(i, keyEvent);
        }
        A00();
        return true;
    }
}
