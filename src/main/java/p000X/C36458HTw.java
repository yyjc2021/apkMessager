package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.media.picker.MediaPickerPopupVideoView;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerView;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import com.facebook.smartcapture.components.ContourView;
import com.facebook.smartcapture.components.DarkenedFrameView;
import com.facebook.smartcapture.components.DottedAlignmentView;
import com.facebook.smartcapture.logging.C0251MC;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HTw */
/* loaded from: classes8.dex */
public final class C36458HTw implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f2116$t;
    public final Object A00;

    public C36458HTw(AbstractC41920Jrl abstractC41920Jrl, int i) {
        this.f2116$t = i;
        this.A00 = abstractC41920Jrl;
    }

    public static float A00(Object obj, float f, int i) {
        ((Number) obj).floatValue();
        return (float) Math.sin(f - ((i * 3.141592653589793d) / 6.0d));
    }

    public static int A01(float f, float f2, int i, int i2) {
        return C09670Ly.A01(f2 + ((i - i2) * f));
    }

    public static Object A02(C36458HTw c36458HTw, Object obj) {
        C24750yX.A0G(obj, 0);
        return c36458HTw.A00;
    }

    public static void A03(ValueAnimator valueAnimator, Object obj, int i) {
        valueAnimator.addUpdateListener(new C36458HTw(obj, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:533:0x0017, code lost:
    
        if (r1 == null) goto L534;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:785:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.facebook.smartcapture.components.DottedAlignmentView] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView] */
    /* JADX WARN: Type inference failed for: r5v23, types: [X.Hkz] */
    /* JADX WARN: Type inference failed for: r5v25, types: [X.Hkz] */
    /* JADX WARN: Type inference failed for: r5v27, types: [com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView] */
    /* JADX WARN: Type inference failed for: r5v29, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v30, types: [com.facebook.messaging.ui.systembars.SystemBarConsumingFrameLayout] */
    /* JADX WARN: Type inference failed for: r5v32, types: [com.facebook.smartcapture.components.DarkenedFrameView] */
    /* JADX WARN: Type inference failed for: r5v35, types: [X.HgO] */
    /* JADX WARN: Type inference failed for: r5v36, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v38, types: [X.Hl1] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.Hib] */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.Hib] */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.graphics.drawable.Drawable] */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ?? r5;
        int iA03;
        View view;
        J8Y j8y;
        Drawable drawableA01;
        View view2;
        float fA04;
        float[] fArr;
        float fA00;
        View view3;
        Drawable drawable;
        int iA01;
        C45441zC c45441zC;
        Object animatedValue;
        C39200Ij3 c39200Ij3;
        float fMin;
        float fA042;
        View view4;
        JSG jsg;
        View view5;
        float fA043;
        String str;
        C125895wF c125895wF;
        String str2;
        switch (this.f2116$t) {
            case 0:
                C36951Hg1 c36951Hg1 = (C36951Hg1) this.A00;
                c36951Hg1.A01 = super/*android.animation.ValueAnimator*/.getCurrentPlayTime();
                return;
            case 1:
                C37016HhB c37016HhB = (C37016HhB) this.A00;
                float animatedFraction = c37016HhB.getAnimatedFraction();
                int iIntValue = c37016HhB.A06.intValue();
                if (iIntValue == 0) {
                    Aw1 aw1 = c37016HhB.A01;
                    int[] iArrA03 = aw1.A03();
                    int i = iArrA03[0];
                    int i2 = iArrA03[1];
                    Aw1 aw12 = c37016HhB.A00;
                    int[] iArrA032 = aw12.A03();
                    int i3 = iArrA032[0];
                    int i4 = iArrA032[1];
                    int width = aw1.getWidth();
                    int height = aw1.getHeight();
                    int width2 = aw12.getWidth();
                    int height2 = aw12.getHeight();
                    if (width != 0 && height != 0 && width2 != 0 && height2 != 0) {
                        float f = width2;
                        float f2 = width;
                        float f3 = height2;
                        float f4 = height;
                        float f5 = f4 / f3;
                        float f6 = (((f / f2) - 1.0f) * animatedFraction) + 1.0f;
                        float f7 = (((f3 / f4) - 1.0f) * animatedFraction) + 1.0f;
                        float fA002 = AbstractC36435HSq.A00(1.0f, f2 / f, animatedFraction);
                        float f8 = ((1.0f - f5) * animatedFraction) + f5;
                        float f9 = i;
                        float f10 = (i3 - i) * animatedFraction;
                        int iA012 = C09670Ly.A01((f9 - ((f2 - (f2 * f6)) / 2.0f)) + f10);
                        int iA013 = C09670Ly.A01((f9 - ((f - (f * fA002)) / 2.0f)) + f10);
                        float f11 = i2;
                        float f12 = f11 - ((f4 - (f4 * f7)) / 2.0f);
                        float f13 = (i4 - i2) * animatedFraction;
                        int iA014 = C09670Ly.A01(f12 + f13);
                        int iA015 = C09670Ly.A01((f11 - ((f3 - (f3 * f8)) / 2.0f)) + f13);
                        HTZ htz = c37016HhB.A04;
                        HTZ htzA00 = htz != null ? C37016HhB.A00(c37016HhB, htz, f6, f7) : null;
                        HTZ htz2 = c37016HhB.A03;
                        HTZ htzA002 = htz2 != null ? C37016HhB.A00(c37016HhB, htz2, fA002, f8) : null;
                        aw1.A02(htzA00, f6, f7, iA012, iA014, width, height);
                        aw12.A02(htzA002, fA002, f8, iA013, iA015, width2, height2);
                        return;
                    }
                } else if (iIntValue == 1) {
                    Aw1 aw13 = c37016HhB.A01;
                    int[] iArrA033 = aw13.A03();
                    int i5 = iArrA033[0];
                    int i6 = iArrA033[1];
                    Aw1 aw14 = c37016HhB.A00;
                    int[] iArrA034 = aw14.A03();
                    int i7 = iArrA034[0];
                    int i8 = iArrA034[1];
                    int width3 = aw13.getWidth();
                    int height3 = aw13.getHeight();
                    int width4 = aw14.getWidth();
                    int height4 = aw14.getHeight();
                    if (width3 != 0 && height3 != 0 && width4 != 0 && height4 != 0) {
                        float f14 = width3;
                        float f15 = width4;
                        float f16 = height3;
                        float f17 = height4;
                        float fMin2 = Math.min(f14 / f15, f16 / f17);
                        float f18 = f14 / fMin2;
                        float f19 = f16 / fMin2;
                        float f20 = fMin2 + ((1.0f - fMin2) * animatedFraction);
                        int iA016 = A01(animatedFraction, i5 - ((f18 - (f18 * f20)) / 2.0f), i7, i5);
                        int iA017 = A01(animatedFraction, i6 - ((f19 - (f19 * f20)) / 2.0f), i8, i6);
                        int iA018 = C09670Ly.A01(f18 + ((f15 - f18) * animatedFraction));
                        int iA019 = C09670Ly.A01(f19 + ((f17 - f19) * animatedFraction));
                        HTZ htz3 = c37016HhB.A04;
                        HTZ htzA003 = htz3 != null ? C37016HhB.A00(c37016HhB, htz3, f20, f20) : null;
                        HTZ htz4 = c37016HhB.A03;
                        HTZ htzA004 = htz4 != null ? C37016HhB.A00(c37016HhB, htz4, f20, f20) : null;
                        aw13.A02(htzA003, f20, f20, iA016, iA017, iA018, iA019);
                        aw14.A02(htzA004, f20, f20, iA016, iA017, iA018, iA019);
                        return;
                    }
                } else {
                    if (iIntValue != 2) {
                        throw C18N.A16();
                    }
                    Aw1 aw15 = c37016HhB.A01;
                    int[] iArrA035 = aw15.A03();
                    int i9 = iArrA035[0];
                    int i10 = iArrA035[1];
                    Aw1 aw16 = c37016HhB.A00;
                    int[] iArrA036 = aw16.A03();
                    int i11 = iArrA036[0];
                    int i12 = iArrA036[1];
                    int width5 = aw15.getWidth();
                    int height5 = aw15.getHeight();
                    int width6 = aw16.getWidth();
                    int height6 = aw16.getHeight();
                    if (width5 != 0 && height5 != 0 && width6 != 0 && height6 != 0) {
                        int iA0110 = A01(animatedFraction, i9, i11, i9);
                        int iA0111 = A01(animatedFraction, i10, i12, i10);
                        int iA0112 = A01(animatedFraction, width5, width6, width5);
                        int iA0113 = A01(animatedFraction, height5, height6, height5);
                        HTZ htz5 = c37016HhB.A04;
                        HTZ htzA005 = htz5 != null ? C37016HhB.A00(c37016HhB, htz5, 1.0f, 1.0f) : null;
                        HTZ htz6 = c37016HhB.A03;
                        HTZ htzA006 = htz6 != null ? C37016HhB.A00(c37016HhB, htz6, 1.0f, 1.0f) : null;
                        aw15.A02(htzA005, 1.0f, 1.0f, iA0110, iA0111, iA0112, iA0113);
                        aw16.A02(htzA006, 1.0f, 1.0f, iA0110, iA0111, iA0112, iA0113);
                        return;
                    }
                }
                AbstractC36971HgL.A02("bk.components.animated.SharedElementContainer", "Source or destination container has zero size. Skipping animation frame.");
                return;
            case 2:
                AbstractC36438HSt.A1B((View) this.A00, AbstractC36439HSu.A02(valueAnimator));
                return;
            case 3:
                view = (View) this.A00;
                view.requestLayout();
                return;
            case 4:
                C37105Hic c37105Hic = (C37105Hic) A02(this, valueAnimator);
                TimeInterpolator timeInterpolator = C37105Hic.A0D;
                if (!c37105Hic.A07) {
                    c37105Hic.setAlpha(AbstractC36439HSu.A03(valueAnimator));
                }
                c37105Hic.A07 = !c37105Hic.A07;
                return;
            case 5:
                j8y = ((J4A) A02(this, valueAnimator)).A02;
                drawableA01 = j8y.A01();
                if (drawableA01 == null) {
                    return;
                }
                drawableA01.setAlpha(AbstractC36439HSu.A03(valueAnimator));
                return;
            case 6:
                j8y = (J8Y) A02(this, valueAnimator);
                drawableA01 = j8y.A01();
                if (drawableA01 == null) {
                }
                drawableA01.setAlpha(AbstractC36439HSu.A03(valueAnimator));
                return;
            case 7:
                drawableA01 = (Drawable) A02(this, valueAnimator);
                drawableA01.setAlpha(AbstractC36439HSu.A03(valueAnimator));
                return;
            case 8:
                C24750yX.A0G(valueAnimator, 0);
                float fA003 = AbstractC22361AkM.A00(valueAnimator) * 4.0f;
                int i13 = (int) fA003;
                float f21 = fA003 - i13;
                float[] fArr2 = C37104Hib.A0J;
                Interpolator interpolator = C37104Hib.A0H;
                int i14 = i13 % 5;
                float f22 = fArr2[i14];
                int i15 = (i13 + 1) % 5;
                float f23 = fArr2[i15];
                float interpolation = interpolator.getInterpolation(f21);
                float f24 = (f22 * (1.0f - interpolation)) + (f23 * interpolation);
                float[] fArr3 = C37104Hib.A0K;
                Interpolator interpolator2 = C37104Hib.A0F;
                float f25 = fArr3[i14];
                float f26 = fArr3[i15];
                float interpolation2 = interpolator2.getInterpolation(f21);
                float f27 = (f25 * (1.0f - interpolation2)) + (f26 * interpolation2);
                float[] fArr4 = C37104Hib.A0I;
                float f28 = fArr4[i14];
                float f29 = fArr4[i15];
                float interpolation3 = interpolator2.getInterpolation(f21);
                ?? r52 = (C37104Hib) this.A00;
                r52.A02 = ((f27 * 360.0f) + f24) - 90.0f;
                r52.A01 = (((f28 * (1.0f - interpolation3)) + (f29 * interpolation3)) - f27) * 360.0f;
                c125895wF = r52;
                c125895wF.invalidateSelf();
                return;
            case 9:
                C24750yX.A0G(valueAnimator, 0);
                float fA004 = AbstractC22361AkM.A00(valueAnimator);
                float interpolation4 = C37104Hib.A0G.getInterpolation(fA004);
                ?? r53 = (C37104Hib) this.A00;
                if (r53.A07) {
                    r53.A00(fA004);
                    c125895wF = r53;
                } else {
                    r53.A00(interpolation4 * 0.75f);
                    c125895wF = r53;
                }
                c125895wF.invalidateSelf();
                return;
            case 10:
                ((TextView) this.A00).setTextSize(2, AbstractC36439HSu.A02(valueAnimator));
                return;
            case 11:
                ((C41970Jsh) A02(this, valueAnimator)).A02(AbstractC36439HSu.A03(valueAnimator));
                return;
            case 12:
                C42027Ju7 c42027Ju7 = (C42027Ju7) A02(this, valueAnimator);
                float fA005 = AbstractC22361AkM.A00(valueAnimator);
                RectF rectF = C42027Ju7.A0P;
                int i16 = 0;
                do {
                    fArr = c42027Ju7.A0G;
                    fArr[i16] = ((1.0f - fA005) * c42027Ju7.A0I[i16]) + (c42027Ju7.A0J[i16] * fA005);
                    i16++;
                } while (i16 < 9);
                Matrix matrix = c42027Ju7.A08;
                matrix.setValues(fArr);
                C42027Ju7.A01(matrix, c42027Ju7);
                return;
            case 13:
                J4F j4f = (J4F) A02(this, valueAnimator);
                iA03 = AbstractC36439HSu.A03(valueAnimator);
                view = j4f.A02;
                if (view == null) {
                    return;
                }
                if (view.getLayoutParams() != null || (layoutParams = view.getLayoutParams()) == null) {
                    return;
                }
                layoutParams.height = iA03;
                view.setLayoutParams(layoutParams);
                view.requestLayout();
                return;
            case 14:
                int iA02 = AbstractC36439HSu.A02(valueAnimator);
                view = (View) this.A00;
                view.getLayoutParams().height = iA02;
                view.requestLayout();
                return;
            case 15:
                J6O j6o = (J6O) this.A00;
                MediaPickerPopupVideoView mediaPickerPopupVideoView = j6o.A03;
                if (mediaPickerPopupVideoView != null) {
                    mediaPickerPopupVideoView.setScaleX(AbstractC36438HSt.A04(valueAnimator));
                    view2 = j6o.A03;
                    fA04 = AbstractC36438HSt.A04(valueAnimator);
                    view2.setScaleY(fA04);
                    return;
                }
                return;
            case 16:
                C24750yX.A0G(valueAnimator, 0);
                fA00 = AbstractC22361AkM.A00(valueAnimator);
                view3 = ((J7l) this.A00).A0C.A04;
                view3.setAlpha(fA00);
                return;
            case 17:
                view = ((J7l) A02(this, valueAnimator)).A09;
                if (view != null) {
                    iA03 = AbstractC36439HSu.A03(valueAnimator);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    layoutParams.height = iA03;
                    view.setLayoutParams(layoutParams);
                    view.requestLayout();
                    return;
                }
                return;
            case 18:
                int iA022 = AbstractC36439HSu.A02(valueAnimator);
                C39238IkA c39238IkA = (C39238IkA) this.A00;
                c39238IkA.A00 = iA022;
                C39238IkA.A03(c39238IkA, iA022);
                view = c39238IkA.A04;
                if (view == null) {
                    str = "mediaMessageContainer";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                view.requestLayout();
                return;
            case 19:
                r5 = (C37234Hkz) A02(this, valueAnimator);
                float fA006 = AbstractC22361AkM.A00(valueAnimator);
                int i17 = C37234Hkz.A05;
                r5.A00 = fA006;
                r5.invalidate();
                return;
            case 20:
                C24750yX.A0G(valueAnimator, 0);
                r5 = (C37234Hkz) this.A00;
                int i18 = C37234Hkz.A05;
                C36995Hgk c36995Hgk = r5.A02;
                float fA007 = AbstractC22361AkM.A00(valueAnimator);
                PointF pointF = (PointF) c36995Hgk.A01;
                C24750yX.A0G(pointF, 0);
                r5.A02 = new C36995Hgk(pointF, fA007);
                r5.invalidate();
                return;
            case 21:
                r5 = (MontageProgressIndicatorView) A02(this, valueAnimator);
                float fA008 = AbstractC22361AkM.A00(valueAnimator);
                r5.A00 = fA008;
                InterfaceC44296KuH interfaceC44296KuH = r5.A03;
                if (interfaceC44296KuH != null) {
                    long j = r5.A01;
                    interfaceC44296KuH.Ca9((long) (fA008 * j), j);
                }
                if (!r5.A09.A0C()) {
                    return;
                }
                r5.invalidate();
                return;
            case 22:
                r5 = (MontageProgressIndicatorView) A02(this, valueAnimator);
                r5.A00 = AbstractC22361AkM.A00(valueAnimator);
                r5.invalidate();
                return;
            case 23:
                view = ((MontageViewerSwipeableMediaPickerView) A02(this, valueAnimator)).A04;
                view.getLayoutParams().height = AbstractC36439HSu.A03(valueAnimator);
                view.requestLayout();
                return;
            case 24:
                iA03 = AbstractC36439HSu.A02(valueAnimator);
                view = ((J3O) this.A00).A01;
                if (view.getLayoutParams() != null) {
                    return;
                } else {
                    return;
                }
            case 25:
                drawable = (Drawable) this.A00;
                iA01 = AnonymousClass001.A01(valueAnimator.getAnimatedValue());
                drawable.setLevel(iA01);
                return;
            case 26:
                C24750yX.A0G(valueAnimator, 0);
                float fA009 = AbstractC22361AkM.A00(valueAnimator);
                r5 = (View) this.A00;
                r5.setAlpha(fA009);
                r5.invalidate();
                return;
            case 27:
                C24750yX.A0G(valueAnimator, 0);
                ((TextView) this.A00).setTextSize(AbstractC22361AkM.A00(valueAnimator));
                return;
            case 28:
                C37102HiZ c37102HiZ = (C37102HiZ) A02(this, valueAnimator);
                TimeInterpolator timeInterpolator2 = C37102HiZ.A08;
                if (!c37102HiZ.A04) {
                    c37102HiZ.setAlpha(AbstractC36439HSu.A03(valueAnimator));
                }
                c37102HiZ.A04 = !c37102HiZ.A04;
                return;
            case 29:
                HWA hwa = (HWA) A02(this, valueAnimator);
                hwa.A00.setColor(AbstractC36439HSu.A03(valueAnimator));
                r5 = hwa.A05.A00;
                r5.invalidate();
                return;
            case 30:
            case 31:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 51:
                c45441zC = (C45441zC) A02(this, valueAnimator);
                animatedValue = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                c45441zC.A00(animatedValue);
                return;
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            default:
                C24750yX.A0G(valueAnimator, 0);
                c45441zC = (C45441zC) this.A00;
                animatedValue = valueAnimator.getAnimatedValue();
                str2 = "null cannot be cast to non-null type kotlin.Float";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                int iA023 = AbstractC36439HSu.A02(valueAnimator);
                AbstractC39237Ik9 abstractC39237Ik9 = (AbstractC39237Ik9) this.A00;
                AbstractC39237Ik9.A01(abstractC39237Ik9, iA023);
                view = abstractC39237Ik9.A08;
                view.requestLayout();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C24750yX.A0G(valueAnimator, 0);
                float fA0010 = AbstractC22361AkM.A00(valueAnimator);
                int i19 = (int) (r1.A05 * fA0010);
                ((AbstractC39237Ik9) this.A00).setPadding(i19, i19, i19, i19);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c125895wF = (Drawable) this.A00;
                c125895wF.invalidateSelf();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                int iA024 = AbstractC36439HSu.A02(valueAnimator);
                ContourView contourView = (ContourView) this.A00;
                contourView.A08.setColorFilter(iA024);
                contourView.A09.setColorFilter(iA024);
                contourView.A06.setColorFilter(iA024);
                contourView.A07.setColorFilter(iA024);
                contourView.A00 = iA024;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                r5 = (DarkenedFrameView) A02(this, valueAnimator);
                RectF rectF2 = r5.A03;
                Object animatedValue2 = valueAnimator.getAnimatedValue("left");
                C24750yX.A0K(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float fA0011 = C18N.A00(animatedValue2);
                Object animatedValue3 = valueAnimator.getAnimatedValue("top");
                C24750yX.A0K(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                float fA0012 = C18N.A00(animatedValue3);
                Object animatedValue4 = valueAnimator.getAnimatedValue("right");
                C24750yX.A0K(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                float fA0013 = C18N.A00(animatedValue4);
                Object animatedValue5 = valueAnimator.getAnimatedValue("bottom");
                C24750yX.A0K(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                rectF2.set(fA0011, fA0012, fA0013, C18N.A00(animatedValue5));
                Path path = r5.A02;
                path.reset();
                float f30 = r5.A00;
                path.addRoundRect(rectF2, f30, f30, Path.Direction.CW);
                r5.invalidate();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0G(valueAnimator, 0);
                Object animatedValue6 = valueAnimator.getAnimatedValue("animation_property");
                C24750yX.A0K(animatedValue6, "null cannot be cast to non-null type kotlin.Int");
                int iA0114 = AnonymousClass001.A01(animatedValue6);
                r5 = (DottedAlignmentView) this.A00;
                if (iA0114 != r5.A02) {
                    r5.A02 = iA0114;
                    r5.invalidate();
                    return;
                }
                return;
            case 44:
                C24750yX.A0G(valueAnimator, 0);
                float fA0014 = AbstractC22361AkM.A00(valueAnimator);
                AnimatedHintsTextLayout animatedHintsTextLayout = (AnimatedHintsTextLayout) this.A00;
                animatedHintsTextLayout.A00 = -fA0014;
                animatedHintsTextLayout.A01 = 1.0f - fA0014;
                AnimatedHintsTextLayout.A04(animatedHintsTextLayout);
                return;
            case 45:
                view5 = ((AnimatedHintsTextLayout) A02(this, valueAnimator)).A08;
                if (view5 == null) {
                    str = "nextHintTextView";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                fA043 = AbstractC22361AkM.A00(valueAnimator);
                view5.setAlpha(fA043);
                return;
            case 46:
                view5 = ((AnimatedHintsTextLayout) A02(this, valueAnimator)).A07;
                if (view5 == null) {
                    str = "currentHintTextView";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                fA043 = AbstractC22361AkM.A00(valueAnimator);
                view5.setAlpha(fA043);
                return;
            case 47:
                c39200Ij3 = (C39200Ij3) this.A00;
                fMin = Math.min(AbstractC36436HSr.A04(c39200Ij3, Math.abs(c39200Ij3.A00 + c39200Ij3.A03.getTranslationY())), 1.0f);
                c39200Ij3.A07.A00(fMin);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c39200Ij3 = (C39200Ij3) this.A00;
                fMin = AbstractC36436HSr.A04(c39200Ij3, Math.abs((c39200Ij3.A00 < 0.0f ? c39200Ij3.A03 : c39200Ij3.A01).getTranslationY()));
                c39200Ij3.A07.A00(fMin);
                return;
            case 49:
                ((View) this.A00).postInvalidateOnAnimation();
                return;
            case 52:
                drawable = (Drawable) A02(this, valueAnimator);
                iA01 = AbstractC36439HSu.A03(valueAnimator);
                drawable.setLevel(iA01);
                return;
            case 53:
                Function1 function1 = (Function1) A02(this, valueAnimator);
                Object animatedValue7 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue7, "null cannot be cast to non-null type kotlin.Float");
                function1.invoke(animatedValue7);
                return;
            case 54:
                float fFloatValue = ((Number) valueAnimator.getAnimatedValue()).floatValue();
                C125895wF c125895wF2 = ((BottomSheetBehavior) this.A00).A0K;
                if (c125895wF2 != null) {
                    C125905wG c125905wG = c125895wF2.A00;
                    if (c125905wG.A01 != fFloatValue) {
                        c125905wG.A01 = fFloatValue;
                        c125895wF2.A02 = true;
                        c125895wF = c125895wF2;
                        c125895wF.invalidateSelf();
                        return;
                    }
                    return;
                }
                return;
            case 55:
                view5 = ((AbstractC41920Jrl) this.A00).A0C;
                fA043 = AbstractC36438HSt.A04(valueAnimator);
                view5.setAlpha(fA043);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                fA042 = AbstractC36438HSt.A04(valueAnimator);
                view4 = ((AbstractC41920Jrl) this.A00).A0C;
                view4.setScaleX(fA042);
                view4.setScaleY(fA042);
                return;
            case 57:
            case 58:
                int iA0115 = AnonymousClass001.A01(valueAnimator.getAnimatedValue());
                Handler handler = AbstractC41920Jrl.A0H;
                ((AbstractC41920Jrl) this.A00).A0C.setTranslationY(iA0115);
                return;
            case 59:
                ((View) this.A00).scrollTo(AnonymousClass001.A01(valueAnimator.getAnimatedValue()), 0);
                return;
            case 60:
                fA00 = AbstractC36438HSt.A04(valueAnimator);
                jsg = (JSG) this.A00;
                view3 = jsg.A01;
                view3.setAlpha(fA00);
                return;
            case 61:
                fA042 = AbstractC36438HSt.A04(valueAnimator);
                view4 = ((JSG) this.A00).A01;
                view4.setScaleX(fA042);
                view4.setScaleY(fA042);
                return;
            case 62:
                fA00 = AbstractC36438HSt.A04(valueAnimator);
                jsg = (JSG) this.A00;
                view3 = jsg.A01;
                view3.setAlpha(fA00);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C42020Jtw c42020Jtw = ((TextInputLayout) this.A00).A1E;
                float fA044 = AbstractC36438HSt.A04(valueAnimator);
                if (fA044 < 0.0f) {
                    fA044 = 0.0f;
                } else if (fA044 > 1.0f) {
                    fA044 = 1.0f;
                }
                if (fA044 != c42020Jtw.A0C) {
                    c42020Jtw.A0C = fA044;
                    C42020Jtw.A05(c42020Jtw);
                    return;
                }
                return;
            case 64:
                C24750yX.A0G(valueAnimator, 0);
                animatedValue = valueAnimator.getAnimatedValue();
                str2 = "null cannot be cast to non-null type kotlin.Float";
                if (animatedValue != null) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, ((Number) animatedValue).floatValue())) * 4.0f;
                    int i20 = (int) fMax;
                    float f31 = fMax - i20;
                    float[] fArr5 = C36974HgO.A0C;
                    Interpolator interpolator3 = C36974HgO.A0A;
                    float f32 = fArr5[i20];
                    int i21 = (i20 + 1) % 5;
                    float f33 = fArr5[i21];
                    float interpolation5 = interpolator3.getInterpolation(f31);
                    float f34 = (f32 * (1.0f - interpolation5)) + (f33 * interpolation5);
                    float[] fArr6 = C36974HgO.A0D;
                    Interpolator interpolator4 = C36974HgO.A09;
                    float f35 = fArr6[i20];
                    float f36 = fArr6[i21];
                    float interpolation6 = interpolator4.getInterpolation(f31);
                    float f37 = (f35 * (1.0f - interpolation6)) + (f36 * interpolation6);
                    float[] fArr7 = C36974HgO.A0B;
                    float f38 = fArr7[i20];
                    float f39 = fArr7[i21];
                    float interpolation7 = interpolator4.getInterpolation(f31);
                    ?? r54 = (C36974HgO) this.A00;
                    r54.A01 = ((f37 * 360.0f) + f34) - 90.0f;
                    r54.A00 = (((f38 * (1.0f - interpolation7)) + (f39 * interpolation7)) - f37) * 360.0f;
                    c125895wF = r54;
                    c125895wF.invalidateSelf();
                    return;
                }
                C24750yX.A0K(animatedValue, str2);
                throw C0RU.createAndThrow();
            case 65:
            case 66:
                view2 = (View) A02(this, valueAnimator);
                Object animatedValue8 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue8, "null cannot be cast to non-null type kotlin.Float");
                view2.setScaleX(C18N.A00(animatedValue8));
                Object animatedValue9 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue9, "null cannot be cast to non-null type kotlin.Float");
                fA04 = C18N.A00(animatedValue9);
                view2.setScaleY(fA04);
                return;
            case 67:
                C24750yX.A0G(valueAnimator, 0);
                float fA0015 = AbstractC22361AkM.A00(valueAnimator);
                r5 = (C37235Hl1) this.A00;
                List list = C37235Hl1.A0C;
                List list2 = r5.A0A;
                Iterator it = list2.iterator();
                int i22 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        List list3 = r5.A0B;
                        Iterator it2 = list3.iterator();
                        int i23 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                List list4 = r5.A09;
                                int i24 = 0;
                                for (Object obj : list4) {
                                    int i25 = i24 + 1;
                                    if (i24 >= 0) {
                                        float fA0016 = A00(obj, fA0015, i24);
                                        if (fA0016 < 0.0f) {
                                            fA0016 = 0.0f;
                                        }
                                        list4.set(i24, Float.valueOf(fA0016));
                                        i24 = i25;
                                    }
                                }
                                break;
                            } else {
                                Object next = it2.next();
                                int i26 = i23 + 1;
                                if (i23 >= 0) {
                                    float fA0017 = A00(next, fA0015, i23) * 0.03f;
                                    if (fA0017 < 0.0f) {
                                        fA0017 = 0.0f;
                                    }
                                    list3.set(i23, Float.valueOf(fA0017));
                                    i23 = i26;
                                }
                            }
                        }
                    } else {
                        Object next2 = it.next();
                        int i27 = i22 + 1;
                        if (i22 >= 0) {
                            float fA0018 = (A00(next2, fA0015, i22) * 0.39999998f) + 0.6f;
                            if (fA0018 < 0.6f) {
                                fA0018 = 0.6f;
                            }
                            list2.set(i22, Float.valueOf(fA0018));
                            i22 = i27;
                        }
                    }
                }
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
        }
    }

    @NeverInline
    public C36458HTw(Object obj, int i) {
        this.f2116$t = i;
        this.A00 = obj;
    }
}
