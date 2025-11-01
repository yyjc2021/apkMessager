package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6D extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "MsgrQuicksnapControlsFragment";
    public C27357CtL A00;
    public FbUserSession A01;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = C18P.A0L(this);
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132027525;
        this.A00 = AbstractC25831CFz.A09(c27605CyS, this, 31);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1306619553);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-1637019883, iA05);
        return lithoViewA08;
    }
}
