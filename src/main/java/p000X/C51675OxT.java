package p000X;

import android.animation.Animator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;

/* renamed from: X.OxT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51675OxT extends AbstractC54101Qp5 {
    public final /* synthetic */ View A00;
    public final /* synthetic */ QZf A01;

    public C51675OxT(View view, QZf qZf) {
        this.A01 = qZf;
        this.A00 = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        View view = this.A00;
        view.setVisibility(8);
        Window window = ((Activity) view.getContext()).getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = -1.0f;
            window.setAttributes(attributes);
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(view);
        }
    }
}
