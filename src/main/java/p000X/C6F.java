package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6F extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "M4ChatHeadsInterstitialNuxContentFragment";
    public Window A00;
    public FbUserSession A01;
    public C26776CjN A02;
    public C93774aF A03;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = C18P.A0L(this);
        this.A03 = (C93774aF) C273418w.A0D(C273318u.A00(49152));
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 47118587);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(218863796, iA05);
        return lithoViewA1Y;
    }
}
