package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.GrA */
/* loaded from: classes7.dex */
public final class C35386GrA implements HPO {
    public final /* synthetic */ C30599EVn A00;

    public C35386GrA(C30599EVn c30599EVn) {
        this.A00 = c30599EVn;
    }

    @Override // p000X.HPO
    public boolean BV1() {
        return true;
    }

    @Override // p000X.HPO
    public void Cq2(G65 g65, ImmutableList immutableList, ImmutableList immutableList2) {
        C30230EEb c30230EEb;
        C30599EVn c30599EVn = this.A00;
        if (AbstractC29281Ij.A0A(c30599EVn.A0G) || (c30230EEb = c30599EVn.A0D) == null) {
            return;
        }
        c30230EEb.A1Z(g65, immutableList, immutableList2);
    }
}
