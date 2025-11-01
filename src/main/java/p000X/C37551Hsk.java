package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hsk */
/* loaded from: classes8.dex */
public final class C37551Hsk extends AbstractC89334Eq {
    public int A00;
    public Function0 A01;

    public C37551Hsk(int i) {
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Function0 function0;
        C24750yX.A0G(recyclerView, 0);
        if (i2 > 0) {
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            if (!(abstractC882949k instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k) == null) {
                return;
            }
            if (linearLayoutManager.A0V() + linearLayoutManager.A1r() < linearLayoutManager.A0W() - this.A00 || (function0 = this.A01) == null) {
                return;
            }
            function0.invoke();
        }
    }
}
