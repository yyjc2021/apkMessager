package p000X;

import android.view.View;
import com.facebook.messaging.wellbeing.ondevicenudity.userconsent.view.NudityProtectionUpsellNuxFragment;
import com.facebook.mig.nux.MigNuxFullScreenSlidingSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DRa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28228DRa implements InterfaceC30128E9o {
    public final C93834aM A00;
    public final /* synthetic */ NudityProtectionUpsellNuxFragment A01;

    public C28228DRa(NudityProtectionUpsellNuxFragment nudityProtectionUpsellNuxFragment) {
        this.A01 = nudityProtectionUpsellNuxFragment;
        this.A00 = AbstractC22361AkM.A0X(nudityProtectionUpsellNuxFragment);
    }

    @Override // p000X.InterfaceC30128E9o
    public void C4R() {
        C93834aM c93834aM = this.A00;
        NudityProtectionUpsellNuxFragment nudityProtectionUpsellNuxFragment = this.A01;
        View viewRequireView = nudityProtectionUpsellNuxFragment.requireView();
        MigColorScheme migColorSchemeA0V = ((MigNuxFullScreenSlidingSheet) nudityProtectionUpsellNuxFragment).A00;
        if (migColorSchemeA0V == null) {
            migColorSchemeA0V = AbstractC22361AkM.A0V(nudityProtectionUpsellNuxFragment);
        }
        c93834aM.A04(viewRequireView, migColorSchemeA0V, AbstractC22354AkF.A0x(nudityProtectionUpsellNuxFragment, 2132023215));
        if (nudityProtectionUpsellNuxFragment.A01 == null) {
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        EnumC26009CNj enumC26009CNj = EnumC26009CNj.REPORT_UPSELL;
        C27024Cna.A00(CNb.MWB_ODN_CONTROL_OPT_IN, CNS.FAIL, enumC26009CNj);
    }

    @Override // p000X.InterfaceC30128E9o
    public void onSuccess() {
        NudityProtectionUpsellNuxFragment nudityProtectionUpsellNuxFragment = this.A01;
        View viewA06 = AbstractC22361AkM.A06(nudityProtectionUpsellNuxFragment);
        C93834aM c93834aM = this.A00;
        MigColorScheme migColorSchemeA0V = ((MigNuxFullScreenSlidingSheet) nudityProtectionUpsellNuxFragment).A00;
        if (migColorSchemeA0V == null) {
            migColorSchemeA0V = AbstractC22361AkM.A0V(nudityProtectionUpsellNuxFragment);
        }
        c93834aM.A04(viewA06, migColorSchemeA0V, AbstractC22354AkF.A0x(nudityProtectionUpsellNuxFragment, 2132033222));
        nudityProtectionUpsellNuxFragment.A0z();
        if (nudityProtectionUpsellNuxFragment.A01 == null) {
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        EnumC26009CNj enumC26009CNj = EnumC26009CNj.REPORT_UPSELL;
        C27024Cna.A00(CNb.MWB_ODN_CONTROL_OPT_IN, CNS.SUCCESS, enumC26009CNj);
    }
}
