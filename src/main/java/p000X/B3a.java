package p000X;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.oxygen.preloads.integration.install.layout.OpenAppConfig;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3a extends C62082rd {
    public static final String __redex_internal_original_name = "PreloadsSocialProofFragment";
    public FbUserSession A00;
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final C273418w A02 = C273318u.A00(66216);
    public final AbstractC26202CYj A03 = new C25799CDl(6);
    public final EAN A04 = new DU0(this, 0);
    public final C0K4 A05;

    public B3a() {
        C22377Akd c22377Akd = new C22377Akd(this, 38);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, new C22377Akd(new C22377Akd(this, 39), 40));
        this.A05 = AbstractC22352AkD.A0C(new C22377Akd(c0k4A00, 41), c22377Akd, new C22371AkX(45, null, c0k4A00), AbstractC93734aB.A1G(C23105AxC.class));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C1g4.A01(this, AbstractC165627oS.A0L(), (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Activity activity;
        int iA02 = C0DX.A02(-507394465);
        C06q c06q = C06q.A05;
        long jA02 = AbstractC065506r.A02(c06q, 250);
        long jA022 = AbstractC065506r.A02(c06q, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        OpenAppConfig openAppConfig = new OpenAppConfig();
        openAppConfig.A01 = jA02;
        openAppConfig.A02 = jA022;
        openAppConfig.A00 = 15;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Bundle bundle2 = this.mArguments;
        C34415GQg c34415GQgA00 = C34415GQg.A00(bundle2 != null ? bundle2.getBundle("utm") : null);
        C0K4 c0k4 = this.A05;
        AbstractC22353AkE.A0k(c0k4).A00 = c34415GQgA00;
        DGL.A00(this, AbstractC22353AkE.A0k(c0k4).A03, new C29977E3s(this, 1), 117);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            C23105AxC c23105AxCA0k = AbstractC22353AkE.A0k(c0k4);
            C24750yX.A0G(c23105AxCA0k, 4);
            C27342Ct1 c27342Ct1 = new C27342Ct1();
            c27342Ct1.A03 = fbUserSession;
            c27342Ct1.A02 = this;
            c27342Ct1.A04 = openAppConfig;
            c27342Ct1.A05 = c23105AxCA0k;
            if (!(this instanceof Activity) || (activity = (Activity) this) == null) {
                activity = getActivity();
            }
            c27342Ct1.A01 = activity;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            DGL.A00(this, AbstractC22353AkE.A0k(c0k4).A07, new C22667ApT(39, openAppConfig, this, c27342Ct1), 117);
            C23105AxC c23105AxCA0k2 = AbstractC22353AkE.A0k(c0k4);
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                C24750yX.A0G(c23105AxCA0k2, 2);
                IRC irc = new IRC();
                irc.A02 = c34415GQgA00;
                irc.A01 = c23105AxCA0k2;
                irc.A00 = fbUserSession2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoViewA00 = LithoView.A00(getContext(), this, irc, new C1071551n(this));
                C0DX.A08(1801479988, iA02);
                return lithoViewA00;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
