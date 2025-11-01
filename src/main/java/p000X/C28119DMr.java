package p000X;

import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenRestoreNuxFragment;

/* renamed from: X.DMr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28119DMr implements EAB {
    public final /* synthetic */ EbEvergreenRestoreNuxFragment A00;

    public C28119DMr(EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment) {
        this.A00 = ebEvergreenRestoreNuxFragment;
    }

    @Override // p000X.EAB
    public void BvK() {
        EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment = this.A00;
        AbstractC22353AkE.A0a(ebEvergreenRestoreNuxFragment).A08("RESTORE_INTRO_SCREEN_CTA_NEED_HELP");
        AbstractC22357AkI.A1K(EnumC26000CMu.A0w, ebEvergreenRestoreNuxFragment);
    }

    @Override // p000X.EAB
    public void BvQ() {
        EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment = this.A00;
        AbstractC22353AkE.A0a(ebEvergreenRestoreNuxFragment).A08("EVERGREEN_RESTORE_UPSELL_NUX_SCREEN_PRIMARY_CTA_CLICK");
        if (EbEvergreenRestoreNuxFragment.A09(ebEvergreenRestoreNuxFragment)) {
            EbEvergreenRestoreNuxFragment.A08(ebEvergreenRestoreNuxFragment, true);
        } else {
            AbstractC22357AkI.A1K(EnumC26000CMu.A15, ebEvergreenRestoreNuxFragment);
        }
    }

    @Override // p000X.EAB
    public void CcD() {
        EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment = this.A00;
        AbstractC22353AkE.A0a(ebEvergreenRestoreNuxFragment).A08("RESTORE_SKIP_CONFIRMATION_ALERT_SHOW");
        if (ebEvergreenRestoreNuxFragment.A03 == null) {
            C24750yX.A0O("dialogBuilder");
            throw C0RU.createAndThrow();
        }
        C23061AwO c23061AwOA0c = AbstractC22360AkL.A0c(ebEvergreenRestoreNuxFragment);
        c23061AwOA0c.A0M(2132022411);
        c23061AwOA0c.A05(2132022410);
        DDF.A04(c23061AwOA0c, ebEvergreenRestoreNuxFragment, 72, 2132022409);
        DDF.A03(c23061AwOA0c, ebEvergreenRestoreNuxFragment, 73, 2132022408);
        c23061AwOA0c.A03();
    }
}
