package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.payments.confirmation.PrimaryActionPostPurchaseRowView;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;

/* renamed from: X.Ida, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38978Ida extends LMA {
    public AbstractC48678NGv A00;

    @Override // p000X.LMA
    public /* bridge */ /* synthetic */ void A0A(FbUserSession fbUserSession, InterfaceC44120KrQ interfaceC44120KrQ) {
        L6L l6l = (L6L) interfaceC44120KrQ;
        PrimaryActionPostPurchaseRowView primaryActionPostPurchaseRowView = (PrimaryActionPostPurchaseRowView) this.A0I;
        ((PaymentsComponentViewGroup) primaryActionPostPurchaseRowView).A00 = this.A00;
        primaryActionPostPurchaseRowView.A00 = l6l;
        primaryActionPostPurchaseRowView.A01.setText(l6l.AXI());
        primaryActionPostPurchaseRowView.A01.setAllCaps(false);
        primaryActionPostPurchaseRowView.A01.setMinimumHeight(primaryActionPostPurchaseRowView.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190015));
        K07.A01(primaryActionPostPurchaseRowView.A01, primaryActionPostPurchaseRowView, 19);
    }

    @Override // p000X.LMA
    public void A0B(AbstractC48678NGv abstractC48678NGv) {
        this.A00 = abstractC48678NGv;
    }
}
