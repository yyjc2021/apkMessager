package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C67 extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "KeyboardPreferenceFragment";
    public FbUserSession A00;
    public final C273418w A01 = C273318u.A00(82119);
    public final UBW A02 = DRS.A00(this, 48);

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 2051971465);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A00 = C18P.A0L(this);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(1845143998, iA05);
        return lithoViewA1Y;
    }
}
