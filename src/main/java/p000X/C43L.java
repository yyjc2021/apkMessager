package p000X;

import android.os.Bundle;
import com.facebook.common.util.TriState;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.43L, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C43L implements C4ZB {
    public final /* synthetic */ C43K A00;

    public C43L(C43K c43k) {
        this.A00 = c43k;
    }

    @Override // p000X.C4ZB
    public Iterable B3O() {
        C43P c43p = new C43P(RegularImmutableSet.A05, C0RG.A01);
        return ImmutableList.m411of((Object) new C43S(TriState.UNSET, (InterfaceC93664a3) this.A00.A02.get(), c43p, null, "gk"));
    }

    @Override // p000X.C4ZB
    public void CIa(Map map) {
        List listEmptyList;
        Bundle bundle = (Bundle) map.get("gk");
        if (bundle != null) {
            C43K c43k = this.A00;
            synchronized (c43k) {
                listEmptyList = c43k.A00;
                if (listEmptyList == null) {
                    Set set = c43k.A04;
                    listEmptyList = set.isEmpty() ? Collections.emptyList() : new ArrayList(set);
                    c43k.A00 = listEmptyList;
                }
            }
            if (listEmptyList.isEmpty()) {
                return;
            }
            int size = listEmptyList.size();
            for (int i = 0; i < size; i++) {
                ((HOH) listEmptyList.get(i)).C7T(bundle);
            }
            C1GO c1go = c43k.A01;
            C1GO.A02(c1go);
            long j = c1go.A0W;
            C48c c48cEdit = c43k.A03.edit();
            c48cEdit.CkB(AbstractC870243a.A01, j);
            c48cEdit.commit();
        }
    }
}
