package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.animation.PathInterpolator;
import com.facebook.messaging.montage.viewer.animation.MontageViewerReactionsComposerEmojiView;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.Ij5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39201Ij5 extends CustomFrameLayout implements HQ4 {
    public MontageViewerReactionsComposerEmojiView A00;
    public G9c A01;
    public boolean A02;

    @Override // p000X.HQ4
    public void D0j(G9c g9c) {
        this.A01 = g9c;
    }

    @Override // p000X.HQ4
    public void D9O(Rect rect, String str, int i, int i2, int i3) throws Resources.NotFoundException {
        C24750yX.A0G(str, 0);
        if (this.A02) {
            return;
        }
        this.A02 = true;
        reset();
        MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView = this.A00;
        if (montageViewerReactionsComposerEmojiView != null) {
            montageViewerReactionsComposerEmojiView.A01(str, true);
            if (rect != null) {
                montageViewerReactionsComposerEmojiView.setTranslationX(-(i2 - rect.right));
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "translationX", -(i2 / 2.0f));
            AbstractC36437HSs.A1A(objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(1300L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "translationY", (-i3) / 2.0f);
            objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.0f, 0.5f, 0.75f, 0.95f));
            objectAnimatorOfFloat2.setDuration(650L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "scaleX", 4.0f);
            objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.0f, 0.5f, 0.75f, 0.95f));
            objectAnimatorOfFloat3.setDuration(650L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "scaleY", 4.0f);
            objectAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.0f, 0.5f, 0.75f, 0.95f));
            objectAnimatorOfFloat4.setDuration(650L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "translationY", -i3);
            objectAnimatorOfFloat5.setInterpolator(new PathInterpolator(0.25f, 0.05f, 1.0f, 0.5f));
            objectAnimatorOfFloat5.setDuration(650L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "scaleX", 0.5f);
            objectAnimatorOfFloat6.setInterpolator(new PathInterpolator(0.25f, 0.05f, 1.0f, 0.5f));
            objectAnimatorOfFloat6.setDuration(650L);
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "scaleY", 0.5f);
            objectAnimatorOfFloat7.setInterpolator(new PathInterpolator(0.25f, 0.05f, 1.0f, 0.5f));
            objectAnimatorOfFloat7.setDuration(650L);
            AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
            animatorSetA0Q.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSetA0Q.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
            animatorSetA0Q.play(objectAnimatorOfFloat2).before(objectAnimatorOfFloat5);
            animatorSetA0Q.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7);
            HUM.A00(animatorSetA0Q, this, 10);
            C0ID.A00(animatorSetA0Q);
        }
    }

    @Override // p000X.HQ4
    public void reset() {
        MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView = this.A00;
        if (montageViewerReactionsComposerEmojiView != null) {
            montageViewerReactionsComposerEmojiView.setTranslationX(0.0f);
            montageViewerReactionsComposerEmojiView.setTranslationY(0.0f);
            montageViewerReactionsComposerEmojiView.setScaleX(1.0f);
            montageViewerReactionsComposerEmojiView.setScaleY(1.0f);
            montageViewerReactionsComposerEmojiView.setImageDrawable(null);
        }
    }
}
