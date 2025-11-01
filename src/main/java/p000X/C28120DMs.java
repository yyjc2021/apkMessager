package p000X;

import com.facebook.messaging.encryptedbackups.restoreflow.fragment.HighFrictionRestoreIntroFragment;

/* renamed from: X.DMs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28120DMs implements EAB {
    public final /* synthetic */ HighFrictionRestoreIntroFragment A00;

    public C28120DMs(HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment) {
        this.A00 = highFrictionRestoreIntroFragment;
    }

    @Override // p000X.EAB
    public void BvK() {
        HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment = this.A00;
        AbstractC22353AkE.A0a(highFrictionRestoreIntroFragment).A08("RESTORE_INTRO_SCREEN_CTA_MORE_OPTION");
        AbstractC22357AkI.A1K(EnumC26000CMu.A0l, highFrictionRestoreIntroFragment);
    }

    @Override // p000X.EAB
    public void BvQ() {
        HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment = this.A00;
        AbstractC22353AkE.A0a(highFrictionRestoreIntroFragment).A08("RESTORE_INTRO_SCREEN_CTA_SYNC");
        if (HighFrictionRestoreIntroFragment.A0A(highFrictionRestoreIntroFragment)) {
            HighFrictionRestoreIntroFragment.A09(highFrictionRestoreIntroFragment, true);
        } else {
            AbstractC22357AkI.A1K(EnumC26000CMu.A15, highFrictionRestoreIntroFragment);
        }
    }

    @Override // p000X.EAB
    public void CcD() {
        HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment = this.A00;
        AbstractC22353AkE.A0a(highFrictionRestoreIntroFragment).A08("RESTORE_SKIP_CONFIRMATION_ALERT_SHOW");
        if (highFrictionRestoreIntroFragment.A04 == null) {
            C24750yX.A0O("dialogBuilder");
            throw C0RU.createAndThrow();
        }
        C23061AwO c23061AwOA0U = AbstractC22363AkO.A0U(highFrictionRestoreIntroFragment);
        DDF.A04(c23061AwOA0U, highFrictionRestoreIntroFragment, 91, 2132022134);
        DDF.A03(c23061AwOA0U, highFrictionRestoreIntroFragment, 92, 2132031742);
        c23061AwOA0U.A03();
    }
}
