package p000X;

import android.os.Bundle;
import com.facebook.messaging.inbox.jewel.plugins.securityalert.actionhandler.SecurityAlertJewelActionHandler;

/* loaded from: classes6.dex */
public final class DOL implements E9Z {
    public final /* synthetic */ SecurityAlertJewelActionHandler A00;

    public DOL(SecurityAlertJewelActionHandler securityAlertJewelActionHandler) {
        this.A00 = securityAlertJewelActionHandler;
    }

    @Override // p000X.E9Z
    public void BQc() {
        InterfaceC875145m interfaceC875145m = this.A00.A02;
        C25712C6j c25712C6j = new C25712C6j();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("SecurityAlertsLoggerFlowId", AbstractC122415pY.A00);
        bundleA0G.putBoolean("popBackStackOnClose", true);
        c25712C6j.setArguments(bundleA0G);
        interfaceC875145m.DA5(c25712C6j, C25712C6j.__redex_internal_original_name);
    }

    @Override // p000X.E9Z
    public void BQd() {
        InterfaceC875145m interfaceC875145m = this.A00.A02;
        C25704C6b c25704C6b = new C25704C6b();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("SecurityAlertsLoggerFlowId", AbstractC122415pY.A00);
        bundleA0G.putBoolean("popBackStackOnClose", true);
        c25704C6b.setArguments(bundleA0G);
        interfaceC875145m.DA5(c25704C6b, C25704C6b.__redex_internal_original_name);
    }
}
