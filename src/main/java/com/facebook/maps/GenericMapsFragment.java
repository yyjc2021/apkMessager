package com.facebook.maps;

import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.android.maps.model.LatLng;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.maps.delegate.common.interfaces.MapOptions;
import com.facebook.messaging.professionalservices.booking.activities.AppointmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC35491g3;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41948JsI;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18N;
import p000X.C272118f;
import p000X.C41619JkZ;
import p000X.C42521KAt;
import p000X.C42691KHj;
import p000X.C62082rd;
import p000X.C99214kJ;
import p000X.ECF;
import p000X.EnumC39717Itm;
import p000X.EnumC39989IyE;
import p000X.GPg;
import p000X.InterfaceC44620Kze;
import p000X.InterfaceC45301ys;
import p000X.InterfaceC55672RmZ;
import p000X.InterfaceC55674Rmb;
import p000X.InterfaceC55675Rmc;
import p000X.InterfaceC83863v3;
import p000X.InterfaceC90234Iy;
import p000X.JDM;
import p000X.JXP;
import p000X.JY1;
import p000X.K09;
import p000X.K0A;
import p000X.L0G;
import p000X.QXI;

/* loaded from: classes8.dex */
public final class GenericMapsFragment extends C62082rd implements InterfaceC83863v3, InterfaceC55675Rmc, InterfaceC55674Rmb {
    public static final String[] A0G = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
    public LatLng A00;
    public C99214kJ A01;
    public JXP A02;
    public FbMapFragmentDelegate A03;
    public boolean A05;
    public double A06;
    public double A07;
    public float A08;
    public LatLng A09;
    public FbUserSession A0A;
    public JDM A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public final GPg A0F = (GPg) C272118f.A01(101253);
    public String A04 = "mechanism_unknown";

    public static void A01(GenericMapsFragment genericMapsFragment) {
        GPg gPg = genericMapsFragment.A0F;
        AnonymousClass066.A00(genericMapsFragment.A0A);
        GPg.A01(genericMapsFragment.getContext(), gPg, genericMapsFragment.A0C, null, genericMapsFragment.A06, genericMapsFragment.A07);
    }

    public static void A02(GenericMapsFragment genericMapsFragment, InterfaceC44620Kze interfaceC44620Kze) {
        JY1 jy1 = new JY1();
        jy1.A01(genericMapsFragment.A09);
        jy1.A01(genericMapsFragment.A00);
        interfaceC44620Kze.A8J(C41619JkZ.A01(jy1.A00(), AbstractC93744aC.A05(genericMapsFragment).getDimensionPixelSize(2132344937)), null, 1500);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A0A = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        this.A02 = (JXP) AbstractC165617oR.A0l(this, 115436);
        this.A01 = (C99214kJ) C272118f.A01(131236);
        this.A0B = (JDM) AbstractC272018e.A05(115411);
        JXP jxp = this.A02;
        FragmentActivity activity = getActivity();
        Preconditions.checkNotNull(activity);
        Preconditions.checkArgument(activity instanceof FbFragmentActivity);
        FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) activity;
        Preconditions.checkNotNull(fbFragmentActivity);
        jxp.A00 = fbFragmentActivity;
        jxp.A09 = this;
        fbFragmentActivity.A5G(jxp.A01);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "full_screen_map";
    }

    @Override // p000X.InterfaceC55675Rmc
    public void CDj(InterfaceC44620Kze interfaceC44620Kze) {
        if (this.mView != null) {
            interfaceC44620Kze.Bke(C41619JkZ.A00(this.A09, this.A08));
            QXI qxi = new QXI();
            qxi.A01 = this.A09;
            qxi.A04 = this.A0D;
            qxi.A03 = this.A0C;
            qxi.A02 = AbstractC41948JsI.A01(C01914.map_pin);
            final L0G l0gA6b = interfaceC44620Kze.A6b(qxi);
            l0gA6b.DAB();
            interfaceC44620Kze.A71(new InterfaceC55672RmZ() { // from class: X.KAj
                @Override // p000X.InterfaceC55672RmZ
                public final void CDi() {
                    l0gA6b.DAB();
                }
            });
            View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f3a);
            viewA07.setVisibility(0);
            K0A.A02(viewA07, interfaceC44620Kze, this, 20);
            viewA07.requestLayout();
        }
    }

    @Override // p000X.InterfaceC55674Rmb
    public void CGg(Location location) {
        this.A00 = new LatLng(location.getLatitude(), location.getLongitude());
        if (this.A05) {
            this.A05 = false;
            this.A03.A1Q(new C42521KAt(this, 2));
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        if (fragment instanceof FbMapFragmentDelegate) {
            Bundle bundleA0G = C18N.A0G();
            MapOptions mapOptions = new MapOptions();
            mapOptions.A04 = EnumC39989IyE.FACEBOOK;
            mapOptions.A08 = this.A0E;
            mapOptions.A06 = "GenericMapsFragment.java";
            mapOptions.A05 = C0RG.A0C;
            bundleA0G.putParcelable("MAP_OPTIONS", mapOptions);
            fragment.setArguments(bundleA0G);
            FbMapFragmentDelegate fbMapFragmentDelegate = (FbMapFragmentDelegate) fragment;
            this.A03 = fbMapFragmentDelegate;
            fbMapFragmentDelegate.A1Q(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-154700805);
        Bundle bundleRequireArguments = requireArguments();
        this.A0D = bundleRequireArguments.getString("place_name");
        this.A0C = bundleRequireArguments.getString("address");
        this.A06 = bundleRequireArguments.getDouble(com.facebook.location.platform.api.Location.LATITUDE);
        double d = bundleRequireArguments.getDouble("longitude");
        this.A07 = d;
        this.A09 = new LatLng(this.A06, d);
        this.A08 = bundleRequireArguments.getFloat("zoom");
        bundleRequireArguments.getString("curation_surface");
        this.A0E = bundleRequireArguments.getString("surface_tag");
        if (bundle != null) {
            this.A04 = bundle.getString("mechanism", "mechanism_unknown");
        }
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e026d);
        K09.A01(AbstractC07540Bh.A02(viewA0C, R.id._name_removed__res_0x7f0b0958), this, 28);
        C0DX.A08(1768513847, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-298538757);
        JXP jxp = this.A02;
        AbstractC36439HSu.A0b(jxp.A04).A06(EnumC39717Itm.A01);
        FbFragmentActivity fbFragmentActivity = jxp.A00;
        if (fbFragmentActivity != null) {
            fbFragmentActivity.Co8(jxp.A01);
        }
        jxp.A00 = null;
        jxp.A09 = null;
        this.A03 = null;
        super.onDestroy();
        C0DX.A08(-1444529142, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("mechanism", this.A04);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-845754902);
        super.onStart();
        InterfaceC45301ys interfaceC45301ys = (InterfaceC45301ys) CkN(InterfaceC45301ys.class);
        if (interfaceC45301ys != null) {
            String string = this.A0D.toString();
            C42691KHj c42691KHj = ((AppointmentActivity) interfaceC45301ys).A04;
            Preconditions.checkNotNull(string);
            c42691KHj.D5Z(string);
        }
        C0DX.A08(8819741, iA02);
    }
}
