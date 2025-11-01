package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.search.filtertab.SearchFilterBottomsheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* renamed from: X.HAu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36000HAu implements Runnable {
    public static final String __redex_internal_original_name = "SearchFilterBottomsheetFragment$updateComponent$1";
    public final /* synthetic */ SearchFilterBottomsheetFragment A00;

    public RunnableC36000HAu(SearchFilterBottomsheetFragment searchFilterBottomsheetFragment) {
        this.A00 = searchFilterBottomsheetFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchFilterBottomsheetFragment searchFilterBottomsheetFragment = this.A00;
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        LithoView lithoView = searchFilterBottomsheetFragment.A02;
        if (lithoView != null) {
            lithoView.A11(SearchFilterBottomsheetFragment.A06(searchFilterBottomsheetFragment));
        }
    }
}
