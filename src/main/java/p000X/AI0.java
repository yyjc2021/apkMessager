package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.actiondrawer.listener.paidpartnership.PaidPartnershipFragment;

/* loaded from: classes5.dex */
public final class AI0 implements InterfaceC22127AgD {
    public ThreadKey A00;
    public C4H5 A01;
    public InterfaceC90084Ig A02;
    public boolean A03;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        AbstractC165607oQ.A1U(C9ZB.A0f, this.A01, ((C131016Ek) interfaceC21908AcS).A00);
        C0X0 c0x0BjJ = this.A02.BjJ();
        if (c0x0BjJ != null) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            boolean z = this.A03;
            ThreadKey threadKey = this.A00;
            C24750yX.A0G(threadKey, 2);
            PaidPartnershipFragment paidPartnershipFragment = new PaidPartnershipFragment();
            paidPartnershipFragment.A02 = z;
            paidPartnershipFragment.A01 = interfaceC21908AcS;
            paidPartnershipFragment.A00 = threadKey;
            paidPartnershipFragment.A1H(c0x0BjJ, "PaidPartnershipActionDrawerListener", false);
            C22369AkV.A06(AbstractC165607oQ.A12(threadKey), 353, 177, 3);
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
