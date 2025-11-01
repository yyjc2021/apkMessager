package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2GK */
/* loaded from: classes2.dex */
public final class C2GK extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2GI A01;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        A0D();
        return this.A01;
    }

    public void A2O(float f) {
        this.A01.A00 = this.A02.A01(f);
    }

    public void A2P(C1GB c1gb) {
        if (c1gb != null) {
            C2GI c2gi = this.A01;
            List arrayList = c2gi.A01;
            if (arrayList == Collections.EMPTY_LIST) {
                arrayList = new ArrayList();
                c2gi.A01 = arrayList;
            }
            arrayList.add(c1gb);
        }
    }

    public void A2Q(List list) {
        if (list != null) {
            C2GI c2gi = this.A01;
            if (c2gi.A01.isEmpty()) {
                c2gi.A01 = list;
            } else {
                c2gi.A01.addAll(list);
            }
        }
    }
}
