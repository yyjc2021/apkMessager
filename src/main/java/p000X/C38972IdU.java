package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.confirmation.SimpleProductPurchaseRowView;

/* renamed from: X.IdU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38972IdU extends LMA {
    @Override // p000X.LMA
    public /* bridge */ /* synthetic */ void A0A(FbUserSession fbUserSession, InterfaceC44120KrQ interfaceC44120KrQ) {
        SimpleProductPurchaseRowView simpleProductPurchaseRowView = (SimpleProductPurchaseRowView) this.A0I;
        simpleProductPurchaseRowView.A02.setText(((C49694Nue) interfaceC44120KrQ).A00);
        simpleProductPurchaseRowView.A01.setVisibility(8);
        simpleProductPurchaseRowView.A00.setVisibility(8);
    }

    @Override // p000X.LMA
    public void A0B(AbstractC48678NGv abstractC48678NGv) {
    }
}
