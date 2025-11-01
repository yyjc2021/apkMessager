package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.GqW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35349GqW implements HQD {
    public FN5 A00;
    public Map A01;

    @Override // p000X.HQD
    public boolean BV1() {
        return true;
    }

    @Override // p000X.HQD
    public ImmutableList Cit(G65 g65, ImmutableList immutableList) {
        ImmutableList immutableListCit;
        C24750yX.A0G(immutableList, 0);
        HQD hqd = (HQD) this.A01.get(this.A00);
        return (hqd == null || (immutableListCit = hqd.Cit(g65, immutableList)) == null) ? C18N.A0c() : immutableListCit;
    }

    @Override // p000X.HQD
    public void Cq4(G65 g65, ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        HQD hqd = (HQD) this.A01.get(this.A00);
        if (hqd != null) {
            hqd.Cq4(g65, immutableList);
        }
    }
}
