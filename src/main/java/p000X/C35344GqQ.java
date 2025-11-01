package p000X;

import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GqQ */
/* loaded from: classes7.dex */
public final class C35344GqQ implements HNZ {
    public H7M A00;

    public C35344GqQ() {
        AbstractC22355AkG.A12(99295);
        this.A00 = new H7M(ClientDataSourceIdentifier.A0r);
    }

    @Override // p000X.HNZ
    public ImmutableList DFf(G65 g65, ImmutableList immutableList) {
        if (C0DB.A01(immutableList)) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C30246EEu c30246EEuApply = this.A00.apply(((FT7) it.next()).A00);
            if (c30246EEuApply != null) {
                builder.add((Object) c30246EEuApply);
            }
        }
        return builder.build();
    }
}
