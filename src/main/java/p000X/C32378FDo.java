package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.FDo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32378FDo extends P4e {
    public static final String __redex_internal_original_name = "FbCreditCardPermissionsFragment";

    public C32378FDo(int i) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-885655930);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0189, viewGroup, false);
        C0DX.A08(76470324, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b17b1);
        C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type com.facebook.smartcapture.ui.ResourcesTextView");
        ((TextView) viewRequireViewById).setText(R.string._name_removed__res_0x7f140090);
        ViewOnClickListenerC34509Gah.A02(view.requireViewById(R.id._name_removed__res_0x7f0b031b), this, 31);
        ViewOnClickListenerC34509Gah.A02(view.requireViewById(R.id._name_removed__res_0x7f0b031c), this, 32);
    }

    public C32378FDo() {
    }
}
