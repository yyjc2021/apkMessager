package p000X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hsn */
/* loaded from: classes8.dex */
public final class C37554Hsn extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f2219$t;
    public final Object A00;
    public final Object A01;

    public C37554Hsn(Object obj, Object obj2, int i) {
        this.f2219$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x001b  */
    @Override // p000X.AbstractC89334Eq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        if (this.f2219$t != 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.A0K;
            if (linearLayoutManager != null) {
                int iA1r = linearLayoutManager.A1r();
                if (iA1r == 0) {
                    z = linearLayoutManager.A17(iA1r).getTop() == 0;
                }
                ((View) this.A01).setEnabled(z);
                return;
            }
            return;
        }
        C24750yX.A0G(recyclerView, 0);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        C24750yX.A0K(abstractC882949k, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        int iA1t = ((LinearLayoutManager) abstractC882949k).A1t();
        if (recyclerView.A0g() == 0 && iA1t == -1) {
            return;
        }
        C37526HsL c37526HsL = (C37526HsL) this.A01;
        if ((0 >= c37526HsL.A02.size() || c37526HsL.getItemViewType(0) != 1) && i2 >= 0 && JK1.A04 && iA1t < c37526HsL.A02.size() && c37526HsL.getItemViewType(iA1t) == 1) {
            JK1.A04 = false;
            Context context = ((C118825ig) this.A00).A00;
            C24750yX.A0C(context);
            JK1.A00(context);
        }
    }
}
