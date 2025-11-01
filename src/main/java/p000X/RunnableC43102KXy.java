package p000X;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.mediasync.player.MediaSyncPlayerView;

/* renamed from: X.KXy */
/* loaded from: classes8.dex */
public final class RunnableC43102KXy implements Runnable {
    public static final String __redex_internal_original_name = "MediaSyncChromeAnimator$createShowControlsRunnable$1";
    public final /* synthetic */ C41616JkW A00;
    public final /* synthetic */ C41614JkU A01;
    public final /* synthetic */ C41963JsY A02;
    public final /* synthetic */ boolean A03;

    public RunnableC43102KXy(C41616JkW c41616JkW, C41614JkU c41614JkU, C41963JsY c41963JsY, boolean z) {
        this.A02 = c41963JsY;
        this.A03 = z;
        this.A00 = c41616JkW;
        this.A01 = c41614JkU;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41963JsY c41963JsY = this.A02;
        MediaSyncPlayerView mediaSyncPlayerView = c41963JsY.A07;
        if (mediaSyncPlayerView.getVisibility() == 0 && this.A03) {
            int measuredWidth = mediaSyncPlayerView.getMeasuredWidth();
            Resources resourcesA08 = AbstractC165607oQ.A08(mediaSyncPlayerView);
            if (measuredWidth < AbstractC81593qX.A04(resourcesA08, 144.0f)) {
                if (c41963JsY.A00 >= 3) {
                    C118295hQ c118295hQ = c41963JsY.A06;
                    FbUserSession fbUserSession = C19p.A07;
                    C118295hQ.A00(C273418w.A04(c118295hQ.A03), c118295hQ, "error_predraw_loop");
                } else {
                    ViewGroup.LayoutParams layoutParams = mediaSyncPlayerView.getLayoutParams();
                    if (layoutParams instanceof C125605vf) {
                        ((C125605vf) layoutParams).A0z = AbstractC10760Rg.A0A(':', AbstractC81593qX.A04(resourcesA08, 144.0f), mediaSyncPlayerView.getMeasuredHeight());
                        mediaSyncPlayerView.setLayoutParams(layoutParams);
                        c41963JsY.A00++;
                        RunnableC43102KXy runnableC43102KXy = new RunnableC43102KXy(this.A00, this.A01, c41963JsY, true);
                        ViewTreeObserver viewTreeObserver = mediaSyncPlayerView.getViewTreeObserver();
                        C24750yX.A0C(viewTreeObserver);
                        viewTreeObserver.addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC36989Hgd(2, mediaSyncPlayerView, viewTreeObserver, runnableC43102KXy));
                        return;
                    }
                }
            }
        }
        c41963JsY.A00 = 0;
        AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
        c41963JsY.A01 = animatorSetA0Q;
        animatorSetA0Q.playTogether(C41963JsY.A01(this.A00, this.A01, c41963JsY, true));
        AnimatorSet animatorSet = c41963JsY.A01;
        if (animatorSet != null) {
            C0ID.A00(animatorSet);
        }
    }
}
