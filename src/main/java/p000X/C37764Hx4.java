package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.Hx4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37764Hx4 extends C62082rd {
    public static final String __redex_internal_original_name = "PaymentPSDAgreementFragment";
    public C40775JRu A00;
    public C4FJ A01;
    public EXi A02;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = (EXi) C28231Dh.A01(requireContext(), 100793);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-613756017);
        this.A02 = (EXi) C28231Dh.A01(requireContext(), 100793);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0680);
        C0DX.A08(-213824302, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1712738901);
        super.onPause();
        C4FJ c4fj = this.A01;
        if (c4fj != null) {
            this.A02.A01("psd_accept_announcing_identifier", c4fj);
        }
        C0DX.A08(-801282083, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-898655334);
        super.onResume();
        C4FJ c4fj = this.A01;
        if (c4fj != null) {
            this.A02.A00("psd_accept_announcing_identifier", c4fj);
        }
        C0DX.A08(1282327452, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Uri uriA04 = C0C4.A04(requireArguments().getString("nt_view_controller_url_arg"));
        String queryParameter = uriA04.getQueryParameter("id");
        boolean booleanQueryParameter = uriA04.getBooleanQueryParameter("search", false);
        String queryParameter2 = uriA04.getQueryParameter("title");
        String queryParameter3 = uriA04.getQueryParameter("mode");
        C37779HxK c37779HxK = new C37779HxK();
        c37779HxK.setArguments(C37779HxK.A01(queryParameter, queryParameter2, queryParameter3, booleanQueryParameter, false));
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        c0a7A0L.A0O(c37779HxK, R.id._name_removed__res_0x7f0b0fa1);
        c0a7A0L.A06();
        this.A01 = new C42354K4i(this, 1);
    }
}
