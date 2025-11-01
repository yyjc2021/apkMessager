package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6H extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "ThirdPartyAppsSettingsFragment";
    public InterfaceC875145m A00;
    public E6P A01;
    public C27029Cnf A02;
    public final C0K4 A06;
    public final C273418w A05 = AbstractC22354AkF.A0O();
    public Integer A03 = C0RG.A00;
    public final FbUserSession A04 = C18P.A0L(this);

    public C6H() {
        C22475AmF c22475AmF = new C22475AmF(this, 24);
        C0K4 c0k4A06 = C22475AmF.A06(C0RG.A0C, new C22475AmF(this, 12), 13);
        this.A06 = AbstractC22352AkD.A0C(new C22475AmF(c0k4A06, 14), c22475AmF, C29677DwW.A00(c0k4A06, null, 7), AbstractC93734aB.A1G(C23151Ay3.class));
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        C02M.A00(1148587928);
        C29054DmG.A04(this, null, AbstractC22355AkG.A0E(this), 16);
        C29054DmG.A04(this, null, AbstractC22355AkG.A0E(this), 18);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1352179570);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-1280693245, iA05);
        return lithoViewA08;
    }
}
