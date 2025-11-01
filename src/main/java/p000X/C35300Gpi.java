package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.Gpi */
/* loaded from: classes7.dex */
public final class C35300Gpi implements HPM {
    public final /* synthetic */ EVj A00;

    public C35300Gpi(EVj eVj) {
        this.A00 = eVj;
    }

    @Override // p000X.HPM
    public void C4G() {
        EVj eVj = this.A00;
        eVj.A0H = ImmutableList.m410of();
        eVj.A0N = false;
        C273418w.A0E(eVj.A0c).execute(new RunnableC35994HAo(eVj));
    }

    @Override // p000X.HPM
    public void C5n(List list, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(list, 0);
        EVj eVj = this.A00;
        eVj.A0H = ImmutableList.copyOf((Collection) list);
        eVj.A0N = !z3;
        C273418w.A0E(eVj.A0c).execute(new RunnableC35995HAp(eVj));
    }
}
