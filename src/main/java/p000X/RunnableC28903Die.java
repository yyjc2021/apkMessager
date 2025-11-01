package p000X;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbTextView;
import java.util.List;

/* renamed from: X.Die, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28903Die implements Runnable {
    public static final String __redex_internal_original_name = "EmojiPongFragment$showFireworks$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ C667330b A04;
    public final /* synthetic */ FbFrameLayout A05;
    public final /* synthetic */ FbTextView A06;

    public RunnableC28903Die(C667330b c667330b, FbFrameLayout fbFrameLayout, FbTextView fbTextView, float f, float f2, int i, int i2) {
        this.A06 = fbTextView;
        this.A05 = fbFrameLayout;
        this.A04 = c667330b;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = i;
        this.A03 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator duration = this.A06.animate().alpha(0.0f).setDuration(250L);
        C667330b c667330b = this.A04;
        AbstractC22354AkF.A16(duration, new DdU(c667330b));
        FbFrameLayout fbFrameLayout = this.A05;
        fbFrameLayout.setVisibility(0);
        int childCount = fbFrameLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = fbFrameLayout.getChildAt(i);
            if (childAt != null) {
                float f = this.A00;
                float f2 = this.A01;
                int i2 = this.A02;
                int i3 = this.A03;
                childAt.setX(f);
                childAt.setY(f2);
                childAt.setAlpha(1.0f);
                int iNextInt = c667330b.A0w.nextInt(i2 - i3) + i3;
                float x = childAt.getX();
                float f3 = iNextInt;
                List list = c667330b.A0v;
                AbstractC22354AkF.A16(childAt.animate().x(x + (f3 * ((float) Math.cos(C18N.A00(list.get(i)))))).y(childAt.getY() + (f3 * ((float) Math.sin(C18N.A00(list.get(i)))))).setDuration(3000L).alpha(0.0f).setInterpolator(new DecelerateInterpolator()), new RunnableC28803Dh2(c667330b, fbFrameLayout, i));
            }
        }
    }
}
