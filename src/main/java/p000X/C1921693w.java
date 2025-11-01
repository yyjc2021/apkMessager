package p000X;

import android.animation.ValueAnimator;
import android.widget.ImageButton;
import android.widget.TextView;
import com.facebook.messaging.rtc.incall.impl.countdown.RtcGroupCountdownOverlay;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.rtc.views.common.CountdownView;
import com.facebook.widget.FacebookProgressCircleView;

/* renamed from: X.93w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1921693w implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f637$t;
    public final Object A00;

    public C1921693w(Object obj, int i) {
        this.f637$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C37071Hi4 c37071Hi4;
        switch (this.f637$t) {
            case 0:
                C24750yX.A0G(valueAnimator, 0);
                C37071Hi4 c37071Hi42 = (C37071Hi4) this.A00;
                Object animatedValue = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                c37071Hi42.A01 = AnonymousClass001.A01(animatedValue);
                c37071Hi4 = c37071Hi42;
                break;
            case 1:
                C24750yX.A0G(valueAnimator, 0);
                float animatedFraction = 1.0f - valueAnimator.getAnimatedFraction();
                CountdownView countdownView = (CountdownView) this.A00;
                FacebookProgressCircleView facebookProgressCircleView = countdownView.A04;
                if (facebookProgressCircleView == null) {
                    C24750yX.A0F(facebookProgressCircleView);
                }
                facebookProgressCircleView.setProgress(100.0f * animatedFraction);
                int iCeil = (int) Math.ceil(animatedFraction * countdownView.A00);
                if (countdownView.A06) {
                    if (iCeil != 0) {
                        TextView textView = countdownView.A02;
                        if (textView == null) {
                            C24750yX.A0F(textView);
                        }
                        textView.setText(String.valueOf(iCeil));
                        return;
                    }
                    countdownView.A06 = false;
                    C1921793z c1921793z = countdownView.A03;
                    if (c1921793z != null) {
                        RtcGroupCountdownOverlay rtcGroupCountdownOverlay = c1921793z.A00;
                        ImageButton imageButton = rtcGroupCountdownOverlay.A01;
                        if (imageButton != null) {
                            imageButton.setEnabled(false);
                        }
                        C1921393t c1921393t = rtcGroupCountdownOverlay.A06;
                        if (c1921393t != null) {
                            C1921193q c1921193q = (C1921193q) c1921393t.A00.A02.getValue();
                            C8BY c8byA0v = AbstractC165627oS.A0v(c1921193q.A02);
                            AbstractC165617oR.A0M(c1921193q.A06).A01();
                            RtcCallStartParams rtcCallStartParams = AbstractC165637oT.A0m(c1921193q.A07).A08;
                            boolean z = false;
                            if (rtcCallStartParams != null && rtcCallStartParams.A04.size() <= 15) {
                                z = true;
                            }
                            c8byA0v.A0s(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                C24750yX.A0G(valueAnimator, 0);
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue2, AbstractC76793hO.A00(0));
                float fA00 = C18N.A00(animatedValue2);
                C9WB c9wb = (C9WB) this.A00;
                c9wb.A01 = 6.0f * (1.0f - Math.abs((1.0f - AbstractC165607oQ.A01(1.0f, 4.0f * fA00)) + 1.0f));
                c9wb.A00 = 30.0f * (1.0f - AbstractC165607oQ.A01(1.0f, fA00 * 2.0f));
                c37071Hi4 = c9wb;
                break;
        }
        c37071Hi4.invalidateSelf();
    }
}
