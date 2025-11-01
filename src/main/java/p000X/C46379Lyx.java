package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.payments.paymentmethods.view.SimplePaymentMethodView;

/* renamed from: X.Lyx */
/* loaded from: classes9.dex */
public final class C46379Lyx extends M2J implements InterfaceC50844OfG {
    public TextView A00;
    public GlyphView A01;
    public C0M4 A02;
    public NMB A03;
    public NxM A04;
    public SimplePaymentMethodView A05;

    @Override // p000X.InterfaceC50844OfG
    public void Buc() {
        if (this.A04.A05) {
            return;
        }
        AbstractC93744aC.A17(getContext());
        NMB nmb = this.A03;
        NxM nxM = this.A04;
        nmb.A06(nxM.A02, nxM.A03.BLQ().mValue, "payment_method_type");
        NxM nxM2 = this.A04;
        nmb.A06(nxM2.A02, nxM2.A03.getId(), "payment_method_id");
        NxM nxM3 = this.A04;
        Intent intent = nxM3.A01;
        if (intent != null) {
            ((M2J) this).A00.A04(intent, nxM3.A00);
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("extra_user_action", this.A04.A03.getId());
        bundleA0G.putSerializable("extra_section_type", MLH.SELECT_PAYMENT_METHOD);
        ((M2J) this).A00.A05(new C47959MrA(bundleA0G, C0RG.A0j));
    }
}
