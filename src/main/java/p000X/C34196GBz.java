package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.messaging.search.filtertab.SearchFilterBottomsheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.GBz */
/* loaded from: classes7.dex */
public final class C34196GBz {
    public final /* synthetic */ SearchFilterBottomsheetFragment A00;

    public C34196GBz(SearchFilterBottomsheetFragment searchFilterBottomsheetFragment) {
        this.A00 = searchFilterBottomsheetFragment;
    }

    public void A00(int i, boolean z) {
        SearchFilterBottomsheetFragment searchFilterBottomsheetFragment = this.A00;
        searchFilterBottomsheetFragment.A0z();
        if (i >= 0) {
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            List list = searchFilterBottomsheetFragment.A0C;
            if (i < list.size()) {
                if (((C23944BRv) list.get(i)).A00) {
                    return;
                }
                ((C23944BRv) list.get(i)).A00 = true;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (i2 != i) {
                        ((C23944BRv) list.get(i2)).A00 = false;
                    }
                }
                C34323GIe c34323GIe = searchFilterBottomsheetFragment.A05;
                if (c34323GIe != null) {
                    Integer num = c34323GIe.A00;
                    C5TV c5tv = searchFilterBottomsheetFragment.A03;
                    if (c5tv != null) {
                        String str = ((C23944BRv) list.get(i)).A02;
                        C5UK c5ukA01 = C5TV.A01(c5tv);
                        if (c5ukA01.A0K != null) {
                            C62112rg c62112rgA0A = C18O.A0A(c5ukA01.A0Q, C18M.A00(2198));
                            EnumC32519FNv enumC32519FNvA02 = C5UK.A02(num);
                            if (c62112rgA0A.isSampled() && enumC32519FNvA02 != null) {
                                AbstractC93734aB.A1L(c62112rgA0A, c5ukA01.A0K);
                                c62112rgA0A.A5q(enumC32519FNvA02, AbstractC93724aA.A00(1621));
                                c62112rgA0A.A7f("response_submitted", str);
                                c62112rgA0A.Beo();
                            }
                        }
                    }
                }
                HNU hnu = searchFilterBottomsheetFragment.A04;
                if (hnu != null) {
                    C23944BRv c23944BRv = (C23944BRv) list.get(i);
                    if (z) {
                        i = -1;
                    }
                    hnu.CSF(c23944BRv, i);
                    return;
                }
                return;
            }
        }
        C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
        List list2 = searchFilterBottomsheetFragment.A0C;
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((C23944BRv) list2.get(i3)).A00 = false;
        }
        HNU hnu2 = searchFilterBottomsheetFragment.A04;
        if (hnu2 != null) {
            hnu2.CSF(null, -1);
        }
    }

    public void A01(boolean z) {
        InputMethodManager inputMethodManager;
        View viewFindViewById;
        View viewFindViewById2;
        SearchFilterBottomsheetFragment searchFilterBottomsheetFragment = this.A00;
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        if (!z) {
            View view = searchFilterBottomsheetFragment.mView;
            if (view == null || searchFilterBottomsheetFragment.getContext() == null) {
                return;
            }
            Context context = searchFilterBottomsheetFragment.getContext();
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                AbstractC22359AkK.A1A(view, inputMethodManager);
            }
            view.requestFocus();
            return;
        }
        View view2 = searchFilterBottomsheetFragment.A01;
        if (view2 != null && (viewFindViewById2 = view2.findViewById(R.id._name_removed__res_0x7f0b0e61)) != null) {
            viewFindViewById2.getLayoutParams().height = (int) (AbstractC22950AuN.A00(searchFilterBottomsheetFragment.requireContext()) * 0.875f);
        }
        View view3 = searchFilterBottomsheetFragment.A01;
        if (view3 != null && (viewFindViewById = view3.findViewById(R.id._name_removed__res_0x7f0b058b)) != null) {
            Context contextRequireContext = searchFilterBottomsheetFragment.requireContext();
            boolean zA00 = AbstractC879047q.A00(contextRequireContext);
            Resources resources = contextRequireContext.getResources();
            viewFindViewById.setPadding(0, resources.getDimensionPixelSize(zA00 ? C01882._name_removed__res_0x7f19001f : 2132344832) + resources.getDimensionPixelSize(2132344837) + resources.getDimensionPixelSize(2132344832), 0, 0);
        }
        searchFilterBottomsheetFragment.A08 = true;
        C273418w.A07(searchFilterBottomsheetFragment.A0A).A06(new RunnableC36000HAu(searchFilterBottomsheetFragment));
    }
}
