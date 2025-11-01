package p000X;

import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbConfirmRecoveryCodeFragment;

/* renamed from: X.DMe */
/* loaded from: classes6.dex */
public final class C28108DMe implements E9S {
    public final /* synthetic */ EbConfirmRecoveryCodeFragment A00;

    public C28108DMe(EbConfirmRecoveryCodeFragment ebConfirmRecoveryCodeFragment) {
        this.A00 = ebConfirmRecoveryCodeFragment;
    }

    @Override // p000X.E9S
    public void CQB() {
        EbConfirmRecoveryCodeFragment ebConfirmRecoveryCodeFragment = this.A00;
        AbstractC22357AkI.A0T(ebConfirmRecoveryCodeFragment.A02).A09("CONFIRM_40C_CODE_API_FAILURE_DIALOG_IMPRESSION");
        ebConfirmRecoveryCodeFragment.A1h();
        C23061AwO c23061AwOA0c = AbstractC22360AkL.A0c(ebConfirmRecoveryCodeFragment);
        c23061AwOA0c.A0M(2132018599);
        c23061AwOA0c.A05(2132018597);
        DDF.A04(c23061AwOA0c, ebConfirmRecoveryCodeFragment, 84, 2132023076);
        AbstractC22355AkG.A17(c23061AwOA0c);
    }

    @Override // p000X.E9S
    public void CQD() {
        EbConfirmRecoveryCodeFragment ebConfirmRecoveryCodeFragment = this.A00;
        C0M4 c0m4 = ebConfirmRecoveryCodeFragment.A02.A00;
        AbstractC22353AkE.A0b(c0m4).A09("CONFIRM_40C_CODE_API_SUCCESS");
        DMU dmuA0b = AbstractC22353AkE.A0b(c0m4);
        if (!dmuA0b.A02) {
            C273418w.A0G(dmuA0b.A07);
        }
        dmuA0b.A00 = EnumC25999CMt.A0f;
        dmuA0b.A01 = null;
        AbstractC93744aC.A0O(dmuA0b.A06).flowEndSuccess(dmuA0b.A03);
        AbstractC22354AkF.A1S(EnumC26000CMu.A0E, ebConfirmRecoveryCodeFragment);
        AbstractC165607oQ.A1D(ebConfirmRecoveryCodeFragment.requireContext(), 2132031007, 0);
    }
}
