package p000X;

import android.animation.ValueAnimator;
import android.os.Build;
import com.facebook.messaging.msys.thread.aibot.nullstate.view.AiBotNullStateSpaceView;

/* renamed from: X.DOs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28168DOs implements InterfaceC55863RrH {
    public final /* synthetic */ AiBotNullStateSpaceView A00;

    public C28168DOs(AiBotNullStateSpaceView aiBotNullStateSpaceView) {
        this.A00 = aiBotNullStateSpaceView;
    }

    @Override // p000X.InterfaceC55863RrH
    public void CB0(int i) {
    }

    @Override // p000X.InterfaceC55863RrH
    public void CB8(boolean z, int i) {
    }

    @Override // p000X.InterfaceC55863RrH
    public void CLr(boolean z) {
        int i;
        int i2;
        boolean zA1U = C18O.A1U(Build.VERSION.SDK_INT, 30);
        AiBotNullStateSpaceView aiBotNullStateSpaceView = this.A00;
        aiBotNullStateSpaceView.clearAnimation();
        D33 d33 = aiBotNullStateSpaceView.A01;
        if (z) {
            i = d33.A00;
            i2 = d33.A01;
        } else {
            i = d33.A01;
            i2 = d33.A00;
        }
        if (!zA1U) {
            aiBotNullStateSpaceView.A00 = i2;
            aiBotNullStateSpaceView.requestLayout();
        } else {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
            valueAnimatorOfInt.addUpdateListener(new DBJ(valueAnimatorOfInt, aiBotNullStateSpaceView, 2));
            C0ID.A00(valueAnimatorOfInt);
        }
    }
}
