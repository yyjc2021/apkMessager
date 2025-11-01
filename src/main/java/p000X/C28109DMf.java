package p000X;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreRecoveryCodeFragment;

/* renamed from: X.DMf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28109DMf implements E9S {
    public final /* synthetic */ EbRestoreRecoveryCodeFragment A00;

    public C28109DMf(EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment) {
        this.A00 = ebRestoreRecoveryCodeFragment;
    }

    @Override // p000X.E9S
    public void CQB() {
        EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment = this.A00;
        C26142CTt c26142CTt = ebRestoreRecoveryCodeFragment.A04;
        if (c26142CTt == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        AbstractC22356AkH.A0T(c26142CTt.A02).A08("RESTORE_WITH_RC_FAILED");
        ebRestoreRecoveryCodeFragment.A1l(AbstractC22354AkF.A0x(ebRestoreRecoveryCodeFragment, 2132022137), AbstractC22354AkF.A0x(ebRestoreRecoveryCodeFragment, 2132022135), AbstractC22354AkF.A0x(ebRestoreRecoveryCodeFragment, 2132022136), AbstractC22354AkF.A0x(ebRestoreRecoveryCodeFragment, 2132022138), C29690Dwj.A01(ebRestoreRecoveryCodeFragment, 1), C29690Dwj.A01(ebRestoreRecoveryCodeFragment, 2));
    }

    @Override // p000X.E9S
    public void CQD() {
        EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment = this.A00;
        C26142CTt c26142CTt = ebRestoreRecoveryCodeFragment.A04;
        if (c26142CTt == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        AbstractC22356AkH.A0T(c26142CTt.A02).A08("RESTORE_WITH_RC_SUCCESS");
        AbstractC22356AkH.A0T(c26142CTt.A02).A06(C0RG.A00);
        boolean zA1n = ebRestoreRecoveryCodeFragment.A1n();
        EnumC26000CMu enumC26000CMu = EnumC26000CMu.A0F;
        if (zA1n) {
            AbstractC22354AkF.A1S(enumC26000CMu, ebRestoreRecoveryCodeFragment);
            return;
        }
        Bundle bundle = Bundle.EMPTY;
        C24750yX.A0G(bundle, 1);
        ebRestoreRecoveryCodeFragment.A1r();
        ebRestoreRecoveryCodeFragment.A1Y(NL1.A01(enumC26000CMu.key, bundle));
        AbstractC165607oQ.A1D(ebRestoreRecoveryCodeFragment.requireContext(), 2132022125, 0);
    }
}
