package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class I0E extends AbstractC42391K5t {

    /* renamed from: $t */
    public final int f2237$t;

    public I0E(int i) {
        this.f2237$t = i;
    }

    @Override // p000X.InterfaceC44231KtD
    public int B6c(View view, int i) {
        switch (this.f2237$t) {
            case 0:
                C24750yX.A0G(view, 0);
                return Math.min(view.getMeasuredHeight(), i - ((int) (AbstractC36438HSt.A0C(view.getParent() instanceof View ? AbstractC36438HSt.A0S(view) : view) / 1.7777778f)));
            case 1:
                C24750yX.A0G(view, 0);
                View viewA0S = view.getParent() instanceof View ? AbstractC36438HSt.A0S(view) : view;
                int width = viewA0S.getWidth();
                int height = viewA0S.getHeight();
                if (width > height) {
                    width = height;
                }
                int i2 = i - ((int) (width / 1.7777778f));
                int measuredHeight = view.getMeasuredHeight();
                return measuredHeight > i2 ? i2 : measuredHeight;
            default:
                return 0;
        }
    }
}
