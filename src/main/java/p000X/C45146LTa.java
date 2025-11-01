package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.LTa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45146LTa extends C62082rd implements OVB {
    public static final String __redex_internal_original_name = "FBPayAuthBlueContainerFragment";
    public AbstractC36456HTr A00;

    public C45146LTa(int i) {
    }

    @Override // p000X.OVB
    public boolean C6o(Bundle bundle, int i, boolean z) {
        return AbstractC47409Mhe.A00(bundle, this, z);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1815325013);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0209);
        C0DX.A08(-1508342845, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        AbstractC36456HTr abstractC36456HTr;
        int iA02 = C0DX.A02(631247296);
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if ((activity instanceof FbFragmentActivity) && (abstractC36456HTr = this.A00) != null) {
            ((FbFragmentActivity) activity).Co8(abstractC36456HTr);
        }
        C0DX.A08(-1197586141, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity instanceof FbFragmentActivity) {
            LWE lwe = new LWE(this, 0);
            this.A00 = lwe;
            ((FbFragmentActivity) activity).A5G(lwe);
        }
        C0X0 childFragmentManager = getChildFragmentManager();
        if (childFragmentManager.A0X(R.id._name_removed__res_0x7f0b0584) == null) {
            Bundle bundle2 = this.mArguments;
            C24750yX.A0G(bundle2, 0);
            String string = bundle2.getString("CHILD_FRAGMENT_IDENTIFIER");
            Bundle bundle3 = this.mArguments;
            C24750yX.A0G(bundle3, 0);
            Fragment fragmentA00 = C95914eP.A09().A08.A00(bundle3.getBundle("CHILD_FRAGMENT_BUNDLE"), string);
            C09V.A04(this);
            fragmentA00.setTargetFragment(null, this.mTargetRequestCode);
            C0A7 c0a7A0F = ECF.A0F(childFragmentManager);
            c0a7A0F.A0P(fragmentA00, R.id._name_removed__res_0x7f0b0584);
            c0a7A0F.A06();
        }
    }

    public C45146LTa() {
    }
}
