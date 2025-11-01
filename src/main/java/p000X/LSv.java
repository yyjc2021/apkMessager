package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;

/* loaded from: classes9.dex */
public final class LSv extends C62082rd {
    public static final String __redex_internal_original_name = "CheckpointFlowNTContainerFragment";
    public C41681s6 A00;
    public LithoView A01;
    public LoadingIndicatorView A02;
    public FbUserSession A03;
    public final C0M4 A05 = C271818c.A00(81950);
    public final C0M4 A06 = ECG.A0B();
    public final C0M4 A04 = AbstractC93744aC.A0G();

    public static void A01(LSv lSv) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(((C84883x4) lSv.A05.get()).A00(), "nt_context");
        C84783ws c84783ws = new C84783ws(C45541Lfd.class, null, "CheckpointFlowQuery", null, "fbandroid", null, -1529898806, 0, 140713404L, 140713404L, false, true);
        AbstractC36441HSw.A0b(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93754aD.A1B(c84793wtA07, false);
        FbUserSession fbUserSession = lSv.A03;
        AnonymousClass066.A00(fbUserSession);
        lSv.requireContext();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA07, 969361097168409L);
        C85303yD c85303yDA03 = c1obA02.A03(c84793wtA07);
        C1E6.A0C(lSv.A06, LFk.A00(lSv, 7), c85303yDA03);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A03 = ECJ.A09(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(443315244);
        Context context = getContext();
        LoadingIndicatorView loadingIndicatorView = new LoadingIndicatorView(context, null);
        this.A02 = loadingIndicatorView;
        View view = loadingIndicatorView.A07;
        if (view != null) {
            loadingIndicatorView.removeView(view);
        }
        View viewA06 = AbstractC44810L6p.A06(ECH.A06(loadingIndicatorView), C01932._name_removed__res_0x7f1e0116);
        loadingIndicatorView.A07 = viewA06;
        loadingIndicatorView.addView(viewA06);
        LoadingIndicatorView.A01(loadingIndicatorView, loadingIndicatorView.A0C, true);
        this.A01 = AbstractC22352AkD.A0R(this.A02, R.id._name_removed__res_0x7f0b0ca1);
        this.A00 = AbstractC22352AkD.A0L(context);
        A01(this);
        this.A02.A0U();
        LoadingIndicatorView loadingIndicatorView2 = this.A02;
        C0DX.A08(351511277, iA02);
        return loadingIndicatorView2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1162929226);
        super.onDestroy();
        this.A02 = null;
        this.A01 = null;
        this.A00 = null;
        C0DX.A08(-888087721, iA02);
    }
}
