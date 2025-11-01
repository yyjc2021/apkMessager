package p000X;

import android.view.View;

/* loaded from: classes9.dex */
public final class LEI implements InterfaceC50439OSs {

    /* renamed from: $t */
    public final int f2694$t;

    public LEI(int i) {
        this.f2694$t = i;
    }

    @Override // p000X.InterfaceC50439OSs
    public final int B6c(View view, int i) {
        int measuredHeight;
        switch (this.f2694$t) {
            case 1:
                if (view == null) {
                    measuredHeight = 0;
                }
                return Math.min(measuredHeight, i);
            case 2:
                View view2 = view.getParent() instanceof View ? (View) view.getParent() : view;
                i -= (int) (Math.min(view2.getWidth(), view2.getHeight()) / 1.7777778f);
                break;
            default:
                return 0;
        }
        measuredHeight = view.getMeasuredHeight();
        return Math.min(measuredHeight, i);
    }
}
