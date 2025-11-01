package p000X;

import android.animation.Animator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollActionBehavior;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollIndicator;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.Nbi */
/* loaded from: classes9.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC48831Nbi implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: $t */
    public final int f2841$t;
    public final Object A00;

    public ViewTreeObserverOnGlobalLayoutListenerC48831Nbi(Object obj, int i) {
        this.f2841$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        String str;
        String str2;
        boolean zA04;
        boolean zA1W;
        FrameLayout.LayoutParams layoutParams;
        int iIntValue;
        int iIntValue2;
        ViewTreeObserver viewTreeObserver;
        switch (this.f2841$t) {
            case 0:
                LJS ljs = (LJS) this.A00;
                if (ljs.A0H) {
                    int i = ljs.A02;
                    Animator.AnimatorListener animatorListener = ljs.A04;
                    ljs.clearAnimation();
                    ljs.setScaleX(1.5f);
                    ljs.setScaleY(1.5f);
                    ljs.animate().setDuration(i).setInterpolator(ljs.A08).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setListener(animatorListener);
                } else {
                    boolean zEquals = ljs.A0E.equals(C0RG.A00);
                    int height = ljs.getHeight();
                    if (zEquals) {
                        height = -height;
                    }
                    ljs.setTranslationY(height);
                    ljs.A03(ljs.A04, ljs.A02);
                }
                LJS.A00(ljs);
                ljs.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                return;
            case 1:
                C46829MRu c46829MRu = (C46829MRu) this.A00;
                Rect rect = new Rect();
                c46829MRu.A01.getWindowVisibleDisplayFrame(rect);
                int i2 = rect.bottom - rect.top;
                if (i2 != c46829MRu.A00) {
                    View view = c46829MRu.A01;
                    int height2 = view.getRootView().getHeight();
                    int i3 = height2 - i2;
                    if (i3 > height2 / 4) {
                        layoutParams = c46829MRu.A02;
                        height2 -= i3;
                    } else {
                        layoutParams = c46829MRu.A02;
                    }
                    ((ViewGroup.LayoutParams) layoutParams).height = height2;
                    view.requestLayout();
                    c46829MRu.A00 = i2;
                    return;
                }
                return;
            case 2:
                LT7 lt7 = (LT7) this.A00;
                LithoView lithoView = lt7.A03;
                if (lithoView == null || (zA1W = AbstractC165627oS.A1W(lithoView.getHeight(), lt7.A00)) == lt7.A09) {
                    return;
                }
                lt7.A09 = zA1W;
                LT7.A01(lt7);
                return;
            case 3:
                OverScrollActionBehavior overScrollActionBehavior = (OverScrollActionBehavior) this.A00;
                float height3 = overScrollActionBehavior.A0D != null ? r0.getHeight() : 0.0f;
                overScrollActionBehavior.A04 = height3;
                OverScrollIndicator overScrollIndicator = overScrollActionBehavior.A0H;
                if (overScrollIndicator == null || height3 <= 0.0f) {
                    return;
                }
                if (overScrollActionBehavior.A05 > 0.0f) {
                    OverScrollActionBehavior.A03(null, null, overScrollActionBehavior);
                    return;
                } else {
                    if (overScrollIndicator.getY() != overScrollActionBehavior.A04) {
                        overScrollActionBehavior.A06();
                        return;
                    }
                    return;
                }
            case 4:
                LT0 lt0 = (LT0) this.A00;
                lt0.requireView().getViewTreeObserver().removeOnGlobalLayoutListener(lt0.A00);
                lt0.A00 = null;
                NM5 nm5 = lt0.A04;
                if (nm5 != null) {
                    NM5.A02(nm5, null, null);
                    return;
                }
                return;
            case 5:
                QuickPromotionDefinition.TemplateType templateType = QuickPromotionDefinition.TemplateType.A0S;
                C46423Lzt c46423Lzt = (C46423Lzt) this.A00;
                CallerContext callerContext = C46423Lzt.A0J;
                QuickPromotionDefinition.Creative creative = c46423Lzt.A02;
                if (creative == null) {
                    str = "creative";
                } else {
                    if (templateType != creative.template) {
                        return;
                    }
                    str = "creative";
                    QuickPromotionDefinition.Action action = creative.secondaryAction;
                    if (action != null && (str2 = action.title) != null && str2.length() != 0) {
                        ImmutableMap<String, String> immutableMap = creative.templateParameters;
                        if (immutableMap == null || !immutableMap.containsKey("fig_button_layout")) {
                            zA04 = C46423Lzt.A04(c46423Lzt);
                        } else {
                            QuickPromotionDefinition.Creative creative2 = c46423Lzt.A02;
                            if (creative2 != null) {
                                Object obj = creative2.templateParameters.get("fig_button_layout");
                                if ("AUTOMATIC".equals(obj) && C46423Lzt.A04(c46423Lzt)) {
                                    C46423Lzt.A01(c46423Lzt);
                                }
                                zA04 = "VERTICAL_STACK".equals(obj);
                            }
                        }
                        if (zA04) {
                            C46423Lzt.A01(c46423Lzt);
                            return;
                        }
                        return;
                    }
                    LinearLayout linearLayout = c46423Lzt.A00;
                    str = "buttonLayout";
                    if (linearLayout != null) {
                        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                        C24750yX.A0K(layoutParams2, AbstractC165597oP.A00(9));
                        layoutParams2.width = -1;
                        LinearLayout linearLayout2 = c46423Lzt.A00;
                        if (linearLayout2 != null) {
                            linearLayout2.setLayoutParams(layoutParams2);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                LT8 lt8 = (LT8) this.A00;
                ViewGroup viewGroup = lt8.A01;
                if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                View view2 = (View) lt8.A0L;
                ViewGroup viewGroup2 = lt8.A01;
                Integer numValueOf = viewGroup2 != null ? Integer.valueOf(viewGroup2.getWidth()) : null;
                ViewGroup viewGroup3 = lt8.A01;
                Integer numValueOf2 = viewGroup3 != null ? Integer.valueOf(viewGroup3.getHeight()) : null;
                if (numValueOf == null || numValueOf2 == null || (iIntValue = numValueOf.intValue()) <= 0 || (iIntValue2 = numValueOf2.intValue()) <= 0 || view2 == null) {
                    return;
                }
                float f = iIntValue;
                float f2 = iIntValue2;
                float f3 = f / f2;
                float f4 = iIntValue > iIntValue2 ? 1.7777778f : 0.5625f;
                if (f3 > f4) {
                    float f5 = f - (f / (f3 / f4));
                    numValueOf = Integer.valueOf((int) (f - f5));
                    view2.setTranslationX(f5 * 0.5f);
                } else if (f3 < f4) {
                    float f6 = f2 - (f2 / (f4 / f3));
                    numValueOf2 = Integer.valueOf((int) (f2 - f6));
                    view2.setTranslationY(f6 * 0.5f);
                }
                ViewGroup viewGroup4 = lt8.A01;
                if (viewGroup4 != null) {
                    viewGroup4.addView(view2, 0, new RelativeLayout.LayoutParams(numValueOf.intValue(), numValueOf2.intValue()));
                    return;
                }
                return;
        }
    }
}
