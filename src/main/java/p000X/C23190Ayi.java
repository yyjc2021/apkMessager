package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ayi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23190Ayi extends C4CK {

    /* renamed from: $t */
    public final int f1045$t;

    public C23190Ayi(int i) {
        this.f1045$t = i;
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        switch (this.f1045$t) {
            case 0:
                C24750yX.A0G(rect, 0);
                AbstractC93764aE.A0j(1, view, recyclerView, c43651vw);
                rect.set(0, 0, RecyclerView.A04(view) == c43651vw.A00() - 1 ? 0 : C0CS.A00(AbstractC93734aB.A0B(view), 4.0f), 0);
                break;
            case 1:
                C24750yX.A0G(rect, 0);
                C18P.A1I(view, recyclerView);
                C4K7 c4k7 = recyclerView.A0H;
                if (c4k7 != null) {
                    int itemCount = c4k7.getItemCount();
                    int height = recyclerView.getHeight() / 2;
                    int iA04 = RecyclerView.A04(view);
                    if (iA04 != 0) {
                        if (iA04 == itemCount - 1) {
                            rect.set(0, 0, 0, height);
                            break;
                        }
                    } else {
                        rect.set(0, height, 0, 0);
                        break;
                    }
                }
                break;
            default:
                super.A06(rect, view, c43651vw, recyclerView);
                break;
        }
    }
}
