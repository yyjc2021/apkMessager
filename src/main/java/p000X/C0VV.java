package p000X;

import android.os.Build;
import android.view.View;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* renamed from: X.0VV */
/* loaded from: classes.dex */
public final class C0VV {
    public C0VR A00;

    public static C0VV A00(WindowInsetsAnimation windowInsetsAnimation) {
        C0VV c0vv = new C0VV(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            c0vv.A00 = new C0VU(windowInsetsAnimation);
        }
        return c0vv;
    }

    public static void A01(View view, C0VN c0vn) {
        View.OnApplyWindowInsetsListener c0vq;
        int i;
        if (Build.VERSION.SDK_INT >= 30) {
            C0VU.A03(view, c0vn);
            return;
        }
        Interpolator interpolator = C0VS.A00;
        Object tag = view.getTag(R.id._name_removed__res_0x7f0b1646);
        if (c0vn == null) {
            i = R.id._name_removed__res_0x7f0b164b;
            c0vq = null;
        } else {
            c0vq = new C0VQ(view, c0vn);
            i = R.id._name_removed__res_0x7f0b164b;
        }
        view.setTag(i, c0vq);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(c0vq);
        }
    }

    public C0VV(int i, Interpolator interpolator, long j) {
        C0VR c0vs;
        if (Build.VERSION.SDK_INT >= 30) {
            c0vs = new C0VU(i, interpolator, j);
        } else {
            c0vs = new C0VS();
            c0vs.A00 = i;
            c0vs.A02 = interpolator;
            c0vs.A01 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A00 = c0vs;
    }
}
