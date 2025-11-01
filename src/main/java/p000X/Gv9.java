package p000X;

import android.view.View;

/* loaded from: classes7.dex */
public final class Gv9 implements InterfaceC22004Ae1 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C35341GqN A01;
    public final /* synthetic */ C33759FvD A02;
    public final /* synthetic */ InterfaceC36423HSd A03;
    public final /* synthetic */ C30246EEu A04;

    public Gv9(C35341GqN c35341GqN, C33759FvD c33759FvD, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i) {
        this.A04 = c30246EEu;
        this.A01 = c35341GqN;
        this.A03 = interfaceC36423HSd;
        this.A00 = i;
        this.A02 = c33759FvD;
    }

    @Override // p000X.InterfaceC22004Ae1
    public void CDU(View view) {
        C24750yX.A0G(view, 0);
        C30246EEu c30246EEu = this.A04;
        if (c30246EEu != null) {
            C35341GqN c35341GqN = this.A01;
            HRI hri = c35341GqN.A02;
            InterfaceC36423HSd interfaceC36423HSd = this.A03;
            FN5 fn5 = c35341GqN.A01;
            int i = this.A00;
            if (this.A02.A00 == -1) {
                throw AnonymousClass001.A0P("mNumTotalItems was never set!");
            }
            hri.CSK(view, fn5, interfaceC36423HSd, c30246EEu, i, i, -1);
        }
    }
}
