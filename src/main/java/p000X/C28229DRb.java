package p000X;

import android.view.View;
import com.facebook.messaging.wellbeing.ondevicenudity.userconsent.view.NudityProtectionDefaultOnNuxFragment;
import com.facebook.mig.nux.MigNuxFullScreenSlidingSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DRb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28229DRb implements InterfaceC30128E9o {
    public final View A00;
    public final C93834aM A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ NudityProtectionDefaultOnNuxFragment A03;

    public C28229DRb(C41681s6 c41681s6, NudityProtectionDefaultOnNuxFragment nudityProtectionDefaultOnNuxFragment) {
        this.A03 = nudityProtectionDefaultOnNuxFragment;
        this.A02 = c41681s6;
        this.A01 = AbstractC22361AkM.A0X(nudityProtectionDefaultOnNuxFragment);
        this.A00 = AbstractC22361AkM.A06(nudityProtectionDefaultOnNuxFragment);
    }

    @Override // p000X.InterfaceC30128E9o
    public void C4R() {
        if (this.A03.A01 == null) {
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        EnumC26009CNj enumC26009CNj = EnumC26009CNj.DEFAULT_ON_NUX;
        C27024Cna.A00(CNb.MWB_ODN_CONTROL_OPT_OUT, CNS.FAIL, enumC26009CNj);
    }

    @Override // p000X.InterfaceC30128E9o
    public void onSuccess() {
        C93834aM c93834aM = this.A01;
        View view = this.A00;
        NudityProtectionDefaultOnNuxFragment nudityProtectionDefaultOnNuxFragment = this.A03;
        MigColorScheme migColorSchemeA0V = ((MigNuxFullScreenSlidingSheet) nudityProtectionDefaultOnNuxFragment).A00;
        if (migColorSchemeA0V == null) {
            migColorSchemeA0V = AbstractC22361AkM.A0V(nudityProtectionDefaultOnNuxFragment);
        }
        c93834aM.A03(view, migColorSchemeA0V, this.A02.A0P(2132033221));
        if (nudityProtectionDefaultOnNuxFragment.A01 == null) {
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        EnumC26009CNj enumC26009CNj = EnumC26009CNj.DEFAULT_ON_NUX;
        C27024Cna.A00(CNb.MWB_ODN_CONTROL_OPT_OUT, CNS.SUCCESS, enumC26009CNj);
    }
}
