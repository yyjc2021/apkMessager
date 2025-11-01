package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.listview.EmptyListViewItem;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTM extends C62082rd implements CallerContextable {
    public static final String __redex_internal_original_name = "AccountLoginLoadingFragment";
    public FbUserSession A00;
    public NOy A01;
    public final C0K4 A04 = AnonymousClass016.A01(new C22450Alq(this, 27));
    public final C273418w A02 = C273518x.A00(98400);
    public final C0K4 A03 = AnonymousClass016.A01(new C22450Alq(this, 26));
    public final C46211LtP A05 = new C46211LtP(this, 19);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        NM3 nm3 = (NM3) AbstractC272018e.A05(132364);
        Context contextRequireContext = requireContext();
        C46208LtM c46208LtM = new C46208LtM();
        c46208LtM.A00 = contextRequireContext;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        NOy nOy = new NOy(this, nm3, c46208LtM, this.A05, "login", "login_operation", "", false);
        NOy.A03(nOy);
        this.A01 = nOy;
        nOy.A05(C18N.A0G(), "action_login_silent", 0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(721490403);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e058a, viewGroup, false);
        C0DX.A08(428438643, iA02);
        return viewInflate;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b149e);
        C24750yX.A0C(viewRequireViewById);
        ((EmptyListViewItem) viewRequireViewById).A0G(true);
    }
}
