package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class EGG extends HU3 {

    /* renamed from: $t */
    public final int f1652$t;
    public final Object A00;

    @NeverInline
    public EGG(Object obj, int i) {
        this.f1652$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
        if (2 - this.f1652$t == 0) {
            View view = (View) this.A00;
            view.setRotation(0.0f);
            view.requestLayout();
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        if (3 - this.f1652$t == 0) {
            double d = c113475Ty.A01;
            if (d != 0.0d) {
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) this.A00;
                View view = montageViewerFragment.mView;
                if (view != null && d == view.getHeight()) {
                    view.setAlpha(0.0f);
                }
                Fragment fragmentA09 = MontageViewerFragment.A09(montageViewerFragment);
                if (fragmentA09 != null && (fragmentA09 instanceof EW9)) {
                    EW9 ew9 = (EW9) fragmentA09;
                    ((C34194GBx) C273418w.A0D(ew9.A0U)).A01(ew9.A0H, EW9.A01(ew9), "swipe_down");
                }
                montageViewerFragment.A10();
            }
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVX(C113475Ty c113475Ty) {
        if (2 - this.f1652$t == 0) {
            ((View) this.A00).requestLayout();
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        switch (this.f1652$t) {
            case 0:
            case 1:
                C27768D3d c27768D3d = (C27768D3d) this.A00;
                C26757Cj4 c26757Cj4 = c27768D3d.A01;
                c26757Cj4.A00.A03(C27768D3d.A00(c27768D3d));
                break;
            case 2:
                C24750yX.A0G(c113475Ty, 0);
                double d = c113475Ty.A09.A00;
                View view = (View) this.A00;
                view.setRotation((float) d);
                view.requestLayout();
                break;
            case 4:
                ((View) this.A00).invalidate();
                break;
        }
    }
}
