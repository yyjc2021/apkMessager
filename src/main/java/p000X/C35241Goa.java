package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Goa */
/* loaded from: classes7.dex */
public final class C35241Goa implements HNO {
    public final /* synthetic */ GRa A00;

    public C35241Goa(GRa gRa) {
        this.A00 = gRa;
    }

    @Override // p000X.HNO
    public void CHO(ImmutableList immutableList, boolean z) {
        C24750yX.A0G(immutableList, 0);
        GRa gRa = this.A00;
        if (gRa.A0K) {
            GKR gkr = gRa.A07;
            if (gkr == null) {
                C24750yX.A0O("omnipickerSearchRankingManager");
                throw C0RU.createAndThrow();
            }
            gkr.A01(gRa.A03(immutableList), gRa.A0C, z, true);
            gRa.A0L = GRa.A00(gRa).A0G;
        }
    }
}
