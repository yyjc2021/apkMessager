package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* renamed from: X.Ayt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23201Ayt extends AbstractC89334Eq {
    public C41681s6 A00;
    public C57162hE A01;
    public int[] A02;

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        C24750yX.A0G(recyclerView, 0);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (abstractC882949k != null) {
            int iBinarySearch = Arrays.binarySearch(this.A02, ((LinearLayoutManager) abstractC882949k).A1s());
            if (iBinarySearch < 0) {
                iBinarySearch = (int) Math.max(0.0d, (-iBinarySearch) - 2);
            }
            C25498Bxa.A06(this.A00, this.A01, iBinarySearch);
        }
    }
}
