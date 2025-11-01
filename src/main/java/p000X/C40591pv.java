package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.1pv */
/* loaded from: classes2.dex */
public final class C40591pv {
    public final List A01 = new ArrayList();
    public ImmutableList A00 = ImmutableList.m410of();

    public ImmutableList A00() {
        ImmutableList immutableList;
        synchronized (this.A01) {
            immutableList = this.A00;
            C24750yX.A0B(immutableList);
        }
        return immutableList;
    }

    public void A01(C4I1 c4i1) {
        C24750yX.A0G(c4i1, 0);
        List list = this.A01;
        synchronized (list) {
            list.add(c4i1);
            C0VB.A02(list, C460820q.A00);
            this.A00 = ImmutableList.copyOf((Collection) list);
        }
    }

    public void A02(C4I1 c4i1) {
        C24750yX.A0G(c4i1, 0);
        List list = this.A01;
        synchronized (list) {
            list.remove(c4i1);
            this.A00 = ImmutableList.copyOf((Collection) list);
        }
    }
}
