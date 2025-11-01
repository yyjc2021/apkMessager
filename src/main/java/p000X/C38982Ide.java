package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.confirmation.tetra.TetraConfirmationPostPurchaseRowView;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ide, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38982Ide extends LMA {
    public AbstractC48678NGv A00;

    @Override // p000X.LMA
    public /* bridge */ /* synthetic */ void A0A(FbUserSession fbUserSession, InterfaceC44120KrQ interfaceC44120KrQ) {
        L6L l6l = (L6L) interfaceC44120KrQ;
        TetraConfirmationPostPurchaseRowView tetraConfirmationPostPurchaseRowView = (TetraConfirmationPostPurchaseRowView) this.A0I;
        ((PaymentsComponentViewGroup) tetraConfirmationPostPurchaseRowView).A00 = this.A00;
        tetraConfirmationPostPurchaseRowView.A02 = l6l;
        C41681s6 c41681s6 = tetraConfirmationPostPurchaseRowView.A00;
        C38621ISn c38621ISn = new C38621ISn();
        IIK iik = new IIK(c38621ISn, c41681s6, 0, 0);
        String[] strArr = {"actionText", "fbUserSession", "onClickListener"};
        iik.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        iik.A02 = bitSetA1D;
        iik.A01 = c38621ISn;
        iik.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38621ISn.A00 = fbUserSession;
        bitSetA1D.set(1);
        c38621ISn.A02 = l6l.AXI();
        bitSetA1D.set(0);
        c38621ISn.A01 = new JOG(tetraConfirmationPostPurchaseRowView);
        AbstractC93744aC.A1G(iik, bitSetA1D, strArr, 2, 3);
        tetraConfirmationPostPurchaseRowView.A01.A12(AbstractC36440HSv.A0O(iik.A01, tetraConfirmationPostPurchaseRowView.A00));
    }

    @Override // p000X.LMA
    public void A0B(AbstractC48678NGv abstractC48678NGv) {
        this.A00 = abstractC48678NGv;
    }
}
