package p000X;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.SLu */
/* loaded from: classes11.dex */
public final class C56619SLu extends S15 {
    public View.OnLayoutChangeListener A00;
    public boolean A01;
    public final View A02;

    public C56619SLu(View view, WindowManager windowManager) {
        FrameLayout frameLayout = new FrameLayout(view.getContext());
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 776, -3);
        layoutParams.gravity = 51;
        layoutParams.layoutInDisplayCutoutMode = 1;
        super.A00 = frameLayout;
        super.A02 = null;
        super.A01 = windowManager;
        this.A03 = true;
        frameLayout.setLayoutParams(layoutParams);
        A08(true);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = view;
        this.A01 = true;
        View view2 = super.A00;
        C24750yX.A0K(view2, AbstractC93724aA.A00(428));
        ((ViewGroup) view2).addView(view);
        if (Build.VERSION.SDK_INT < 29 || !this.A01) {
            return;
        }
        this.A01 = false;
        TXv tXv = new TXv();
        View.OnLayoutChangeListener onLayoutChangeListener = this.A00;
        if (onLayoutChangeListener != null) {
            super.A00.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        this.A00 = tXv;
        View view3 = super.A00;
        view3.addOnLayoutChangeListener(tXv);
        view3.requestLayout();
    }
}
