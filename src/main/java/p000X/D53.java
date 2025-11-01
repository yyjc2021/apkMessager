package p000X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class D53 {
    public int A00;
    public int A01 = -1;
    public RecyclerView A02;
    public AnonymousClass476 A03;
    public C37521HsG A04;
    public Integer A05;
    public final Context A06;

    @NeverInline
    public D53(Context context) {
        this.A06 = context;
    }

    public static int A00(RecyclerView recyclerView, C37521HsG c37521HsG, D53 d53, int i) {
        if (c37521HsG.A03) {
            View childAt = recyclerView.getChildAt(0);
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            C37521HsG c37521HsG2 = d53.A04;
            if (childAt != null && abstractC882949k != null && c37521HsG2 != null) {
                int size = c37521HsG2.A0K().size();
                int iA04 = AbstractC882949k.A04(childAt);
                return iA04 + (((i - (iA04 % size)) + size) % size);
            }
        }
        return i;
    }

    public final void A01(int i, int i2) {
        C37521HsG c37521HsG;
        RecyclerView recyclerView;
        if (this.A03 == null || (c37521HsG = this.A04) == null || (recyclerView = this.A02) == null) {
            this.A01 = i;
            this.A00 = i2;
            return;
        }
        int iA00 = A00(recyclerView, c37521HsG, this, i);
        AnonymousClass476 anonymousClass476 = this.A03;
        if (anonymousClass476 != null) {
            anonymousClass476.CuE(iA00, i2);
        }
    }

    public final void A02(Integer num, int i, int i2) {
        C37521HsG c37521HsG;
        RecyclerView recyclerView;
        AbstractC882949k abstractC882949kAvr;
        if (this.A03 == null || (c37521HsG = this.A04) == null || (recyclerView = this.A02) == null) {
            this.A01 = i;
            this.A00 = i2;
            this.A05 = num;
            return;
        }
        int iA00 = A00(recyclerView, c37521HsG, this, i);
        C4O8 c4o8A00 = AbstractC51972Sa.A00(this.A06, num, i2);
        ((C4O7) c4o8A00).A00 = iA00;
        AnonymousClass476 anonymousClass476 = this.A03;
        if (anonymousClass476 == null || (abstractC882949kAvr = anonymousClass476.Avr()) == null) {
            return;
        }
        abstractC882949kAvr.A11(c4o8A00);
    }
}
