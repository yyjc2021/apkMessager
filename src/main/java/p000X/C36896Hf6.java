package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.Handler;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerView;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import com.facebook.smartcapture.p109ui.view.ArrowHintView;
import com.facebook.smartcapture.p109ui.view.FaceCaptureProgressView;
import com.facebook.smartcapture.p109ui.view.FaceDirectionHintView;
import com.facebook.video.plugins.ClickToPlayAnimationPlugin;
import com.facebook.widget.text.BetterTextView;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.Hf6 */
/* loaded from: classes8.dex */
public final class C36896Hf6 extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f2186$t;
    public final Object A00;

    public C36896Hf6(View view, int i) {
        this.f2186$t = i;
        this.A00 = view;
    }

    public static void A00(Animator animator, Object obj, int i) {
        animator.addListener(new C36896Hf6(obj, i));
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        C40782JSb c40782JSb;
        switch (this.f2186$t) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.A00;
                actionBarOverlayLayout.A02 = null;
                actionBarOverlayLayout.A07 = false;
                return;
            case 3:
                C36951Hg1.A01((C36951Hg1) this.A00);
                return;
            case 10:
                RectF rectF = C42027Ju7.A0P;
                C42027Ju7 c42027Ju7 = (C42027Ju7) this.A00;
                c42027Ju7.A05 = false;
                c42027Ju7.A0F.A02();
                return;
            case 11:
                c40782JSb = (C40782JSb) this.A00;
                break;
            case 12:
                c40782JSb = (C40782JSb) this.A00;
                c40782JSb.A00 = true;
                break;
            case 13:
                ((MontageProgressIndicatorView) this.A00).A05 = true;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
        BetterTextView betterTextView = c40782JSb.A03;
        betterTextView.setAlpha(0.0f);
        betterTextView.setVisibility(4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:318:0x013b, code lost:
    
        if (r1 == null) goto L319;
     */
    /* JADX WARN: Removed duplicated region for block: B:294:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x00d1  */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAnimationEnd(Animator animator) {
        View view;
        int i;
        InterfaceC44297KuI interfaceC44297KuI;
        C38991Ie5 c38991Ie5;
        ImageView imageView;
        String str;
        ValueAnimator valueAnimator;
        TextView textView;
        Animator animator2;
        switch (this.f2186$t) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.A00;
                actionBarOverlayLayout.A02 = null;
                actionBarOverlayLayout.A07 = false;
                return;
            case 1:
                ((AbstractC59561TsQ) this.A00).A0I();
                animator.removeListener(this);
                return;
            case 2:
                C36956Hg6 c36956Hg6 = (C36956Hg6) this.A00;
                C36956Hg6.A00(c36956Hg6, new L9C(c36956Hg6, 9));
                return;
            case 3:
                C36951Hg1.A01((C36951Hg1) this.A00);
                return;
            case 4:
                C37016HhB c37016HhB = (C37016HhB) this.A00;
                Aw1 aw1 = c37016HhB.A01;
                aw1.setVisibility(4);
                aw1.A00();
                c37016HhB.A00.A00();
                return;
            case 5:
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 6:
                C62O c62oA01 = ((J8Y) this.A00).A01();
                if (c62oA01 != null) {
                    c62oA01.setAlpha(0);
                    return;
                }
                return;
            case 7:
                C24750yX.A0G(animator, 0);
                ValueAnimator valueAnimator2 = (ValueAnimator) animator;
                animator.removeListener(this);
                C37104Hib c37104Hib = (C37104Hib) this.A00;
                Interpolator interpolator = C37104Hib.A0F;
                c37104Hib.A07 = true;
                float[] fArrA1Y = AbstractC36435HSq.A1Y();
                // fill-array-data instruction
                fArrA1Y[0] = 0.75f;
                fArrA1Y[1] = 0.99f;
                valueAnimator2.setFloatValues(fArrA1Y);
                valueAnimator2.setInterpolator(new DecelerateInterpolator(4.0f));
                valueAnimator2.setDuration(20000L);
                animator2 = valueAnimator2;
                C0ID.A00(animator2);
                return;
            case 8:
                ((JV8) this.A00).A00();
                return;
            case 9:
                ((C41970Jsh) this.A00).A03(false);
                return;
            case 10:
                RectF rectF = C42027Ju7.A0P;
                C42027Ju7 c42027Ju7 = (C42027Ju7) this.A00;
                c42027Ju7.A05 = false;
                c42027Ju7.A0F.A02();
                return;
            case 11:
                view = ((C40782JSb) this.A00).A03;
                i = 4;
                view.setVisibility(i);
                return;
            case 12:
                C40782JSb c40782JSb = (C40782JSb) this.A00;
                if (c40782JSb.A00) {
                    c40782JSb.A00 = false;
                    return;
                } else {
                    animator2 = c40782JSb.A01;
                    C0ID.A00(animator2);
                    return;
                }
            case 13:
                MontageProgressIndicatorView montageProgressIndicatorView = (MontageProgressIndicatorView) this.A00;
                if (!montageProgressIndicatorView.A05 && (interfaceC44297KuI = montageProgressIndicatorView.A04) != null) {
                    interfaceC44297KuI.onFinish();
                }
                montageProgressIndicatorView.A05 = false;
                return;
            case 14:
                MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView = (MontageViewerSwipeableMediaPickerView) this.A00;
                MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = montageViewerSwipeableMediaPickerView.A04;
                montageViewerSwipeableMediaPickerView.A0U(montageViewerSwipeableMediaPickerContainerView, new FrameLayout.LayoutParams(montageViewerSwipeableMediaPickerContainerView.getWidth(), montageViewerSwipeableMediaPickerContainerView.getHeight(), 80));
                L6B l6b = montageViewerSwipeableMediaPickerView.A02;
                if (l6b != null) {
                    l6b.CG0();
                    return;
                }
                return;
            case 15:
                AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                TFE tfe = (TFE) this.A00;
                AbstractC36436HSr.A0v(tfe.A05, tfe.A04, animatorSetA0Q);
                animator2 = animatorSetA0Q;
                C0ID.A00(animator2);
                return;
            case 16:
                C41963JsY c41963JsY = (C41963JsY) this.A00;
                c41963JsY.A03.setVisibility(8);
                c41963JsY.A02.setVisibility(8);
                return;
            case 17:
                c38991Ie5 = (C38991Ie5) this.A00;
                c38991Ie5.setAlpha(1.0f);
                c38991Ie5.A00 = null;
                return;
            case 18:
                c38991Ie5 = (C38991Ie5) this.A00;
                c38991Ie5.setVisibility(8);
                c38991Ie5.A00 = null;
                return;
            case 19:
                ((C2JG) this.A00).A02();
                return;
            case 20:
                view = (View) this.A00;
                i = 8;
                view.setVisibility(i);
                return;
            case 21:
                C40780JRz c40780JRz = (C40780JRz) this.A00;
                if (c40780JRz.A00) {
                    return;
                }
                c40780JRz.A02.post(new RunnableC42968KSu(c40780JRz));
                return;
            case 22:
            case 29:
            case 34:
            default:
                super.onAnimationEnd(animator);
                return;
            case 23:
                FaceCaptureProgressView faceCaptureProgressView = (FaceCaptureProgressView) this.A00;
                Property property = FaceCaptureProgressView.A0J;
                faceCaptureProgressView.A01 = null;
                return;
            case 24:
                ((Runnable) this.A00).run();
                return;
            case 25:
                FaceDirectionHintView faceDirectionHintView = (FaceDirectionHintView) this.A00;
                Interpolator interpolator2 = FaceDirectionHintView.A08;
                ImageView imageView2 = faceDirectionHintView.A02;
                str = "faceEyesView";
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    ImageView imageView3 = faceDirectionHintView.A02;
                    if (imageView3 != null) {
                        imageView3.setAlpha(1.0f);
                        ImageView imageView4 = faceDirectionHintView.A03;
                        str = "faceNoseView";
                        if (imageView4 != null) {
                            imageView4.setVisibility(0);
                            ImageView imageView5 = faceDirectionHintView.A03;
                            if (imageView5 != null) {
                                imageView5.setAlpha(1.0f);
                                ImageView imageView6 = faceDirectionHintView.A01;
                                str = "checkView";
                                if (imageView6 != null) {
                                    imageView6.setVisibility(8);
                                    imageView = faceDirectionHintView.A01;
                                    break;
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 26:
                ViewGroup viewGroup = (ViewGroup) this.A00;
                viewGroup.removeAllViews();
                ViewParent parent = viewGroup.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(viewGroup);
                    return;
                }
                return;
            case 27:
                AnimatedHintsTextLayout animatedHintsTextLayout = (AnimatedHintsTextLayout) this.A00;
                ValueAnimator valueAnimator3 = animatedHintsTextLayout.A04;
                str = "fadeInAnimator";
                if (valueAnimator3 != null) {
                    if (valueAnimator3.isRunning()) {
                        ValueAnimator valueAnimator4 = animatedHintsTextLayout.A04;
                        if (valueAnimator4 != null) {
                            valueAnimator4.end();
                            valueAnimator = animatedHintsTextLayout.A05;
                            str = "fadeOutAnimator";
                            if (valueAnimator != null) {
                            }
                        }
                    } else {
                        valueAnimator = animatedHintsTextLayout.A05;
                        str = "fadeOutAnimator";
                        if (valueAnimator != null) {
                            if (valueAnimator.isRunning()) {
                                ValueAnimator valueAnimator5 = animatedHintsTextLayout.A05;
                                if (valueAnimator5 != null) {
                                    valueAnimator5.end();
                                    int i2 = animatedHintsTextLayout.A02 + 1;
                                    List list = animatedHintsTextLayout.A0D;
                                    int iA0P = AbstractC36435HSq.A0P(list, i2);
                                    animatedHintsTextLayout.A02 = iA0P;
                                    CharSequence charSequence = (CharSequence) list.get(iA0P);
                                    textView = animatedHintsTextLayout.A07;
                                    if (textView != null) {
                                    }
                                }
                            } else {
                                int i22 = animatedHintsTextLayout.A02 + 1;
                                List list2 = animatedHintsTextLayout.A0D;
                                int iA0P2 = AbstractC36435HSq.A0P(list2, i22);
                                animatedHintsTextLayout.A02 = iA0P2;
                                CharSequence charSequence2 = (CharSequence) list2.get(iA0P2);
                                textView = animatedHintsTextLayout.A07;
                                if (textView != null) {
                                    str = "currentHintTextView";
                                } else {
                                    textView.setAlpha(1.0f);
                                    textView.setHint(charSequence2);
                                    TextView textView2 = animatedHintsTextLayout.A08;
                                    if (textView2 != null) {
                                        textView2.setHint((CharSequence) list2.get(AbstractC36435HSq.A0P(list2, animatedHintsTextLayout.A02 + 1)));
                                        textView2.setAlpha(0.0f);
                                        animatedHintsTextLayout.A00 = 0.0f;
                                        animatedHintsTextLayout.A01 = 1.0f;
                                        AnimatedHintsTextLayout.A04(animatedHintsTextLayout);
                                        animatedHintsTextLayout.A0C.sendEmptyMessageDelayed(2, animatedHintsTextLayout.A03);
                                        return;
                                    }
                                    str = "nextHintTextView";
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 28:
                imageView = ((ClickToPlayAnimationPlugin) this.A00).A01;
                imageView.setVisibility(8);
                imageView.setAlpha(0.0f);
                return;
            case 30:
                C24750yX.A0G(animator, 0);
                super.onAnimationEnd(animator);
                animator2 = ((C52799PtZ) this.A00).A01;
                C0ID.A00(animator2);
                return;
            case 31:
                ((HideBottomViewOnScrollBehavior) this.A00).A02 = null;
                return;
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((AbstractC41920Jrl) this.A00).A05();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((JSG) this.A00).A02.A0d(false);
                return;
            case 36:
                C39325Imz c39325Imz = (C39325Imz) this.A00;
                ((JSG) c39325Imz).A01.setChecked(c39325Imz.A0C);
                animator2 = c39325Imz.A01;
                C0ID.A00(animator2);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24750yX.A0G(animator, 0);
                super.onAnimationEnd(animator);
                C37300Hmo c37300Hmo = (C37300Hmo) this.A00;
                if (c37300Hmo.A0E) {
                    animator2 = c37300Hmo.A00;
                    C0ID.A00(animator2);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0076, code lost:
    
        if (r1 == null) goto L80;
     */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAnimationStart(Animator animator) {
        int i;
        View view;
        View view2;
        View view3;
        switch (this.f2186$t) {
            case 4:
                C37016HhB c37016HhB = (C37016HhB) this.A00;
                Aw1 aw1 = c37016HhB.A01;
                aw1.A01();
                Aw1 aw12 = c37016HhB.A00;
                aw12.A01();
                i = 0;
                aw1.setVisibility(0);
                view = aw12;
                view.setVisibility(i);
                return;
            case 12:
                view2 = ((C40782JSb) this.A00).A03;
                i = 0;
                view = view2;
                view.setVisibility(i);
                return;
            case 16:
                C41963JsY c41963JsY = (C41963JsY) this.A00;
                c41963JsY.A03.setVisibility(0);
                c41963JsY.A02.setVisibility(0);
                return;
            case 17:
            case 18:
                view2 = (View) this.A00;
                i = 0;
                view = view2;
                view.setVisibility(i);
                return;
            case 19:
                AbstractC22352AkD.A1T(this.A00);
                return;
            case 22:
                ArrowHintView arrowHintView = (ArrowHintView) this.A00;
                arrowHintView.A00 = arrowHintView.A05;
                ImageView imageView = arrowHintView.A02;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    view3 = arrowHintView.A02;
                    break;
                }
                C24750yX.A0O("checkView");
                throw C0RU.createAndThrow();
            case 29:
                view3 = (View) this.A00;
                view3.setVisibility(0);
                view3.setAlpha(0.0f);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC41920Jrl abstractC41920Jrl = (AbstractC41920Jrl) this.A00;
                Handler handler = AbstractC41920Jrl.A0H;
                SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) abstractC41920Jrl.A0D;
                snackbarContentLayout.A01.setAlpha(0.0f);
                snackbarContentLayout.A01.animate().alpha(1.0f).setDuration(180L).setStartDelay(70L).start();
                if (snackbarContentLayout.A00.getVisibility() == 0) {
                    snackbarContentLayout.A00.setAlpha(0.0f);
                    snackbarContentLayout.A00.animate().alpha(1.0f).setDuration(180L).setStartDelay(70L).start();
                    return;
                }
                return;
            case 34:
                ((JSG) this.A00).A02.A0d(true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    @NeverInline
    public C36896Hf6(Object obj, int i) {
        this.f2186$t = i;
        this.A00 = obj;
    }
}
