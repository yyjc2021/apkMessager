package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.reauth.ReauthActivity;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbEditText;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LT6 extends C62082rd implements View.OnClickListener {
    public static final String __redex_internal_original_name = "ReauthFragment";
    public View A00;
    public FbButton A01;
    public FbEditText A02;
    public InterfaceC12750aj A03;
    public InterfaceC12750aj A04;
    public ORN A05;
    public BetterTextView A06;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = new C44818L6z(this, 7);
        this.A03 = new C44818L6z(this, 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.A05 = (ORN) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(AbstractC10760Rg.A0Z(context.toString(), " must implement OnContinueClickedListener"));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(799510081);
        AbstractC1072652a.A00(A1Q());
        ORN orn = this.A05;
        String strA0p = AbstractC22356AkH.A0p(this.A02);
        ReauthActivity reauthActivity = (ReauthActivity) orn;
        C49188Niv c49188Niv = reauthActivity.A01;
        Preconditions.checkNotNull(c49188Niv);
        LT6 lt6 = reauthActivity.A00;
        lt6.A01.setVisibility(8);
        lt6.A00.setVisibility(0);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("password", strA0p);
        C5LB c5lbA0b = AbstractC36439HSu.A0b(c49188Niv.A05);
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) c49188Niv.A03.get();
        c5lbA0b.A04(new C45219La3(reauthActivity, c49188Niv, 0), AbstractC44810L6p.A0E(C1EO.A01(bundleA0G, c49188Niv.A01, c49188Niv.A02, blueServiceOperationFactory, "auth_reauth", 0, 949317038)), "auth_reauth");
        C0DX.A0B(760090716, iA05);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-803928936);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e06b3);
        C0DX.A08(-1649412648, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b0de4).setText(requireArguments().getString("message"));
        FbButton fbButton = (FbButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05a8);
        this.A01 = fbButton;
        fbButton.setOnClickListener(this);
        FbEditText fbEditText = (FbEditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b10b4);
        this.A02 = fbEditText;
        fbEditText.addTextChangedListener(new M2q(this, 0));
        A1Q();
        AbstractC1072652a.A02(this.A02);
        BetterTextView betterTextView = (BetterTextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b08e4);
        this.A06 = betterTextView;
        ViewOnClickListenerC48818NbV.A01(betterTextView, this, 1);
        this.A00 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1226);
    }
}
