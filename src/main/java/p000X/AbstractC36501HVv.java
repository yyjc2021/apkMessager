package p000X;

import android.animation.Animator;
import android.view.View;
import android.widget.ImageView;
import com.facebook.contacts.picker.ContactPickerSingleTapActionButton;
import com.facebook.gif.AnimatedImagePlayButtonView;
import com.facebook.messaging.rtc.incall.impl.active.video.VideoControls;
import com.facebook.rtc.views.self.SelfOverlayContentView;

/* renamed from: X.HVv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36501HVv implements Animator.AnimatorListener {
    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        InterfaceC44328Kuo interfaceC44328Kuo;
        JXW jxwA0S;
        ImageView imageView;
        if (this instanceof C39076Ifn) {
            C39076Ifn c39076Ifn = (C39076Ifn) this;
            switch (c39076Ifn.f2264$t) {
                case 0:
                    ContactPickerSingleTapActionButton contactPickerSingleTapActionButton = (ContactPickerSingleTapActionButton) c39076Ifn.A00;
                    if (contactPickerSingleTapActionButton.A05 == C0RG.A01) {
                        ContactPickerSingleTapActionButton.A03(contactPickerSingleTapActionButton, C0RG.A0C, false);
                        return;
                    }
                    return;
                case 1:
                    AnimatedImagePlayButtonView animatedImagePlayButtonView = (AnimatedImagePlayButtonView) c39076Ifn.A00;
                    jxwA0S = AbstractC36440HSv.A0S(animatedImagePlayButtonView);
                    imageView = animatedImagePlayButtonView.A03;
                    break;
                case 2:
                    AnimatedImagePlayButtonView animatedImagePlayButtonView2 = (AnimatedImagePlayButtonView) c39076Ifn.A00;
                    AbstractC36440HSv.A0S(animatedImagePlayButtonView2).A00(animatedImagePlayButtonView2.A03);
                    AbstractC36440HSv.A0S(animatedImagePlayButtonView2).A00(animatedImagePlayButtonView2.A04);
                    jxwA0S = AbstractC36440HSv.A0S(animatedImagePlayButtonView2);
                    imageView = animatedImagePlayButtonView2.A02;
                    break;
                case 3:
                    G9c g9c = ((C56369S3o) c39076Ifn.A00).A01;
                    if (g9c != null) {
                        g9c.A00();
                        return;
                    }
                    return;
                case 4:
                    View view = ((VideoControls) c39076Ifn.A00).A00;
                    if (view == null) {
                        C24750yX.A0O("controlButtonsLayout");
                        throw C0RU.createAndThrow();
                    }
                    view.setVisibility(4);
                    return;
                case 5:
                    View view2 = (View) c39076Ifn.A00;
                    AbstractC36436HSr.A18(view2);
                    view2.animate().alpha(0.0f);
                    view2.animate().setDuration(30L);
                    return;
                default:
                    SelfOverlayContentView selfOverlayContentView = (SelfOverlayContentView) c39076Ifn.A00;
                    selfOverlayContentView.A08.A01().animate().setListener(null);
                    selfOverlayContentView.BSS();
                    return;
            }
            jxwA0S.A00(imageView);
            return;
        }
        C39075Ifm c39075Ifm = (C39075Ifm) this;
        int i = c39075Ifm.f2263$t;
        C24750yX.A0G(animator, 0);
        View view3 = (View) c39075Ifm.A01;
        switch (i) {
            case 1:
                view3.setVisibility(4);
            case 0:
            case 2:
                view3.animate().setListener(null);
                interfaceC44328Kuo = (InterfaceC44328Kuo) c39075Ifm.A00;
                if (interfaceC44328Kuo == null) {
                    return;
                }
                interfaceC44328Kuo.Bp5();
                return;
            default:
                view3.setVisibility(4);
                view3.animate().setListener(null);
                interfaceC44328Kuo = (InterfaceC44328Kuo) c39075Ifm.A00;
                interfaceC44328Kuo.Bp5();
                return;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
