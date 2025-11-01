package p000X;

import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.facebook.resources.p103ui.FbTextView;

/* renamed from: X.Lyw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46378Lyw extends M2J implements InterfaceC50844OfG {
    public C0M4 A00;
    public NxN A01;
    public FbTextView A02;
    public FbTextView A03;
    public FbTextView A04;

    @Override // p000X.InterfaceC50844OfG
    public void Buc() {
        NMB nmb = (NMB) this.A00.get();
        NxN nxN = this.A01;
        nmb.A06(nxN.A02, ((SimpleMailingAddress) nxN.A03).mId, "mailing_address_id");
        NxN nxN2 = this.A01;
        ((M2J) this).A00.A04(nxN2.A01, nxN2.A00);
    }
}
