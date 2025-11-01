package p000X;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.facebook.orca.R;

/* renamed from: X.9yr */
/* loaded from: classes5.dex */
public abstract class AbstractC209969yr {
    public static final void A00(View view) {
        C24750yX.A0G(view, 0);
        Object tag = view.getTag(R.id._name_removed__res_0x7f0b011c);
        if (((tag instanceof Integer) && R.id._name_removed__res_0x7f0b0118 == AnonymousClass001.A01(tag)) || view.getVisibility() == 8) {
            return;
        }
        view.animate().cancel();
        view.setTag(R.id._name_removed__res_0x7f0b011c, Integer.valueOf(R.id._name_removed__res_0x7f0b0118));
        AbstractC165627oS.A0I(view).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration(300L).withEndAction(new AQ6(view)).setListener(new HUM(view, 12)).start();
    }

    public static final void A01(View view) {
        C24750yX.A0G(view, 0);
        Object tag = view.getTag(R.id._name_removed__res_0x7f0b011c);
        if ((tag instanceof Integer) && R.id._name_removed__res_0x7f0b011b == AnonymousClass001.A01(tag)) {
            return;
        }
        if (view.getVisibility() != 0 || view.getAlpha() <= 0.9f) {
            view.animate().cancel();
            view.setVisibility(0);
            view.setAlpha(0.0f);
            view.setTag(R.id._name_removed__res_0x7f0b011c, Integer.valueOf(R.id._name_removed__res_0x7f0b011b));
            view.animate().alpha(1.0f).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration(300L).withEndAction(new AQ7(view)).setListener(new HUM(view, 12)).start();
        }
    }
}
