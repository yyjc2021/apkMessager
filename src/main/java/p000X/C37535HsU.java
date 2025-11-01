package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* renamed from: X.HsU */
/* loaded from: classes8.dex */
public final class C37535HsU extends C4CK {
    public int A00;
    public int A01;
    public int A02;

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        int i;
        boolean zA1a = AbstractC22361AkM.A1a(rect, view, recyclerView);
        int iA04 = RecyclerView.A04(view);
        int i2 = this.A01;
        int i3 = this.A00;
        if (i2 == -1) {
            i = 0;
        } else {
            i = i3 / 2;
            i3 = (i3 % 2) + i;
        }
        if (iA04 == 0) {
            i = 0;
        } else if (iA04 == this.A02 - (zA1a ? 1 : 0)) {
            i3 = 0;
        }
        if (recyclerView.getLayoutDirection() != zA1a) {
            int i4 = i;
            i = i3;
            i3 = i4;
        }
        rect.set(i3, 0, i, 0);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C37535HsU)) {
            return false;
        }
        C37535HsU c37535HsU = (C37535HsU) obj;
        return this.A01 == c37535HsU.A01 && this.A00 == c37535HsU.A00 && this.A02 == c37535HsU.A02;
    }

    public int hashCode() {
        return Arrays.hashCode(C18O.A1a(Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A02));
    }
}
