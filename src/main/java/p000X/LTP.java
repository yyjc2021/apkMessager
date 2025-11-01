package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Params;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbEditText;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LTP extends C62082rd implements CallerContextable {
    public static final String __redex_internal_original_name = "MessengerResetPasswordFragment";
    public View A00;
    public InterfaceC50413ORo A01;
    public FbEditText A02;
    public String A03;
    public String A04;
    public boolean A05;
    public View A06;
    public InputMethodManager A07;
    public FbUserSession A08;
    public BlueServiceOperationFactory A09;
    public C5LB A0A;
    public final C0M4 A0B = AbstractC44811L6q.A0G();
    public final C0M4 A0C = C271818c.A00(132345);

    public static void A01(LTP ltp) {
        String strA0p = AbstractC22356AkH.A0p(ltp.A02);
        if (AbstractC29281Ij.A0A(strA0p)) {
            return;
        }
        if (strA0p.length() < 6) {
            A02(ltp, ltp.getString(2132029773), null);
            return;
        }
        A03(ltp, true);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("accountRecoveryValidateCodeParamsKey", new AccountRecoveryValidateCodeMethod$Params(ltp.A03, ltp.A04, strA0p, "", ltp.A05));
        C5LB c5lb = ltp.A0A;
        BlueServiceOperationFactory blueServiceOperationFactory = ltp.A09;
        CallerContext callerContextA06 = CallerContext.A06(LTP.class);
        FbUserSession fbUserSession = ltp.A08;
        Preconditions.checkNotNull(fbUserSession);
        c5lb.A04(new C45220La4(strA0p, ltp, 1), C1ER.A00(C1EO.A01(bundleA0G, fbUserSession, callerContextA06, blueServiceOperationFactory, "account_recovery_validate_code", 0, -389071598), true), null);
    }

    public static void A02(LTP ltp, String str, String str2) {
        C41804Jnv c41804Jnv = new C41804Jnv(ltp.requireContext());
        c41804Jnv.A0B(str);
        c41804Jnv.A0A(str2);
        c41804Jnv.A08(DialogInterfaceOnClickListenerC48749NQv.A01(ltp, 17), ltp.getString(2132021612));
        c41804Jnv.A01();
    }

    public static void A03(LTP ltp, boolean z) {
        View view = ltp.A06;
        if (z) {
            view.setVisibility(0);
            ltp.A02.setVisibility(8);
            ltp.A02.clearFocus();
            ltp.A07.hideSoftInputFromWindow(ltp.A02.getWindowToken(), 0);
            ltp.A00.setVisibility(8);
            return;
        }
        view.setVisibility(8);
        ltp.A02.setVisibility(0);
        ltp.A02.requestFocus();
        ltp.A07.showSoftInput(ltp.A02, 1);
        ltp.A00.setVisibility(0);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A07 = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        this.A09 = AbstractC44811L6q.A09();
        this.A0A = AbstractC44814L6t.A0d();
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            String string = bundle2.getString("candidate_id");
            Preconditions.checkNotNull(string);
            this.A03 = string;
            String string2 = bundle2.getString("confirmation_code");
            Preconditions.checkNotNull(string2);
            this.A04 = string2;
            this.A05 = bundle2.getBoolean("logout_other_devices");
            this.A08 = ECJ.A09(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(321425025);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0432);
        C0DX.A08(-1176298806, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A06 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1226);
        this.A02 = (FbEditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f63);
        this.A00 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05a8);
        A03(this, false);
        this.A02.addTextChangedListener(new M2q(this, 2));
        this.A02.setOnEditorActionListener(new C48849Nc3(this, 1));
        ViewOnClickListenerC48818NbV.A01(this.A00, this, 61);
    }
}
