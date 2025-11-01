package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.KRu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42942KRu implements Runnable {
    public static final String __redex_internal_original_name = "CircularArtPickerSnapController$2";
    public final /* synthetic */ C42022Jty A00;

    public RunnableC42942KRu(C42022Jty c42022Jty) {
        this.A00 = c42022Jty;
    }

    @Override // java.lang.Runnable
    public void run() {
        C42022Jty c42022Jty = this.A00;
        RecyclerView recyclerView = c42022Jty.A06;
        recyclerView.setVisibility(0);
        float fA01 = AbstractC36435HSq.A01(recyclerView.getChildCount() - 1);
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            double d = fA01;
            int iFloor = ((int) Math.floor(d)) - i;
            int iA07 = AbstractC36435HSq.A07(d) + i;
            View childAt = recyclerView.getChildAt(iFloor);
            View childAt2 = recyclerView.getChildAt(iA07);
            JYI jyi = c42022Jty.A0C.A0H;
            float fA02 = (jyi != null ? jyi.A00 : null) == EnumC39797Iv4.A04 ? C42022Jty.A02(childAt, c42022Jty) : iFloor == iA07 ? c42022Jty.A00 + 1.0f : 1.0f;
            if (childAt != null) {
                childAt.setScaleX(0.0f);
                childAt.setScaleY(0.0f);
            }
            if (childAt2 != null) {
                childAt2.setScaleX(0.0f);
                childAt2.setScaleY(0.0f);
            }
            if (childAt != null || childAt2 != null) {
                recyclerView.postDelayed(new RunnableC43095KXr(childAt, childAt2, this, fA02), i * 40);
            }
        }
    }
}
