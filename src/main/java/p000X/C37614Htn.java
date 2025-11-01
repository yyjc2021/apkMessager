package p000X;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* renamed from: X.Htn */
/* loaded from: classes8.dex */
public final class C37614Htn extends S8o {
    public InterfaceC44413KwH A00;
    public static final TimeInterpolator A04 = new DecelerateInterpolator();
    public static final TimeInterpolator A03 = new AccelerateInterpolator();
    public static final InterfaceC44413KwH A02 = new C37612Htl();
    public static final InterfaceC44413KwH A01 = new C37613Htm();

    public C37614Htn() {
        InterfaceC44413KwH interfaceC44413KwH = A01;
        this.A00 = interfaceC44413KwH;
        this.A00 = interfaceC44413KwH;
        S8w s8w = new S8w();
        s8w.A00 = 80;
        A0e(s8w);
    }

    public static ObjectAnimator A00(TimeInterpolator timeInterpolator, View view, AbstractC59561TsQ abstractC59561TsQ, TN1 tn1, float f, float f2, float f3, float f4, int i, int i2) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        View view2 = tn1.A00;
        if (((int[]) view2.getTag(R.id._name_removed__res_0x7f0b1784)) != null) {
            f = (r1[0] - i) + translationX;
            f2 = (r1[1] - i2) + translationY;
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
        if (f == f3 && f2 == f4) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f2, f4));
        C37015HhA c37015HhA = new C37015HhA();
        c37015HhA.A02 = view;
        c37015HhA.A03 = view2;
        c37015HhA.A00 = translationX;
        c37015HhA.A01 = translationY;
        int[] iArr = (int[]) view2.getTag(R.id._name_removed__res_0x7f0b1784);
        c37015HhA.A04 = iArr;
        if (iArr != null) {
            view2.setTag(R.id._name_removed__res_0x7f0b1784, null);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC59561TsQ.A0c(c37015HhA);
        objectAnimatorOfPropertyValuesHolder.addListener(c37015HhA);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // p000X.AbstractC59561TsQ
    public void A0f(TN1 tn1) {
        S8o.A02(tn1);
        View view = tn1.A00;
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        view.getLocationOnScreen(iArrA1Z);
        tn1.A02.put("android:slide:screenPosition", iArrA1Z);
    }

    @Override // p000X.AbstractC59561TsQ
    public void A0h(TN1 tn1) {
        S8o.A02(tn1);
        View view = tn1.A00;
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        view.getLocationOnScreen(iArrA1Z);
        tn1.A02.put("android:slide:screenPosition", iArrA1Z);
    }

    @Override // p000X.AbstractC59561TsQ
    public boolean A0j() {
        return true;
    }

    @Override // p000X.S8o
    public ObjectAnimator A0m(View view, ViewGroup viewGroup, TN1 tn1, TN1 tn12) {
        int[] iArr = (int[]) tn12.A02.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return A00(A04, view, this, tn12, this.A00.AqN(view, viewGroup), this.A00.AqO(view, viewGroup), translationX, translationY, iArr[0], iArr[1]);
    }

    @Override // p000X.S8o
    public ObjectAnimator A0n(View view, ViewGroup viewGroup, TN1 tn1, TN1 tn12) {
        int[] iArr = (int[]) tn1.A02.get("android:slide:screenPosition");
        return A00(A03, view, this, tn1, view.getTranslationX(), view.getTranslationY(), this.A00.AqN(view, viewGroup), this.A00.AqO(view, viewGroup), iArr[0], iArr[1]);
    }
}
