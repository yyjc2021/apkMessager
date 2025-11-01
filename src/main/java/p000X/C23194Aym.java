package p000X;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Aym */
/* loaded from: classes6.dex */
public final class C23194Aym extends C4CK {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C195799La A01;

    public C23194Aym(C2JG c2jg, C195799La c195799La) {
        this.A00 = c2jg;
        this.A01 = c195799La;
    }

    @Override // p000X.C4CK
    public void A04(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        int i;
        AbstractC93764aE.A13(canvas, recyclerView, c43651vw);
        int childCount = recyclerView.getChildCount();
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            if (abstractC882949k != null && abstractC882949k.A08.A01(childAt) && abstractC882949k.A09.A01(childAt)) {
                i2++;
                i = 0;
            } else {
                i = 8;
            }
            childAt.setVisibility(i);
        }
        C2JG c2jg = this.A00;
        if (i2 != AbstractC165627oS.A08(c2jg)) {
            AbstractC22353AkE.A1N(c2jg, i2);
            C195799La c195799La = this.A01;
            c195799La.A04.A01(AbstractC12100Xa.A0p(c195799La.A03.A0K, i2));
        }
        recyclerView.post(new RunnableC28612Ddn(this.A01));
    }
}
