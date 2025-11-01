package p000X;

import com.facebook.messaging.search.filtertab.SearchFilterBottomsheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.Gpm */
/* loaded from: classes7.dex */
public final class C35304Gpm implements HNV {
    public final /* synthetic */ SearchFilterBottomsheetFragment A00;

    public C35304Gpm(SearchFilterBottomsheetFragment searchFilterBottomsheetFragment) {
        this.A00 = searchFilterBottomsheetFragment;
    }

    @Override // p000X.HNV
    public void CSE(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C23944BRv c23944BRv = (C23944BRv) it.next();
            SearchFilterBottomsheetFragment searchFilterBottomsheetFragment = this.A00;
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            Set set = searchFilterBottomsheetFragment.A0D;
            String str = c23944BRv.A01;
            if (!set.contains(str)) {
                set.add(str);
                searchFilterBottomsheetFragment.A0C.add(c23944BRv);
            }
        }
        SearchFilterBottomsheetFragment searchFilterBottomsheetFragment2 = this.A00;
        C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
        int i = searchFilterBottomsheetFragment2.A00;
        if (i >= 0) {
            List list2 = searchFilterBottomsheetFragment2.A0C;
            if (i < list2.size()) {
                ((C23944BRv) list2.get(searchFilterBottomsheetFragment2.A00)).A00 = true;
            }
        }
        searchFilterBottomsheetFragment2.A07 = AbstractC12100Xa.A0m(searchFilterBottomsheetFragment2.A0C);
        searchFilterBottomsheetFragment2.A08 = false;
        C273418w.A07(searchFilterBottomsheetFragment2.A0A).A06(new RunnableC36000HAu(searchFilterBottomsheetFragment2));
    }
}
