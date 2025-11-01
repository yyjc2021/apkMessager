package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EMa implements HQD {
    public HPO A00;
    public EMP A01;
    public ImmutableList A02;

    @Override // p000X.HQD
    public boolean BV1() {
        return this.A00.BV1();
    }

    @Override // p000X.HQD
    public ImmutableList Cit(G65 g65, ImmutableList immutableList) {
        C31768EsK c31768EsK;
        C24750yX.A0G(immutableList, 0);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C4GG it = ((G4C) c4ggA0e.next()).A01.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                C30246EEu c30246EEu = (C30246EEu) it.next();
                if (c30246EEu != null && (c31768EsK = c30246EEu.A01) != null) {
                    builderA0x.add((Object) c31768EsK);
                }
            }
        }
        this.A02 = builderA0x.build();
        return this.A01.DFf(g65, immutableList);
    }

    @Override // p000X.HQD
    public void Cq4(G65 g65, ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        this.A00.Cq2(g65, immutableList, this.A02);
    }
}
