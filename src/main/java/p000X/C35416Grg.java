package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Grg */
/* loaded from: classes7.dex */
public final class C35416Grg implements InterfaceC36303HNe {
    public final /* synthetic */ C34702Gdu A00;

    public C35416Grg(C34702Gdu c34702Gdu) {
        this.A00 = c34702Gdu;
    }

    @Override // p000X.InterfaceC36303HNe
    public void CHN(ImmutableList immutableList) {
        C33885Fxa c33885Fxa = this.A00.A08;
        if (c33885Fxa != null) {
            ImmutableList immutableListA00 = C34702Gdu.A00(EL0.A0f, immutableList);
            FN5 fn5 = FN5.A0U;
            C24750yX.A0G(immutableListA00, 0);
            EVj eVj = c33885Fxa.A00;
            if (fn5 == eVj.A08) {
                C273418w.A0E(eVj.A0c).execute(new RunnableC36050HCs(eVj, immutableListA00));
            }
        }
    }
}
