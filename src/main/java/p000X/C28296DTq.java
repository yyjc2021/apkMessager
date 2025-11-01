package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.DTq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28296DTq implements OU2 {
    public int A00;
    public boolean A01;

    @Override // p000X.OU2
    public List Ciz(List list) {
        List listA0u;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (this.A01) {
            arrayListA0t.add(list.get(0));
            int size = list.size();
            int i = this.A00;
            if (size > i) {
                size = i;
            }
            listA0u = AbstractC12100Xa.A0u(list, size - 1);
        } else {
            listA0u = list.subList(0, Math.min(this.A00, list.size()));
        }
        arrayListA0t.addAll(listA0u);
        return arrayListA0t;
    }
}
