package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.confirmation.SubscriptionInfoConfirmationRowView;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Idc */
/* loaded from: classes8.dex */
public final class C38980Idc extends LMA {
    public FbUserSession A00;

    @Override // p000X.LMA
    public /* bridge */ /* synthetic */ void A0A(FbUserSession fbUserSession, InterfaceC44120KrQ interfaceC44120KrQ) {
        SubscriptionInfoConfirmationRowView subscriptionInfoConfirmationRowView = (SubscriptionInfoConfirmationRowView) this.A0I;
        C41681s6 c41681s6 = subscriptionInfoConfirmationRowView.A00;
        IUL iul = new IUL();
        IIJ iij = new IIJ(iul, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "onClickListener", "param"};
        iij.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        iij.A02 = bitSetA1D;
        iij.A01 = iul;
        iij.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iul.A00 = fbUserSession;
        bitSetA1D.set(0);
        iul.A01 = ((C49705Nup) interfaceC44120KrQ).A00;
        bitSetA1D.set(2);
        iul.A02 = new JOE(subscriptionInfoConfirmationRowView);
        AbstractC93744aC.A1G(iij, bitSetA1D, strArr, 1, 3);
        subscriptionInfoConfirmationRowView.A01.A12(AbstractC36440HSv.A0O(iij.A01, subscriptionInfoConfirmationRowView.A00));
    }

    @Override // p000X.LMA
    public void A0B(AbstractC48678NGv abstractC48678NGv) {
    }
}
