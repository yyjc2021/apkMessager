package p000X;

import com.google.common.collect.ImmutableCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2XC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2XC extends AbstractC63222tY {
    public List A00;

    public C2XC(ImmutableCollection futures, boolean allMustSucceed) {
        super(futures, allMustSucceed, true);
        List listEmptyList = futures.isEmpty() ? Collections.emptyList() : AbstractC29301Ir.A00(futures.size());
        for (int i = 0; i < futures.size(); i++) {
            listEmptyList.add(null);
        }
        this.A00 = listEmptyList;
        A03();
    }

    @Override // p000X.AbstractC63222tY
    public final void A04() {
        List<C5L1> list = this.A00;
        if (list != null) {
            ArrayList arrayListA00 = AbstractC29301Ir.A00(list.size());
            for (C5L1 c5l1 : list) {
                arrayListA00.add(c5l1 != null ? c5l1.A00 : null);
            }
            set(Collections.unmodifiableList(arrayListA00));
        }
    }

    @Override // p000X.AbstractC63222tY
    public void A05(Integer reason) {
        super.A00 = null;
        this.A00 = null;
    }
}
