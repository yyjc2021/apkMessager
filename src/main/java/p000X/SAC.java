package p000X;

import android.view.View;
import android.view.WindowManager;
import androidx.core.view.inputmethod.EditorInfoCompat;

/* loaded from: classes11.dex */
public final class SAC extends AbstractC57339Sle {
    public int A00;
    public int A01;
    public final View.OnLayoutChangeListener A02;

    public SAC() {
        boolean zA1X = C18N.A1X(C1CO.A08(), 36315146783565359L);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 776, -3);
        if (!zA1X) {
            layoutParams.flags |= EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING;
        }
        layoutParams.layoutInDisplayCutoutMode = 1;
        layoutParams.gravity = 51;
        super.A02 = layoutParams;
        super.A00 = AnonymousClass001.A09();
        setTouchable(true);
        setFocusable(false);
        this.A02 = new K0K(this, 1);
    }

    public static void A00(SAC sac) {
        C56628SMg c56628SMg = (C56628SMg) ((AbstractC57339Sle) sac).A01;
        sac.setX(sac.A00);
        sac.setY(sac.A01 - (c56628SMg.getHeight() / 2));
        WindowManager.LayoutParams layoutParams = sac.getLayoutParams();
        int i = layoutParams.gravity & (-8);
        layoutParams.gravity = i;
        layoutParams.gravity = (c56628SMg.A09 == C0RG.A01 ? 3 : 5) | i;
        sac.setLayoutParams(layoutParams);
    }
}
