package p000X;

import android.os.Bundle;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.payments.p093ui.FloatingLabelTextView;
import com.facebook.payments.shipping.model.ShippingSource;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.google.common.base.Preconditions;

/* renamed from: X.Lyu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46376Lyu extends M2J implements InterfaceC50844OfG {
    public GlyphView A00;
    public NMB A01;
    public NxN A02;
    public FloatingLabelTextView A03;

    @Override // p000X.InterfaceC50844OfG
    public void Buc() {
        NMB nmb = this.A01;
        NxN nxN = this.A02;
        nmb.A06(nxN.A02, ((SimpleMailingAddress) nxN.A03).mId, "mailing_address_id");
        NxN nxN2 = this.A02;
        ShippingSource shippingSource = nxN2.A04;
        int iOrdinal = shippingSource.ordinal();
        if (iOrdinal == 0) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("extra_user_action", ((SimpleMailingAddress) this.A02.A03).mId);
            bundleA0G.putSerializable("extra_section_type", MLF.SHIPPING_ADDRESSES);
            ((M2J) this).A00.A05(new C47959MrA(bundleA0G, C0RG.A0j));
            return;
        }
        if (iOrdinal != 1) {
            throw AnonymousClass002.A05(shippingSource, "Unhandled ", AnonymousClass001.A0k());
        }
        Preconditions.checkNotNull(nxN2.A01);
        NxN nxN3 = this.A02;
        ((M2J) this).A00.A04(nxN3.A01, nxN3.A00);
    }
}
