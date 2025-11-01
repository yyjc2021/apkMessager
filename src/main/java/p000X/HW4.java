package p000X;

import android.animation.Animator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.orca.R;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class HW4 implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f2143$t;
    public final int A00;
    public final Object A01;

    public HW4(int i, int i2, Object obj) {
        this.f2143$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f2143$t == 0) {
            C136426aV c136426aV = (C136426aV) this.A01;
            C29T c29t = C136426aV.A0a;
            View view = c136426aV.A08;
            if (view != null) {
                view.setTranslationY(0.0f);
                AbstractC186008pI.A00(view);
            }
            Iterator it = c136426aV.A0X.iterator();
            while (it.hasNext()) {
                ((InterfaceC44573Kyt) it.next()).Bob();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f2143$t != 0) {
            ((C2JG) this.A01).A05(new C22397Akx(this.A00, 12));
            return;
        }
        C136426aV c136426aV = (C136426aV) this.A01;
        C29T c29t = C136426aV.A0a;
        Iterator it = c136426aV.A0X.iterator();
        while (it.hasNext()) {
            ((InterfaceC44573Kyt) it.next()).Bob();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c4 A[LOOP:1: B:42:0x00be->B:44:0x00c4, LOOP_END] */
    @Override // android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAnimationStart(Animator animator) {
        View view;
        Iterator it;
        ViewParent parent;
        ViewGroup viewGroup;
        if (this.f2143$t == 0) {
            C136426aV c136426aV = (C136426aV) this.A01;
            c136426aV.A0L = true;
            View view2 = c136426aV.mView;
            AbstractC11930Wj abstractC11930Wj = c136426aV.mHost;
            C24750yX.A0B(abstractC11930Wj);
            Object objA04 = abstractC11930Wj.A04();
            if (!(objA04 instanceof Activity)) {
                if (objA04 instanceof ViewGroup) {
                }
                int i = this.A00;
                view = c136426aV.A08;
                if (view != null) {
                    view.setTranslationY(i);
                    AbstractC186008pI.A00(view);
                }
                AbstractC36438HSt.A1A(c136426aV.A06);
                it = c136426aV.A0X.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
            objA04 = ECF.A0B((Activity) objA04);
            C24750yX.A0F(objA04);
            ViewGroup viewGroup2 = (ViewGroup) objA04;
            ViewGroup parent2 = viewGroup2;
            while (true) {
                if (parent2 != null && parent2.getParent() != null) {
                    if ((parent2 instanceof ViewGroup) && (parent2 instanceof ViewGroup) && (viewGroup = parent2) != null && viewGroup.getId() == R.id._name_removed__res_0x7f0b067d) {
                        ViewParent parent3 = parent2.getParent();
                        C24750yX.A0K(parent3, "null cannot be cast to non-null type android.view.ViewGroup");
                        viewGroup2 = (ViewGroup) parent3;
                        break;
                    }
                    parent2 = parent2.getParent();
                } else {
                    break;
                }
            }
            if (viewGroup2 != null && view2 != null && viewGroup2 != (parent = view2.getParent())) {
                if (parent != null) {
                    ((ViewGroup) parent).removeView(view2);
                }
                viewGroup2.addView(view2);
                View view3 = c136426aV.A06;
                int i2 = 0;
                if (view3 != null) {
                    view3.setPadding(0, 0, 0, 0);
                }
                ViewGroup.LayoutParams layoutParamsA0U = AbstractC36438HSt.A0U(c136426aV.A08);
                C24750yX.A0K(layoutParamsA0U, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParamsA0U;
                boolean zA1P = AnonymousClass001.A1P(AbstractC22358AkJ.A04(c136426aV.requireContext()), 2);
                if (c136426aV.A1W()) {
                    marginLayoutParams.rightMargin = 0;
                    if (c136426aV.A1X().A05 != EnumC32436FKd.A02 && !zA1P) {
                        i2 = c136426aV.A00;
                    }
                } else {
                    marginLayoutParams.rightMargin = zA1P ? c136426aV.A01 : 0;
                    if (!zA1P) {
                        i2 = c136426aV.A02;
                    }
                }
                marginLayoutParams.topMargin = i2;
                View view4 = c136426aV.A08;
                if (view4 != null) {
                    view4.setLayoutParams(marginLayoutParams);
                }
            }
            int i3 = this.A00;
            view = c136426aV.A08;
            if (view != null) {
            }
            AbstractC36438HSt.A1A(c136426aV.A06);
            it = c136426aV.A0X.iterator();
            while (it.hasNext()) {
            }
        }
    }
}
