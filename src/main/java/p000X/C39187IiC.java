package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.IiC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C39187IiC extends CustomFrameLayout {
    public void A0U(View view, FrameLayout.LayoutParams layoutParams) {
        ViewParent parent = view.getParent();
        if (parent instanceof C39187IiC) {
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.detachViewFromParent(view);
            attachViewToParent(view, 0, layoutParams);
            viewGroup.requestLayout();
            viewGroup.invalidate();
            requestLayout();
            invalidate();
        }
    }
}
