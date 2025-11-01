package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes7.dex */
public final class EOw extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f1703$t;

    public EOw(int i) {
        this.f1703$t = i;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        if (1 - this.f1703$t == 0) {
            C24750yX.A0G(recyclerView, 0);
            if (i != 0) {
                AbstractC22363AkO.A11(recyclerView);
                recyclerView.setDescendantFocusability(131072);
                recyclerView.requestFocus();
            }
        }
    }
}
