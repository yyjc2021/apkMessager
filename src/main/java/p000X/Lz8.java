package p000X;

import android.widget.TextView;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;

/* loaded from: classes9.dex */
public final class Lz8 extends PaymentsComponentViewGroup implements InterfaceC50844OfG {
    public TextView A00;
    public C5EU A01;
    public C0M4 A02;
    public NMB A03;
    public NxL A04;

    @Override // p000X.InterfaceC50844OfG
    public void Buc() {
        NMB nmb = this.A03;
        NxL nxL = this.A04;
        nmb.A03(null, PaymentsFlowStep.A06, nxL.A02, nxL.A03);
        NxL nxL2 = this.A04;
        super.A00.A04(nxL2.A01, nxL2.A00);
    }
}
