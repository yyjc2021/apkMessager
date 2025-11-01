package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import redex.C$StoreFenceHelper;

/* renamed from: X.C6z */
/* loaded from: classes6.dex */
public final class C25727C6z extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "ManageAiConnectedAppsFragment";
    public InterfaceC30151EAl A00;

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A00 = interfaceC30151EAl;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1200184440);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        L8D l8d = new L8D(41, fbUserSessionA0L, lithoViewA1Y, this);
        C24750yX.A0G(fbUserSessionA0L, 1);
        C24101BaM c24101BaM = new C24101BaM();
        c24101BaM.A00 = fbUserSessionA0L;
        c24101BaM.A01 = l8d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA1Y.A10(c24101BaM);
        C0DX.A08(1694914135, iA05);
        return lithoViewA1Y;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-103904270);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A00;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.CrA(getString(2132034291));
        }
        C0DX.A08(-152744082, iA02);
    }
}
