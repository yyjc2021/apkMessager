package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Auc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22965Auc extends AbstractC89334Eq {
    public static final ViewGroup.MarginLayoutParams A01;
    public C22968Auf A00;

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.setMargins(0, 0, 0, 0);
        A01 = marginLayoutParams;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        View viewA17;
        int height;
        int top;
        int i3;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.A0K;
        int iA1r = linearLayoutManager.A1r();
        if (iA1r == -1 || (viewA17 = linearLayoutManager.A17(iA1r)) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = viewA17.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) viewA17.getLayoutParams() : A01;
        if (linearLayoutManager.A01 == 0) {
            height = viewA17.getWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            if (((AbstractC882949k) linearLayoutManager).A07.getLayoutDirection() == 0) {
                top = viewA17.getLeft();
                i3 = marginLayoutParams.leftMargin;
            } else {
                top = height - viewA17.getRight();
                i3 = marginLayoutParams.rightMargin;
            }
        } else {
            height = marginLayoutParams.bottomMargin + viewA17.getHeight() + marginLayoutParams.topMargin;
            top = viewA17.getTop();
            i3 = marginLayoutParams.topMargin;
        }
        int i4 = -(top - i3);
        float f = height == 0 ? 0.0f : i4 / height;
        C22968Auf c22968Auf = this.A00;
        C36443HSz c36443HSz = new C36443HSz();
        C118825ig c118825ig = c22968Auf.A00;
        c36443HSz.A02(c118825ig);
        c36443HSz.A03(Integer.valueOf(iA1r));
        c36443HSz.A04(AbstractC36841HeB.A00(f), 2);
        c36443HSz.A04(Integer.valueOf(i4), 3);
        AbstractC36766Hcw.A01(c22968Auf.A01, c118825ig, c36443HSz.A01(), c22968Auf.A02);
    }
}
