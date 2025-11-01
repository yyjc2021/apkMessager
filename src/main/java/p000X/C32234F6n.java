package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.F6n */
/* loaded from: classes7.dex */
public final class C32234F6n extends F4E {
    public static final String __redex_internal_original_name = "ReachabilitySettingsFragment";
    public final InterfaceC36401HRb A00 = GwU.A00(this, 40);

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        Context context = getContext();
        if (lithoView == null || context == null) {
            return;
        }
        new C41681s6(context);
        FbUserSession fbUserSession = ((F4E) this).A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        InterfaceC36401HRb interfaceC36401HRb = this.A00;
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
        ReachabilitySettingsData reachabilitySettingsData = ((F4E) this).A04;
        C33978FzG c33978FzG = this.A08;
        Integer num = ((F4E) this).A05;
        C18O.A1N(reachabilitySettingsData, 3, c33978FzG);
        C31970Ewa c31970Ewa = new C31970Ewa();
        c31970Ewa.A00 = fbUserSession;
        c31970Ewa.A04 = interfaceC36401HRb;
        c31970Ewa.A02 = reachabilitySettingsData;
        c31970Ewa.A03 = migColorSchemeA0k;
        c31970Ewa.A01 = c33978FzG;
        c31970Ewa.A05 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c31970Ewa);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -649697628);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(1029349992, iA05);
        return lithoViewA08;
    }
}
