package p000X;

import android.content.res.Resources;
import com.facebook.widget.recyclerview.BetterRecyclerView;

/* renamed from: X.KRr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42939KRr implements Runnable {
    public static final String __redex_internal_original_name = "BasketArtPicker$initRecyclerViewItemDecoration$1";
    public final /* synthetic */ C41865Jql A00;

    public RunnableC42939KRr(C41865Jql c41865Jql) {
        this.A00 = c41865Jql;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        C41865Jql c41865Jql = this.A00;
        C4CK c4ck = c41865Jql.A03;
        if (c4ck != null) {
            c41865Jql.A0L.A1F(c4ck);
        }
        C4CK c4ck2 = c41865Jql.A04;
        if (c4ck2 != null) {
            c41865Jql.A0L.A1F(c4ck2);
        }
        BetterRecyclerView betterRecyclerView = c41865Jql.A0L;
        int dimensionPixelSize = betterRecyclerView.getResources().getDimensionPixelSize(2132344837);
        C37540HsZ c37540HsZ = new C37540HsZ(dimensionPixelSize);
        c41865Jql.A04 = c37540HsZ;
        betterRecyclerView.A1E(c37540HsZ);
        C2S7 c2s7 = new C2S7(dimensionPixelSize, dimensionPixelSize, false, 0);
        c41865Jql.A03 = c2s7;
        betterRecyclerView.A1E(c2s7);
    }
}
