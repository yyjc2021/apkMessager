package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.common.keyguard.KeyguardPendingIntentActivity;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.DFg */
/* loaded from: classes6.dex */
public final class ViewTreeObserverOnPreDrawListenerC27933DFg implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: $t */
    public final int f1197$t;
    public final Object A00;
    public final Object A01;

    public ViewTreeObserverOnPreDrawListenerC27933DFg(Object obj, Object obj2, int i) {
        this.f1197$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View view;
        switch (this.f1197$t) {
            case 0:
                View view2 = (View) this.A00;
                view2.getViewTreeObserver().removeOnPreDrawListener(this);
                int[] iArr = new int[2];
                view2.getLocationOnScreen(iArr);
                C27381Ctx c27381Ctx = (C27381Ctx) this.A01;
                c27381Ctx.A05.set(iArr[0], iArr[1], r1 + view2.getWidth(), iArr[1] + view2.getHeight());
                ViewGroup viewGroup = c27381Ctx.A07;
                float width = viewGroup.getWidth() / (view2.getWidth() / view2.getHeight());
                float height = (viewGroup.getHeight() - width) * 0.5f;
                c27381Ctx.A04.set(0.0f, height, viewGroup.getWidth(), width + height);
                return true;
            case 1:
                view = (View) this.A01;
                CUw cUw = (CUw) this.A00;
                view.setTranslationX(cUw.A02);
                view.setTranslationY(cUw.A03);
                view.setScaleX(cUw.A01);
                view.setScaleY(cUw.A01);
                view.setRotation(cUw.A00);
                break;
            case 2:
                ((View) this.A01).getViewTreeObserver().removeOnPreDrawListener(this);
                KeyguardPendingIntentActivity keyguardPendingIntentActivity = (KeyguardPendingIntentActivity) this.A00;
                keyguardPendingIntentActivity.A01.postDelayed(new RunnableC49986O7g(keyguardPendingIntentActivity), 400L);
                return true;
            default:
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger = C30607EVz.A1A;
                if (!c30607EVz.A0Z) {
                    return true;
                }
                C273418w.A0C(((FxA) this.A01).A00).markerEnd(5505182, (short) 2);
                view = c30607EVz.A0F;
                break;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
