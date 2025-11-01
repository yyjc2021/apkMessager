package p000X;

import com.facebook.messaging.search.filtertab.SearchFilterBottomsheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import java.util.List;

/* renamed from: X.Gpn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35305Gpn implements HNV {
    public final /* synthetic */ SearchFilterBottomsheetFragment A00;
    public final /* synthetic */ String A01;

    public C35305Gpn(SearchFilterBottomsheetFragment searchFilterBottomsheetFragment, String str) {
        this.A01 = str;
        this.A00 = searchFilterBottomsheetFragment;
    }

    @Override // p000X.HNV
    public void CSE(List list) {
        String str = this.A01;
        int length = str.length();
        if (length == 0) {
            SearchFilterBottomsheetFragment searchFilterBottomsheetFragment = this.A00;
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            List list2 = searchFilterBottomsheetFragment.A0C;
            list2.clear();
            list2.addAll(searchFilterBottomsheetFragment.A07);
        } else {
            if (length >= 3) {
                SearchFilterBottomsheetFragment searchFilterBottomsheetFragment2 = this.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                List list3 = searchFilterBottomsheetFragment2.A0C;
                list3.clear();
                list3.addAll(list);
            } else if (length > 0) {
            }
            SearchFilterBottomsheetFragment searchFilterBottomsheetFragment3 = this.A00;
            C33331bj c33331bj3 = BaseMigBottomSheetDialogFragment.A00;
            C5TV c5tv = searchFilterBottomsheetFragment3.A03;
            if (c5tv != null) {
                C5UK c5ukA01 = C5TV.A01(c5tv);
                if (c5ukA01.A0K != null) {
                    C62112rg c62112rgA0A = C18O.A0A(c5ukA01.A0Q, C18M.A00(2197));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC93734aB.A1L(c62112rgA0A, c5ukA01.A0K);
                        c62112rgA0A.A7f("query_string", str);
                        c62112rgA0A.Beo();
                    }
                }
            }
        }
        SearchFilterBottomsheetFragment searchFilterBottomsheetFragment4 = this.A00;
        searchFilterBottomsheetFragment4.A08 = true;
        C273418w.A07(searchFilterBottomsheetFragment4.A0A).A06(new RunnableC36000HAu(searchFilterBottomsheetFragment4));
    }
}
