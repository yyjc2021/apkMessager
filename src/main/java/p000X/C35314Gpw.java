package p000X;

import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gpw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35314Gpw implements InterfaceC36393HQs {
    public HNZ A00;
    public HQE A01;
    public String A02;

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return this.A01.Aie();
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
    }

    @Override // p000X.InterfaceC36393HQs
    public EMV D02(G65 g65, Object obj) {
        ImmutableList immutableListBAs = this.A01.BAs(g65, obj);
        EMV emv = EMV.A03;
        return ECG.A0Z(this.A00.DFf(g65, immutableListBAs));
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return this.A02;
    }
}
