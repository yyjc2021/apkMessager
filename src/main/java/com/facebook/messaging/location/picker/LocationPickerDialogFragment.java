package com.facebook.messaging.location.picker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.messaging.location.addresspicker.AddressPickerLocationDialogFragment;
import com.facebook.messaging.location.nearbyplacespicker.NearbyPlacesPickerDialogFragment;
import com.facebook.messaging.search.singlepickerview.SinglePickerSearchView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC51642Owp;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C34541GbE;
import p000X.ECF;
import p000X.F0p;
import p000X.F0q;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public abstract class LocationPickerDialogFragment extends FullScreenDialogFragment {
    public AbstractC51642Owp A00;
    public String A01;
    public boolean A02 = true;

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        if (fragment instanceof AbstractC51642Owp) {
            AbstractC51642Owp abstractC51642Owp = (AbstractC51642Owp) fragment;
            this.A00 = abstractC51642Owp;
            abstractC51642Owp.A04 = this instanceof NearbyPlacesPickerDialogFragment ? ((NearbyPlacesPickerDialogFragment) this).A02 : ((AddressPickerLocationDialogFragment) this).A03;
            abstractC51642Owp.A08 = this.A01;
        }
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-349533172);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03a4);
        C0DX.A08(91026796, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-2092126874);
        super.onResume();
        if (getChildFragmentManager().A0a("search_results_fragment_tag") == null) {
            if (this.A00 == null) {
                C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
                c0a7A0L.A0S(this instanceof NearbyPlacesPickerDialogFragment ? new F0q() : new F0p(), "search_results_fragment_tag", R.id._name_removed__res_0x7f0b0d2b);
                c0a7A0L.A06();
                getChildFragmentManager().A0s();
            }
            if (this.A00 != null) {
                C0A7 c0a7A0L2 = AbstractC22358AkJ.A0L(this);
                c0a7A0L2.A0N(this.A00);
                c0a7A0L2.A06();
            }
        }
        C0DX.A08(1053580396, iA02);
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && bundle2.containsKey("show_freeform_nearby_place")) {
            this.A02 = this.mArguments.getBoolean("show_freeform_nearby_place");
        }
        SinglePickerSearchView singlePickerSearchView = (SinglePickerSearchView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b13c7);
        singlePickerSearchView.A00 = ViewOnClickListenerC34510Gai.A00(this, 56);
        SearchView searchView = singlePickerSearchView.A01;
        if (searchView == null) {
            C24750yX.A0O("searchView");
            throw C0RU.createAndThrow();
        }
        searchView.setQueryHint(this instanceof NearbyPlacesPickerDialogFragment ? AbstractC22354AkF.A0x(this, 2132030554) : AbstractC22354AkF.A0x(this, 2132024926));
        searchView.mOnQueryChangeListener = new C34541GbE(this, searchView, 1);
        super.onViewCreated(view, bundle);
    }
}
